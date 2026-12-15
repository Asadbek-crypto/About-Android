package uz.kutubxona

import androidx.annotation.DrawableRes

/** 2-qadam: ma'lumot modeli. */
data class Kitob(
    val nomi: String,
    val muallif: String,
    @DrawableRes val muqova: Int,
)

val namunaKitoblar = listOf(
    Kitob("O‘tkan kunlar", "Abdulla Qodiriy", R.drawable.muqova1),
    Kitob("Sariq devni minib", "Xudoyberdi To‘xtaboyev", R.drawable.muqova2),
    Kitob("Ikki eshik orasi", "O‘tkir Hoshimov", R.drawable.muqova3),
    Kitob("Shaytanat", "Tohir Malik", R.drawable.muqova4),
    Kitob("Mehrobdan chayon", "Abdulla Qodiriy", R.drawable.muqova5),
)
