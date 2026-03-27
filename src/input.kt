fun main(){
    print("what is your name?:")
    var user_name=readLine()
    print("how old are you?")
    var age=readLine()
    println("hello good afternoon $user_name ,you are $age years old")
    //ask user for two number and display the sum
    print("enter first number: ")
     var num1=readLine()!!.toInt()
    print("enter second number: ")
    var num2=readLine()!!.toInt()
    var sum=num1 + num2
    println("sum is $sum")

}