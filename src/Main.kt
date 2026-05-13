//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //create varible using var can reassign new value
    var num1: Byte=100
    var num2: Short=10000
    var num3: Int=1000000000
    var num4: Long=1000000000000000000
    var num5: Float=100.0f
    var num6: Double=100000000.0
    var test1: Char='A'
    var test2: String="tola"

    //create varible using val that can not reassign value again
    val amount1: Byte=120
    val amount2: Short=1000
    val amount3: Int=10000000
    val amount4: Long=1000000000
    val amount5: Float=100000000.45f
    val amount6: Double=1000000000.52
    val char1: Char = 'B'
    val name: String = "Bora"
    println("Hello Teacher this is my testing:")
    val obj=Demo()
    obj.test1()
    obj.test2("Bora")
    obj.test3(id=1,name="LyLy",gender="Femal")
    obj.test4("SokLin",22)
    obj.test5("tola"){it->println(it)}
    println("return int: ${obj.sum(a=4,b=9)}")
    println("return string: ${obj.string("Phnom Penh Cambodia")}")
    println("return boolean: ${obj.boolean("work")}")

}
class Demo{
    fun test1(){
        println("1-declair funtion")
    }
    fun test2(name:String){
        println("2-funtion contain single parameter Ex:name $name")

    }
    fun test3(id:Int,name:String,gender:String){
        println("3-funtion contain multiple parameter: $id,$name,$gender")
    }

    val test4:(String,Int)->Unit={
            name,age->println("4-lamda block have parameter: $name,$age ")
    }
    fun test5(name:String,walk:(description:String)->Unit){
        println("5-Function contain multiple parameter as function (parameter as Unit), Ex:$name")
        walk("send name to back $name")

    }
    fun sum(a:Int,b:Int):Int{
        return a+b;
    }
    fun string(address:String):String{
        return "address live in: $address"

    }
    fun boolean(isworking:String):Boolean{
        var status=false
        when(isworking){
            "isworking","working","work"->status=true
            else->status=false
        }
        return status;
    }


}