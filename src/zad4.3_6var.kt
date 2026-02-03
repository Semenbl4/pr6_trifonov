import java.lang.NumberFormatException

fun main(){
    try{
        var x1:Int
        println("Введите ко-во денег у первой сестры")
        x1=readln()!!.toInt()
        var x2:Int
        println("Введите ко-во денег у второй сестры")
        x2=readln()!!.toInt()
        val razn=Math.abs(x1-x2)
        val ravn=razn/2
        when{
            x1>x2->println("первая сестра дожнать дать второй $ravn")
            x2>x1->println("Вторая сестра дожна дать первой $ravn")
            else->println("Суммы уже равны")
        }
    }catch(e:NumberFormatException){

    }
}