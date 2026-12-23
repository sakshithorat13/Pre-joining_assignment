def display_student():
    print("Name: Sakshi")
    print("Age: 20")

display_student()

def display_student1(name, branch):
    print(name)
    print(branch)

display_student1("Sakshi", "CMPN")

def student2(name, age):
    print(name,age)

student2(age = 21, name = "Sakshi")

#default
def student2(name, age=22):
    print(name,age)

student2( name = "Sakshi")
def calculate_total(a, b, c):
    return a + b + c

total = calculate_total(90, 85, 95)
print(total)

#*args
def calculate_total1(*marks):
    print(marks)
    print(sum(marks))
calculate_total1(90, 85, 95, 80, 75)

def student_details(**details):
    for key, value in details.items():
        print(key, value)
student_details(
    name="Sakshi",
    age=21,
    branch="CMPN"
)

#docstring
def calculate_total2(a, b, c):
    """This function takes three numbers as input and returns their sum."""
    return a + b + c
print(calculate_total2.__doc__)