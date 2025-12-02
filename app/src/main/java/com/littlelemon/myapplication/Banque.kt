enum class TypeOperation {
    RETRAIT, DEPOT
}

class Operation(val montant: Double, val type: TypeOperation, val date: String) {
    fun afficher(): String {
        return "Montant : $montant , Date : $date , Type : $type"
    }
}

class CompteBancaire(val numero: String, val proprietaire: String, var solde: Double) {

    val historique: MutableList<Operation> = mutableListOf()

    fun deposer(montant: Double) {
        solde += montant
        historique.add(Operation(montant, TypeOperation.DEPOT, "2025-01-10"))
    }

    fun retrait(montant: Double) {
        if (montant <= solde) {
            solde -= montant
            historique.add(Operation(montant, TypeOperation.RETRAIT, "2025-01-10"))
        } else {
            println("Opération refusée : solde insuffisant")
        }
    }

    fun afficherHistorique() {
        println("Historique du compte $numero :")
        historique.forEach {println(" - ${it.afficher()}")}
    }

    fun afficherDetails() {
        println("Numéro : $numero")
        println("Propriétaire : $proprietaire")
        println("Solde : $solde Dh")
        afficherHistorique()
    }
}

class Banque(val nom: String) {

    private val comptes = mutableListOf<CompteBancaire>()

    fun ajouterCompte(compte: CompteBancaire) {
        comptes.add(compte)
    }

    fun rechercherCompte(numero: String): CompteBancaire? {
        return comptes.find{it.numero == numero}
    }

    fun afficherCompte() {
        println("Comptes de $nom ")
        comptes.forEach { println("Propriétaire : ${it.proprietaire} , Solde : ${it.solde}") }
    }

    fun transferer(from: CompteBancaire, to: CompteBancaire, montant: Double) {

        if (from.solde < montant) {
            println("Solde insuffisant pour le transfert")
            return
        }

        from.retrait(montant)
        to.deposer(montant)

        println("Transfert de $montant Dh effectué de ${from.numero} à ${to.numero}")
    }
}

fun main() {
    val banque = Banque("Banque Nationale")

    val C1 = CompteBancaire("001", "tarik", 1000.0)
    val C2 = CompteBancaire("002", "marwa", 500.0)

    banque.ajouterCompte(C1)
    banque.ajouterCompte(C2)

    C1.deposer(300.0)
    C2.retrait(200.0)
    banque.transferer(C1, C2, 400.0)

    C1.afficherDetails()
    C2.afficherDetails()
}
