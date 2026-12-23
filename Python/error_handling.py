#name error
print(name)

#type error
age = 21
name = "sakshi"
print(age + name)

#value error
age = int("sakshi")

#key error
student = {"name": "Sakshi"}
print(student["age"])

#try except
try:
    number = int(input("Enter a number: "))
    result = 100/number
    print("Result:", result)

except ValueError:
    print("Invalid input.")
except ZeroDivisionError:
    print("Division by zero is not allowed.")

try:
    number = int("hello")
except Exception as e:
    print("error occurred:",e)

#else
try:
    marks = 90
    subjects = 5

    percentage = marks / subjects
except ZeroDivisionError:
    print("Invalid calculation")

else:
    print("Percentage:", percentage)

#raise
marks = 25
try:
    if marks <35:
        raise ValueError("Students has failed")
    print("Student has passed")
except ValueError as e:
    print(e)

#custom exception

class LowMarksError(Exception):
    pass

marks = 25
try:
    if marks < 35:
        raise LowMarksError("Student has failed due to low marks")

except LowMarksError as e:
    print(e)



