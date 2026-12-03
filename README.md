# forms

A command-line form that asks for a few personal details and then prints them back. You type each answer when prompted. Blank answers are rejected, and age has to be a whole number from 0 through 120. The program asks again until that field is valid.

It collects:

- First name
- Last name
- Age
- Country of origin
- Country of residence
- School
- Major
- Upcoming job

## How to build and run

You need a JDK (Java 8 or newer). From this directory:

```bash
chmod +x run.sh
./run.sh
```

`run.sh` compiles `Form.java` and starts the program. To do those steps yourself:

```bash
javac Form.java
java Form
```

## Sample run

```
Enter your first name:
Ada
Enter your last name:
Lovelace
Enter your age:
36
Enter your Country of Origin:
United Kingdom
Enter your Country of Residence:
United Kingdom
Enter the name of your school:
University of London
Enter your major:
Mathematics
Enter your upcoming job Summer 2020:
Analyst

First Name: Ada
Last Name: Lovelace
Age: 36
Country of Origin: United Kingdom
Country of Residence: United Kingdom
Name of School: University of London
Major: Mathematics
Upcoming Job: Analyst
```

If a text field is left blank, or age is not a whole number in range, the program prints an error and asks for that field again. For example, typing `twenty` for age prints:

```
Age must be a whole number from 0 through 120.
```
