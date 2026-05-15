package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main)

        val recyclerView: RecyclerView = findViewById(R.id.newslist)


        val dataList = mutableListOf(

            "Искусственный интеллект меняет мир прямо сейчас.",
            "Кофе — это не просто напиток, это утренний ритуал.",
            "Программирование на Kotlin приносит удовольствие от чистоты кода.",
            "Путешествия расширяют кругозор и меняют восприятие реальности.",
            "Глубокий космос таит в себе миллионы неразгаданных тайн.",
            "Зеленый чай помогает сосредоточиться во время сложной работы.",
            "Разработка мобильных приложений — это сочетание логики и дизайна.",
            "Закат на берегу океана выглядит как ожившая картина художника.",
            "Чтение книг развивает воображение лучше любого фильма.",
            "Тишина в лесу прерывается только шелестом листьев и пением птиц.",
            "Алгоритмы сортировки — это база, которую должен знать каждый.",
            "Спорт закаляет не только тело, но и характер человека.",
            "Архитектура современных городов поражает своим масштабом.",
            "Музыка способна передать эмоции, для которых нет слов.",
            "Здоровый сон — залог продуктивности и хорошего настроения.",
            "Кибербезопасность становится критически важной в эпоху интернета.",
            "Фотография позволяет остановить мгновение и сохранить его навсегда.",
            "Облачные технологии делают данные доступными из любой точки мира.",
            "Изучение иностранных языков открывает двери в новые культуры.",
            "Велосипедная прогулка в парке — отличный способ перезагрузки.",
            "Минимализм в дизайне помогает сфокусироваться на главном.",
            "Космические телескопы позволяют нам заглянуть в прошлое Вселенной.",
            "Ритм большого города никогда не затихает ни на минуту.",
            "Экология и переработка отходов — вызов для нашего поколения.",
            "Виртуальная реальность скоро станет частью нашей повседневности.",
            "Аромат свежего хлеба напоминает о домашнем уюте.",
            "Квантовые компьютеры совершат революцию в вычислениях.",
            "Горные вершины всегда манят своей неприступной красотой.",
            "История человечества полна удивительных открытий и драм.",
            "Машинное обучение помогает находить закономерности в хаосе данных."
        )



        val finalList = mutableListOf<String>()
        for (i in 0 until dataList.size) {
            finalList.add("${dataList[i]} (Новость №${i + 1})")
        }

        recyclerView.adapter = NewsAdapter(finalList)
    }
}