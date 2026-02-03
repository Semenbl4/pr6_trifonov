import java.lang.NumberFormatException

fun main(){
    try{
        var x:Int
        println("Введите трехзначное число")
        x=readln()!!.toInt()
        var a:Int
        a=x%10
        if(a%2!=0){
            println("последняя цифра является нечетной")
        }
        else{
            println("Последняя цифра является четной")
        }
    }catch(e:NumberFormatException){
        println("ВВедите число а не букву")
    }
}