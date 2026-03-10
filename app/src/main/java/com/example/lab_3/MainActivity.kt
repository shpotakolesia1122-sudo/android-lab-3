package com.example.lab_3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView



class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var itemList: ArrayList<ItemModel>
    private lateinit var itemAdapter: ItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        itemList = arrayListOf(
            ItemModel("Елемент 1", "Опис першого елемента"),
            ItemModel("Елемент 2", "Опис другого елемента"),
            ItemModel("Елемент 3", "Опис третього елемента"),
            ItemModel("Елемент 4", "Опис четвертого елемента"),
            ItemModel("Елемент 5", "Опис п’ятого елемента")
        )

        itemAdapter = ItemAdapter(itemList)
        recyclerView.adapter = itemAdapter
    }
}