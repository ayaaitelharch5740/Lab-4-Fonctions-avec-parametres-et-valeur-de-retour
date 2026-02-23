// Fonction pour calculer les points avec multiplicateur et bonus
fun calculerPoints(pointsDeBase: Int, multiplicateur: Int, bonus: Int): Int {
    val total = pointsDeBase * multiplicateur * bonus
    // On ne retourne jamais un score négatif
    return if (total > 0) total else 0
}

// Programme principal
fun main() {
    var scoreTotal = 0
    println("Score initial : $scoreTotal")

    scoreTotal += calculerPoints(10, 1, 1)
    println("Score apres la premiere action : $scoreTotal")

    scoreTotal += calculerPoints(20, 2, 2)
    println("Score apres la deuxieme action : $scoreTotal")

    scoreTotal += calculerPoints(-10, 1, 1)
    println("Score final : $scoreTotal")
}