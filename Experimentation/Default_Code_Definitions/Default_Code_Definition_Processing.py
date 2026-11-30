import sys
import json
import re
from pathlib import Path

folder_path = Path("./Default_Code_Definitions/TXTs")

default_code_definitions = []
for file_path in folder_path.glob("*.txt"):
    content = file_path.read_text(encoding="utf-8")
    this_definition = [file_path.name, content]
    default_code_definitions.append(this_definition)

pattern = re.compile(
    r'\A(.*?)^[ \t]*class Solution\(object\):[ \t]*\r?\n'
    r'(.*?)'
    r'^[ \t]*"""[ \t]*\r?\n'
    r'(.*?)'
    r'^[ \t]*"""[ \t]*(?:\r?\n)?\s*\Z',
    re.MULTILINE | re.DOTALL
)
unique_starts = {}
for default_code_definition in default_code_definitions:

    match = pattern.match(default_code_definition[1])
    if match is None:
        print(f"WARNING: Regex did not match file {default_code_definition[0]}!")
        continue
        # sys.exit(1)
    if match.group(1) != "":
        if match.group(1) in unique_starts:
            unique_starts[match.group(1)] += 1
        else:
            unique_starts[match.group(1)] = 1

with open("./Default_Code_Definitions/JSONs/output.json", "w", encoding="utf-8") as file:
    json.dump(unique_starts, file, indent=4)