import tkinter as tk
from tkinter import simpledialog

root = tk.Tk()
root.withdraw()

class InputDialog(simpledialog.Dialog):

    def __init__(self, parent, title=None, default_language=1, default_number=1):
        self.default_language = default_language
        self.default_number = default_number
        super().__init__(parent, title)

    def body(self, master):
        tk.Label(master, text="Programming Language: ").grid(row=0)
        tk.Label(master, text="Problem Number: ").grid(row=1)
        tk.Label(master, text="Default code definition: ").grid(row=2)

        self.language = tk.Entry(master)
        self.number = tk.Entry(master)
        self.definition = tk.Entry(master)

        self.language.grid(row=0, column=1)
        self.number.grid(row=1, column=1)
        self.definition.grid(row=2, column=1)

        self.language.insert(0, str(self.default_language))
        self.number.insert(0, str(self.default_number))

        return self.definition

    def apply(self):
        self.result = (
            self.language.get(),
            int(self.number.get()),
            self.definition.get()
        )

language = ""
problem_number = 1
while True:
    dialog = InputDialog(
        root,
        title="Input",
        default_language=language,
        default_number=problem_number
    )

    if dialog.result:
        language_input, number_input, definition_input = dialog.result

        language = language_input
        problem_number = number_input

        with open(
            f"./Experimentation/Default_Code_Definitions/"
            f"{language_input}/{number_input}.txt",
            "w",
            encoding="utf-8"
        ) as file:
            file.write(definition_input)

        problem_number += 1

    else:
        print("User canceled the dialog.")
        break