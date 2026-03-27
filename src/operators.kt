//arithmetic operators + - *,/,%
//operators are used to perform operations on variables and values

fun main() {
    var x = 10
    var y = 5
    //+-addition
    println("The sum of $x and $y is ${x+y}")
    //- minus
    println("The difference of $x and $y is ${x-y}")
    //*-multiplication
    println("The product of $x and $y is ${x*y}")
    //division-/
    println("The divison of $x and $y is ${x/y}")
    //modulus-%-the remainder of division
    println("The remainder of diuvison  of $x and $y is ${x%y}")
//increment-adds 1 to variable
    ++x //x=x+1
    println("the new value of x is $x")
    //decrement-decreases the value by 1
    --y
    println("the new value of y is $y")
    //assignment operators-used to asign values to variables =
    var a=30
    println("a is $a")
    //addition assignment operator +=
    a+=5 //x=x+5
    println("the  new a is $a")
    //logical operators  and &&,or ||,not !
    //and && returns true if both statements are true
    var b=5
    println(b>3 && b<10)
    println(b<3 && b<10)
    //not || -returns true if one statement is true
    println(b<3 || b<10)
    //not ! returns the reverse
    println(!(b<3))
    //comparison operators >,<,>=,<=,==,!=
    var c=30
    var d=50
    println("is $c greater than $d? ${c>d}")
    println("is $c less than $d ?${c<d}")
    println("is $c equal to $d? ${c==d}")
    println("is $c greater than or equal to $d? ${c>=d}")
    println("is $c less than or equal to $d? ${c<=d}")
    println("is $c not  equal to $d? ${c!=d}")
    //null safety operators
    // ?.-safe call operators-checks for null before calling a function
    //?:elvis operator-provides a default value if the expression on the left is null
    //!! -not -null assertion- forces kotlin to treat  something  as non-null





}