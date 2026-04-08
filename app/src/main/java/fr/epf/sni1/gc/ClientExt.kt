package fr.epf.sni1.gc

import fr.epf.sni1.gc.model.Client
import fr.epf.sni1.gc.model.Gender

fun Client.getName() : String {
    return "${this.firstName} ${this.lastName}"
}

val Client.image
    get() = when(this.gender){
        Gender.MAN -> R.drawable.man
        Gender.WOMAN -> R.drawable.woman
    }