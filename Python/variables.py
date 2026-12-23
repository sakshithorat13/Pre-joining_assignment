name = "sakshi"
age = 21
marks = 80

print(name,age,marks)


#same avairles can store  different type of value(dynamic typing)
x = 21
print(type(x))
x= "kalyan"
print(type(x))


#assigning multiple varibles in one line
a,b,c= 12,15,17
print(a,b,c)

#same value to multiple varible
a=b=c=100


#swapping 2 varibles
p=10
q=20

p,q = q,p

print(p)
print(q)

#unpacking
student=("sakshi","21","80")
name, age, marks = student
print(name, age, marks)

#deleting the variable
del p
del q

#global variable
college ="VESIT"
def display():
 print(college)
display()
print(college)
