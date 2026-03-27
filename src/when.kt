fun main(){
    //when expression-checks a value or codition and runs the matching code

    //a program that  asks user for number then display the day of the week
    print("enter a number to display the day of the week")
    var num=readLine()?.toIntOrNull()
    when(num){
        1 ->println("today is monday")
        2 ->println("today is tuesday")
        3 ->println("today is wednesday")
        4 ->println("today is thursday")
        5 ->println("today is friday")
        6 ->println("today is saturday")
        7 ->println("today is sunday")
        else ->println("invalid day")

    }

    //a program that asks user for marks then prints grade
    print("enter marks to print grade")
    var marks=readln().toIntOrNull() ?:0
    when{
        marks in 90..100 ->println("Grade :A")
        marks>=80 ->println("Grade :B")
        marks>=70 ->println("Grade :C")
        marks>=60 ->println("Grade :D")
        else ->println("Fail")
    }


}