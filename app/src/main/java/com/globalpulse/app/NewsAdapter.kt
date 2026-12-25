package com.globalpulse.app

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NewsAdapter(private val stories: MutableList<Story>) :
    RecyclerView.Adapter<NewsAdapter.StoryViewHolder>() {

    private val saved = mutableSetOf<Int>()

    inner class StoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val category: TextView = view.findViewById(R.id.category)
        val region: TextView = view.findViewById(R.id.region)
        val title: TextView = view.findViewById(R.id.title)
        val summary: TextView = view.findViewById(R.id.summary)
        val source: TextView = view.findViewById(R.id.source)
        val time: TextView = view.findViewById(R.id.time)
        val trend: TextView = view.findViewById(R.id.trend)
        val symbol: TextView = view.findViewById(R.id.symbol)
        val accent: View = view.findViewById(R.id.accent)
        val save: ImageButton = view.findViewById(R.id.save)
        val share: ImageButton = view.findViewById(R.id.share)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_story, parent, false)
        return StoryViewHolder(view)
    }

    override fun getItemCount() = stories.size

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        val story = stories[position]
        holder.category.text = story.category
        holder.region.text = story.region
        holder.title.text = story.title
        holder.summary.text = story.summary
        holder.source.text = story.source
        holder.time.text = story.time
        holder.trend.text = "↗ ${story.trend}"
        holder.symbol.text = story.symbol
        holder.accent.setBackgroundColor(story.accent)
        holder.save.setImageResource(if (saved.contains(story.id)) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark)

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, StoryDetailActivity::class.java)
            intent.putExtra(StoryDetailActivity.EXTRA_STORY_ID, story.id)
            holder.itemView.context.startActivity(intent)
        }
        holder.save.setOnClickListener {
            if (saved.contains(story.id)) saved.remove(story.id) else saved.add(story.id)
            notifyItemChanged(position)
        }
        holder.share.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, story.title)
                putExtra(Intent.EXTRA_TEXT, "${story.title}\n\n${story.summary}")
            }
            holder.itemView.context.startActivity(Intent.createChooser(intent, "Share story"))
        }
    }

    fun replace(next: List<Story>) {
        stories.clear()
        stories.addAll(next)
        notifyDataSetChanged()
    }
}
