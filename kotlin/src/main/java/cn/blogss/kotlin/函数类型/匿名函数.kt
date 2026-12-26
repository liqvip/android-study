package cn.blogss.kotlin.函数类型

/**
 * [匿名函数](https://kotlinlang.org/docs/lambdas.html#anonymous-functions)
 *  lambda 表达式语法缺少一项功能——指定函数返回类型的能力。在大多数情况下，这是不必要的，因为返回类型可以自动推断。
 *  但是，如果您确实需要显式指定返回类型，可以使用另一种语法：匿名函数。
 */
fun main() {

    /**
     * 匿名函数与常规函数声明非常相似，只是省略了函数名。它的函数体可以是表达式或代码块
     * 匿名函数内部调用 return 会从匿名函数本身返回
     */
    fun(x: Int, y: Int): Int = x+y

    fun(x: Int, y: Int): Int {
        return x + y
    }

}


