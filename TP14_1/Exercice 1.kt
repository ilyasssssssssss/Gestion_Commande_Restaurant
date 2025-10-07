package TP14_1

import kotlinx.coroutines.*

suspend fun verifierDisponibilite() {
    println("Vérification des ingrédients...")
    delay(2000)
    println("Ingrédients disponibles.")
}

suspend fun preparerCommande() {
    println("Préparation de la commande...")
    delay(5000)
    println("Commande prête.")
}

suspend fun livrerRepas() = withContext(Dispatchers.IO) {
    println("Livraison du repas...")
    delay(3000)
    println("Repas livré au client.")
}

fun main(){
    runBlocking {
        println("Début du processus de commande ")

        val verification = async { verifierDisponibilite() }
        verification.await()

        val preparation = async { preparerCommande() }
        preparation.await()

        val livraison = async { livrerRepas() }
        livraison.await()
        println("Commande terminée avec succès ")
}
}

