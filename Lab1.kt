fun main() {

    // Task 1: operations on numbers (numéros changés)
    println(200 + 300 * 400)
    println(2 + 3 * 4 + 5 * 6 + 7 * 8 + 9 * 10)
    println((2 + 3) * 4 + 5 * 6 + 7 * (8 + 9) * 10)
    println(15000.0 / 2.5)

    // Task 2: operations on variables (scores changés)
    val scoreLevel1 = 85
    val scoreLevel2 = 78
    val scoreLevel3 = 90

    val totalScore = scoreLevel1 + scoreLevel2 + scoreLevel3

    // Simple (Int) average
    val averageScoreInt = totalScore / 3

    // Pro (Double) average
    val averageScoreDouble = totalScore / 3.0

    println("Total score = $totalScore")
    println("Average (Int) = $averageScoreInt")
    println("Average (Double) = %.2f".format(averageScoreDouble))

    // Task 3: bonus
    val boostMultiplier = 3
    val scoreBoost = totalScore * boostMultiplier
    val finalBoostedScore = totalScore + scoreBoost

    println("Score boost = $scoreBoost")
    println("Final boosted score = $finalBoostedScore")
}
