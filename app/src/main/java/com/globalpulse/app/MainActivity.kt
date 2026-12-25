package com.globalpulse.app

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout

class MainActivity : AppCompatActivity() {
    private lateinit adapter: NewsAdapter
    private lateinit refresh: SwipeRefreshLayout
    private lateinit tabs: LinearLayout
    private var activeCategory = "For You"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.newsList)
        refresh = findViewById(R.id.swipeRefresh)
        tabs = findViewById(R.id.categoryTabs)
        adapter = NewsAdapter(StoryRepository.stories.toMutableList())
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        findViewById<ImageButton>(R.id.searchButton).setOnClickListener { showSearch() }
        findViewById<ImageButton>(R.id.profileButton).setOnClickListener { showProfile() }
        refresh.setColorSchemeResources(R.color.primary)
        refresh.setOnRefreshListener {
            Handler(Looper.getMainLooper()).postDelayed({
                refresh.isRefreshing = false
                applyFilter(activeCategory)
            }, 700)
        }
        buildTabs()
    }

    private fun buildTabs() {
        tabs.removeAllViews()
        StoryRepository.categories().forEach { category ->
            val tab = LayoutInflater.from(this).inflate(R.layout.item_category_tab, tabs, false) as TextView
            tab.text = category
            tab.isSelected = category == activeCategory
            tab.setOnClickListener {
                activeCategory = category
                for (i in 0 until tabs.childCount) {
                    tabs.getChildAt(i).isSelected = tabs.getChildAt(i) == tab
                }
                applyFilter(category)
            }
            tabs.addView(tab)
        }
    }

    private fun applyFilter(category: String) {
        val filtered = if (category == "For You") StoryRepository.stories
        else StoryRepository.stories.filter { it.category == category }
        adapter.replace(filtered)
    }

    private fun showSearch() {
        val container = LayoutInflater.from(this).inflate(R.layout.dialog_search, null)
        val input = container.findViewById<EditText>(R.id.searchInput)
        val results = container.findViewById<TextView>(R.id.searchResults)
        val dialog = AlertDialog.Builder(this)
            .setView(container)
            .setPositiveButton("Close", null)
            .create()
        input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s?.toString()?.trim()?.lowercase().orEmpty()
                val matches = if (query.isEmpty()) StoryRepository.stories
                else StoryRepository.stories.filter {
                    "${it.title} ${it.summary} ${it.category} ${it.region}".lowercase().contains(query)
                }
                results.text = if (matches.isEmpty()) "No stories found"
                else matches.joinToString("\n\n") { "• ${it.title}" }
                adapter.replace(matches)
            }
        })
        dialog.setOnDismissListener { applyFilter(activeCategory) }
        dialog.show()
        input.requestFocus()
    }

    private fun showProfile() {
        AlertDialog.Builder(this)
            .setTitle("GlobalPulse")
            .setMessage("Your personalized global news briefing\n\nOffline MVP • 10 demo stories")
            .setPositiveButton("Done", null)
            .show()
    }
}
