// a class is a blueprint of creating objects
//object is an instance of a class
//class-has properties and methods
class Person{
    //properties
    var name:String=""
    var age:Int=0
    var gender:String=""

    //method
    fun display_info(){
        println("Name is $name and age is $age  Gender is $gender")
    }

}
fun main(){
    //create an object
    val person1=Person()
    person1.name="nixon"
    person1.gender="male"
    person1.age=20
    //call the displayinfo
    person1.display_info()
    //create another object
    val person2=Person()
    person2.name="lucy"
    person2.gender="Female"
    person2.age=17
    person2.display_info()
    //create another object
    //create a car class


}

