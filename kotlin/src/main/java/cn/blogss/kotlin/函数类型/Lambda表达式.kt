package cn.blogss.kotlin.函数类型

fun main() {

    /**
     * 1. Lambda 表达式总是用花括号括起来的。
     * 2. 参数声明采用完整的语法形式，放在花括号内，并且可以选择添加类型注释。
     * 3. 身体随后->……
     * 4. 如果 lambda 的推断返回类型不是Unit，则 lambda 主体内的最后一个（或可能唯一的）表达式将被视为返回值。
     */
    val sum: (Int, Int) -> Int = { x: Int, y: Int ->
        x + y
    }

    /**
     * 如果去掉所有可选的注释，剩下的精简内容如下所示：
     */

    val sum2 = { x: Int, y: Int ->
        x + y
    }

    /**
     * 尾随 Lambda 表达式
     * 根据 Kotlin 的约定，如果函数的最后一个参数是一个函数，那么作为相应参数传递的 lambda 表达式可以放在括号之外
     */

    val items = mutableListOf(1, 2, 3)
    val product = items.fold(5) { acc, i ->
        acc * i
    }
    println("product: $product")

    /**
     * 单个参数的隐式名称: it
     */


    /**
     * return 默认从最近的具名函数返回
     * 情况1: 如果 lambda 表达式传递给的函数是内联函数，直接使用 return 会穿透 lambda，直接从最近的具名函数返回。这称为非局部返回
     * 情况2：如果 lambda 表达式传递给的函数是非内联函数，则 lambda 表达式是禁止使用 return 的
     */

    val ints = mutableListOf(1, 2, 3)
    ints.forEach {  // forEach 是内联函数，有 inline 修饰
        if(it == 2) return // 此时相当于 break，直接跳出 forEach 函数
        println(it)
    }

    /**
     * 如果想在 lambda 中局部返回，可以使用标签
     */
    ints.forEach {
        if(it == 2) return@forEach  // 此时相当于 continue
        println(it)
    }

}
