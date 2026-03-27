data class  User(val name:String,val age:Int,val email:String){
    fun info(){
        println("username is $name age is $age  email is $email")
    }
}
fun main(){
    //create an object
    val user1=User("lyon",17,"lyon@gmail.com")
    println(user1)
    user1.info()
    //copy()
    val user2=user1.copy(name="cate",email="cate@gmail.com")
    println(user2)
    user2.info()

}
