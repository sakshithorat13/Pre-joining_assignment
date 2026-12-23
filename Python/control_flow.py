#comparision operator

a=20
b=10

print(a == b)  
print(a != b)  
print(a > b)   
print(a < b)  
print(a >= b)   
print(a <= b)

#if else
marks = 75
if marks >= 75:
    print("Distinction")
elif marks >= 60:
    print("First Class")
elif marks >= 35:
    print("Pass")
else:
    print("Fail")

#ternary operator

result = "Pass" if marks >= 35 else "Fail"
print(result)

#identify operator
a=[10,20]
b= a
c =[10,20]
print( a is b)
print (a is c)
print (a ==c)

#for loops
subjects = ["Python", "Java", "SQL"]
for subject in subjects:
    print(subjects)

for i in range(1,6):
    print(i)
for i in range(5, 0, -1):
    print(i)
name = "sakshi"
for char in name:
    print(char)

#nested loop
for i in range(1, 4):
    for j in range(1, 4):
        print(i, j)
# give both index and value

for index,subject in enumerate(subjects):
    print(index, subject)

attempt = 1
while attempt <= 3:
    print("Attempt", attempt)
    attempt += 1

password = ""
while password != "python123":
    password = input("Enter password: ")

print("Login successful")


#pass
for i in range(1, 6):

    if i == 3:
        pass

    print(i)

#loop else
for i in range(1, 6):
    print(i)
else:
    print("Loop completed successfully")