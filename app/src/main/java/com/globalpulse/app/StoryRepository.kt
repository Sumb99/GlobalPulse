package com.globalpulse.app

object StoryRepository {
    val stories = listOf(
        Story(1, "Global clean-energy investment reaches a new record", "A surge in solar, storage and grid projects is reshaping the world's energy market.", "World", "Global", "Global Desk", "12 min ago", 94, 0xFF6D5DF7.toInt(), "⚡",
            "Investment in clean-energy infrastructure has reached another record as governments and private companies accelerate plans for power grids, battery storage and renewable generation.\n\nAnalysts say the combination of lower technology costs and stronger policy support is changing the pace of the global energy transition."),
        Story(2, "Pacific nations agree to expand regional rescue network", "Twelve nations announced a shared emergency response system for natural disasters.", "World", "Asia Pacific", "The World Review", "28 min ago", 88, 0xFF0EA5A8.toInt(), "◎",
            "Pacific nations have agreed to expand a regional rescue and logistics network designed to respond more quickly to cyclones, earthquakes and extreme weather.\n\nThe plan includes shared communications, coordinated air transport and a joint training program."),
        Story(3, "European markets rise as technology shares rebound", "Major indices advanced after a strong day for semiconductor and software companies.", "Business", "Europe", "Market Wire", "41 min ago", 91, 0xFF3B82F6.toInt(), "↗",
            "European markets opened higher after technology shares rallied across the region. Investors pointed to improved demand forecasts and stronger-than-expected corporate guidance.\n\nTrading remained active through the afternoon as transport and industrial shares also moved higher."),
        Story(4, "AI tools help researchers map coral recovery", "Marine scientists are using visual analysis to track reef health across several oceans.", "Science", "Global", "Science Today", "1 hr ago", 79, 0xFF14B8A6.toInt(), "◉",
            "A new generation of marine-analysis tools is helping researchers map coral recovery and identify reefs that need immediate protection.\n\nThe system compares thousands of underwater images and can flag changes in coral cover much faster than manual surveys."),
        Story(5, "New climate accord puts cities at the center", "Mayors receive a larger role in funding resilient housing and public transport.", "Climate", "Americas", "Climate Monitor", "2 hrs ago", 86, 0xFF22C55E.toInt(), "●",
            "The latest international climate agreement gives cities a stronger role in delivering emissions targets and adapting infrastructure to extreme weather.\n\nFunding will prioritize low-carbon transit, flood protection and efficient public buildings."),
        Story(6, "Breakthrough treatment enters final global trials", "Researchers begin a large international study for a new immune disorder therapy.", "Health", "Global", "Health Journal", "2 hrs ago", 83, 0xFFE879A9.toInt(), "✚",
            "A promising therapy for an immune disorder has entered final-stage international trials. The study will enroll participants at hospitals across three continents.\n\nResearchers say the next results will be critical in determining whether the treatment can be used broadly."),
        Story(7, "Space telescope captures first view of distant galaxy", "The new image provides clues about how early stars formed.", "Science", "Space", "Cosmos Daily", "3 hrs ago", 76, 0xFF8B5CF6.toInt(), "✦",
            "A deep-space telescope has returned its first detailed view of a distant galaxy formed in the early universe.\n\nScientists will use the data to study star formation, heavy elements and the structure of the young galaxy."),
        Story(8, "Coastal cities test floating neighborhood designs", "The new districts combine flood-resistant housing with restored wetlands.", "Climate", "Europe", "Urban Future", "4 hrs ago", 72, 0xFF0891B2.toInt(), "≈",
            "Several coastal cities are testing floating and flood-ready neighborhoods that can adapt as water levels change.\n\nThe proposals combine elevated homes, wetland restoration and shared public spaces."),
        Story(9, "Champions League quarter-finals deliver a night of drama", "Two late goals changed the picture across the tournament.", "Sports", "Europe", "The Sports Desk", "5 hrs ago", 68, 0xFFF97316.toInt(), "●",
            "A dramatic round of quarter-final matches produced two late winners and left the competition wide open.\n\nFans across Europe watched closely as the decisive second legs approach."),
        Story(10, "Independent filmmakers gain a new global platform", "A streaming partnership will bring festival films to audiences worldwide.", "Culture", "Global", "Culture Wire", "6 hrs ago", 64, 0xFFEC4899.toInt(), "▶",
            "A major international platform has announced a partnership to distribute independent films after their festival premieres.\n\nThe initiative aims to give local productions a larger international audience.")
    )

    fun categories(): List<String> = listOf("For You", "World", "Business", "Science", "Climate", "Health", "Sports", "Culture")
}
