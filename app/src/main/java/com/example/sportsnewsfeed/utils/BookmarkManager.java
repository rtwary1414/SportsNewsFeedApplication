package com.example.sportsnewsfeed.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.sportsnewsfeed.models.NewsItem;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BookmarkManager {

    private static final String PREF_NAME = "bookmark_pref";
    private static final String KEY_BOOKMARKS = "saved_bookmarks";

    public static void saveBookmark(Context context, NewsItem item) {
        List<NewsItem> bookmarks = getBookmarks(context);

        for (NewsItem savedItem : bookmarks) {
            if (savedItem.getTitle().equals(item.getTitle())) {
                return;
            }
        }

        bookmarks.add(item);

        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_BOOKMARKS, new Gson().toJson(bookmarks));
        editor.apply();
    }

    public static List<NewsItem> getBookmarks(Context context) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = preferences.getString(KEY_BOOKMARKS, null);

        if (json == null) {
            return new ArrayList<>();
        }

        Type type = new TypeToken<List<NewsItem>>() {}.getType();
        return new Gson().fromJson(json, type);
    }
}