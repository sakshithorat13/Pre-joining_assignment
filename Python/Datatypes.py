age =21
marks=86

print(age,marks)
a=20
b=10

print(a+b)
print(a-b)
print(a*b)
print(a/b)
print(a//b)
print(a**2)

#stirng
first_name = "sakshi"
last_name = "Thorat"

full_name = first_name + " " + last_name
print(full_name)

name = "sakshi thorat"
print(name*3)
print(name.upper())
print(name.lower())
print(len(name))
print(name.find("thorat"))
print(name.replace("sakshi","shamal"))
print(name.split(" "))

print("123".isdigit())
print("hello".islower())
print("sakshi123".isalnum())

print(f"Student {name} scored {marks} marks.")

#boolean
is_passed = True

attendance = 85
print(marks >= 35)
print(marks >= 90)

print(marks >= 35 and attendance >= 75)
print(marks >= 35 or attendance >= 75)

#list
subjects = ["Maths", "Science", "English", "History"]
print(subjects)
print(subjects[0])
print(subjects[1])
print(subjects[3])
print(subjects[0:3])
print(subjects[1:])
print(subjects[::-1])
subjects.append("Geography")
subjects.insert(2, "Computer Science")
print(subjects)

subjects.extend(["Art", "Music"])
print(subjects)

subjects.remove("History")
subjects.pop(1)
subjects[0] = "Mathematics"

marks1=[90,75,66,34]
marks1.sort()
print(marks1)

if "Art" in subjects:
    print("art is present")

students = [
    ["Sakshi", 90],
    ["shamal", 95],
    ["rudra", 100]
]

print(students[0])
print(students[0][0])
print(students[1][1])

#tuple
student = ("sakshi", 21, "CMPN")
print(student)

print(student[0])

numbers = (10,20,40,80,90)
print(numbers[1:4])




#single element tuple
value = (10,)
print(type(value))

#converting list to tuple 
student1= list(student)
print(type(student1))
print(student1)

subjects1 = {"Python","java","SQL"}
print(subjects1)

subjects1.add("C++")
subjects1.update(["HTML","CSS"])


subjects1.remove("SQL") #it will raise error
subjects1.discard("C++") #it does not raise an error


print(subjects1)


#membership 
print("Python" in subjects1)
print("C++" in subjects1)

marks2 = [90, 85, 90, 80, 85]

unique_marks = list(set(marks2))

print(unique_marks)

#dictionary
student2 = {
    "name": "Sakshi",
    "age": 21,
    "branch": "CMPN",
    "marks": 90
}

print(student2)
print(student2["name"])
print(student2.get("marks"))
student2["marks"] = 95

print(student2)

#iteration
for key,value in student2.items():
    print(key,value)

student1 = {"name": "Sakshi", "age": 21}
student2 = {"branch": "CMPN", "marks": 90}
student1.update(student2)
print(student1)