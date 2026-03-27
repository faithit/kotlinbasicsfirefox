//function block of code that does a specific task
fun main(){
    println("hello from main fuction")
    //calling the function
    firefox()
    firefox()
    greetings("marvin",17)
    greetings("mary",16)
    greetings("luke")
    //store the returned value in a variable
    var result=addtwoNumbers(65,34)
    println(result)
    //print the returned value
    println(addtwoNumbers(82,45))
    println(multiply(45,90))

}
//another function
fun firefox(){
    println("hello this is  a kotlin function")
}
//function with parameters
fun greetings(name:String,age:Int=18){
    println("hi $name you are $age years old")

}
//function with return keyword
fun addtwoNumbers(x:Int,y:Int): Int{
    return x+y

}
//function that multiplys two numbers
//short hand function
fun multiply(a:Int,b:Int)=a*b
//function that calculates area of a rectangle(lenght*width)
//function that calculates area of a circle(3.14*r*r)
