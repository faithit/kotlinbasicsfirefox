class Student(var name:String,var age:Int, var course:String){
    fun info() {
        println("student name is $name and age is $age ,course: $course")
    }
}
fun main(){
    //create an object
    val student1=Student("jane",17,"MIT")
    student1.info()
    //create another object
    val student2=Student("javin",18,"DataAnalytics")
    student2.info()
    println(student2)

}