package com.globalpulse.app

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StoryDetailActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_STORY_ID = "story_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_story_detail)

        val story = StoryRepository.stories.find { it.id == intent.getIntExtra(EXTRA_STORY_ID, -1) }
            ?: StoryRepository.stories.first()

        findViewById<TextView>(R.id.detailCategory).text = story.category.uppercase()
        findViewById<TextView>(R.id.detailRegion).text = story.region
        findViewById<TextView>(R.id.detailTitle).text = story.title
        findViewById<TextView>(R.id.detailSummary).text = story.summary
        findViewById<TextView>(R.id.detailSource).text = story.source
        findViewById<TextView>(R.id.detailTime).text = story.time
        findViewById<TextView>(R.id.detailBody).text = story.body
        findViewById<TextView>(R.id.detailSymbol).text = story.symbol
        findViewById<android.view.View>(R.id.detailAccent).setBackgroundColor(story.accent)

        findViewById<ImageButton>(R.id.backButton).setOnClickListener { finish() }
        findViewById<ImageButton>(R.id.detailShare).setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, story.title)
                putExtra(Intent.EXTRA_TEXT, "${story.title}\n\n${story.summary}")
            }
            startActivity(Intent.createChooser(intent, "Share story"))
        }
    }
}
