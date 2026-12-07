package edu.campus.taxi.domain

class FareCalculator(private val baseWon: Long) {
    init {
        require(baseWon >= 0L)
    }
    fun estimate(distanceMetres: Int): Long {
        require(distanceMetres in 1..100000)
        val units = (distanceMetres + 999) / 1000
        return baseWon + units * 700L
    }
}

interface FarePolicy {
    fun estimate(distanceMetres: Int): Long
}

class StandardFare : FarePolicy {
    private val calculator = FareCalculator(4000L)
    override fun estimate(distanceMetres: Int): Long {
        return calculator.estimate(distanceMetres)
    }
}

fun main() {
    val policy: FarePolicy = StandardFare()
    println(policy.estimate(3200))
}