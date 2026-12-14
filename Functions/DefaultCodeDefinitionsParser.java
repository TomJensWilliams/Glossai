package Functions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class DefaultCodeDefinitionsParser {
    public static void main(String[] args) throws IOException {

        // Create data structure to retain all the problem data.
        ProblemsData allProblemsData = new ProblemsData();

        // Identify the folder containing all the folders, each one for one language.
        File parentFolder = new File(".\\Experimentation\\Default_Code_Definitions");

        // Create an array from those folders, and for loop through them.
        File[] allFolders = parentFolder.listFiles(File::isDirectory);
        for (int outerIndex = 0; outerIndex < allFolders.length; outerIndex++) {

            // Identify the language of the folder that is being processed.
            String language = allFolders[outerIndex].getName();

            // Identify the txt files in this language folder, and for loop through them.
            File[] txtFiles = allFolders[outerIndex].listFiles(
                file -> file.isFile() && file.getName().toLowerCase().endsWith(".txt")
            );
            for (int innerIndex = 0; innerIndex < txtFiles.length; innerIndex++) {

                // Identify the problem number of this particular txt file.
                String number = txtFiles[innerIndex].getName();
                number = number.substring(0, number.lastIndexOf('.'));

                // Process the problem data based on the language of the default code definition.
                String defaultCodeDefinition = "";
                switch(language) {
                    case "C":
                        defaultCodeDefinition = Files.readString(txtFiles[innerIndex].toPath());
                        processCProblem(allProblemsData, language, number, defaultCodeDefinition);
                        break;
                    case "CPP":
                        defaultCodeDefinition = Files.readString(txtFiles[innerIndex].toPath());
                        processCPPProblem(allProblemsData, language, number, defaultCodeDefinition);
                        break;
                    default:
                        System.out.println("Language not handled yet.");
                }
            }
        }
    }

    public static void processCProblem(ProblemsData allProblemsData, String problemLanguage, String problemNumber, String problemDefaultCodeDefinition) {
        Pattern multilineCommentPattern = Pattern.compile(
            "\\A\\s*((?:/\\*.*?\\*/\\s*)*)(.*)\\z",
            Pattern.DOTALL
        );
        Pattern functionPattern = Pattern.compile(
            "([\\w\\s*\\[\\]]+?)\\s+(\\w+)\\(([^)]*)\\)\\s*\\{"
        );
        processProblemData(allProblemsData, problemLanguage, problemNumber, problemDefaultCodeDefinition, multilineCommentPattern, null, functionPattern);
    }


    public static void processCPPProblem(ProblemsData allProblemsData, String problemLanguage, String problemNumber, String problemDefaultCodeDefinition) {
        Pattern multilineCommentPattern = Pattern.compile(
            "\\A\\s*((?:/\\*.*?\\*/\\s*)*)(.*)\\z",
            Pattern.DOTALL
        );
        Pattern intermediatePattern = Pattern.compile(
            "\\A\\s*class\\s+Solution\\s*\\{\\s*public:\\s*(.*)\\z",
            Pattern.DOTALL
        );
        Pattern functionPattern = Pattern.compile(
            "([\\w\\s*\\[\\]]+?)\\s+(\\w+)\\(([^)]*)\\)\\s*\\{"
        );
        processProblemData(allProblemsData, problemLanguage, problemNumber, problemDefaultCodeDefinition, multilineCommentPattern, intermediatePattern, functionPattern);
    }

    public static void processProblemData(ProblemsData allProblemsData, String problemLanguage, String problemNumber, String problemDefaultCodeDefinition, Pattern multilineCommentPattern, Pattern intermediatePattern, Pattern functionPattern) {
        Matcher multilineCommentMatcher = multilineCommentPattern.matcher(problemDefaultCodeDefinition);
        String comments = "";
        String rest = "";
        if (multilineCommentMatcher.matches()) {
            comments = multilineCommentMatcher.group(1).strip();
            rest = multilineCommentMatcher.group(2).strip();
        }
        /*
        System.out.println("Comments:\n" + comments);
        System.out.println("Rest:\n" + rest);
        //*/
        if(intermediatePattern != null) {
            System.out.println("GOT HERE\n");
            Matcher intermediateMatcher = intermediatePattern.matcher(rest);
            if (intermediateMatcher.matches()) {
                System.out.println("GOT HERE ALSO\n");
                rest = intermediateMatcher.group(1).strip();
            }
        }
        //*
        System.out.println("Comments:\n" + comments);
        System.out.println("Rest:\n" + rest);
        //*/
        Matcher functionMatcher = functionPattern.matcher(rest);
        String returnType = "";
        String functionName = "";
        String parameters = "";
        if (functionMatcher.find()) {
            returnType = functionMatcher.group(1);
            functionName = functionMatcher.group(2);
            parameters = functionMatcher.group(3);
        }
        //*
        System.out.println("Return Type:\n" + returnType);
        System.out.println("Function Name:\n" + functionName);
        System.out.println("Parameters:\n" + parameters);
        //*/
        String[] parameterSplits = parameters.split(",");
        for(int printIndex = 0; printIndex < parameterSplits.length; printIndex++){
            System.out.println(parameterSplits[printIndex]);
        }
        String[][] parameterData = new String[parameterSplits.length][2];
        for (int i = 0; i < parameterSplits.length; i++) {
            String parameter = parameterSplits[i].strip();
            int lastSpace = parameter.lastIndexOf(' ');
            parameterData[i][0] = parameter.substring(0, lastSpace).strip();
            parameterData[i][1] = parameter.substring(lastSpace + 1).strip();
        }
        System.out.println("Language:\n" + problemLanguage);
        System.out.println("Number:\n" + problemNumber);
        System.out.println("Comments:\n" + comments);
        //System.out.println("Rest:\n" + rest);
        System.out.println("Return Type:\n" + returnType);
        System.out.println("Function Name:\n" + functionName);
        //System.out.println("Parameters:\n" + parameters);
        for(int index = 0; index < parameterData.length; index++) {
            System.out.println("Parameter " + index + " Name:\n" + parameterData[index][1]);
            System.out.println("Parameter " + index + " Type:\n" + parameterData[index][0]);
        }
        System.out.println("\n\n");
    }
}