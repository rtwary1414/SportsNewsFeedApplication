package com.example.sportsnewsfeed.utils;

import com.example.sportsnewsfeed.R;
import com.example.sportsnewsfeed.models.NewsItem;

import java.util.ArrayList;
import java.util.List;

public class DummyNewsData {

    public static List<NewsItem> getAllNews() {
        List<NewsItem> list = new ArrayList<>();

        list.add(new NewsItem(
                "Football Finals Heat Up",
                "A close football match ended with a dramatic goal in the final minutes.",
                "Football",
                R.drawable.football1
        ));

        list.add(new NewsItem(
                "Cricket Team Wins Series",
                "The home side secured the series after a strong bowling performance.",
                "Cricket",
                R.drawable.cricket1
        ));

        list.add(new NewsItem(
                "Basketball Star Scores 40",
                "A top player led the team with an excellent performance on the court.",
                "Basketball",
                R.drawable.basketball1
        ));

        list.add(new NewsItem(
                "Tennis Open Begins",
                "Top seeded players advanced comfortably to the next round.",
                "Tennis",
                R.drawable.tennis1
        ));

        list.add(new NewsItem(
                "Football Coach Announces Squad",
                "The national coach revealed the final squad for the upcoming tournament.",
                "Football",
                R.drawable.football2
        ));

        list.add(new NewsItem(
                "Cricket Captain Praises Team",
                "The captain appreciated the full team effort after the win.",
                "Cricket",
                R.drawable.cricket2
        ));

        return list;
    }

    public static List<NewsItem> getFeaturedNews() {
        List<NewsItem> all = getAllNews();
        List<NewsItem> featured = new ArrayList<>();

        for (int i = 0; i < 3 && i < all.size(); i++) {
            featured.add(all.get(i));
        }

        return featured;
    }

    public static List<NewsItem> getRelatedNews(String category) {
        List<NewsItem> all = getAllNews();
        List<NewsItem> related = new ArrayList<>();

        for (NewsItem item : all) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                related.add(item);
            }
        }

        return related;
    }
}