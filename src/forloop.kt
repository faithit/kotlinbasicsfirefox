fun main(){
    /*
    for loop-used to iterate thro a collection:array,list
     */
    val students=listOf("jack","mary","kamau","luke")
    println(students)
    //loop through a list
    for(x in students){
        println(x)
    }
    //looping through an array
    var fruits=arrayOf("apples","oranges","kiwis","mangoes")
    for(fruit in fruits){
        println(fruit)
    }
    //looping through a range2..8
    for(y in 2..8){
        println(y)
    }
    //loop thro range e-j
    for(z in 'e'..'j')
        println(z)


}