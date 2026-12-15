package cn.blogss.kotlin.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main(){
    runBlocking {

        val list = buildList {
            add(1)
            add(2)
        }

        for(num in list) {
            println("List item: $num")
        }

        // sequence 本身不存数据，只指定一个生产数据的规则
        // 是惰性的，用到了才生产
        // 内部除了 SequenceScope 中的挂起函数，其他挂起函数都不能使用
        val nums = sequence {
            var count = 1
            while (true) {
                yield(count++)
            }
        }

        for(num in nums) {
            println(num)
            if(num == 10) break
        }


        // flow 使用 emit 来生产数据
        val numsFlow = flow {
            var count = 1
            while (true) {
                emit(count++)
            }
        }.map { //使用 map 操作符对数据进行转换
            "number $it"
        }


        // flow 使用 collect 来遍历
        numsFlow.collect {
            delay(1000.milliseconds)
            println(it)
        }
    }
}
