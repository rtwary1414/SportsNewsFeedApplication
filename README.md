# SportsNewsFeedApp

An Android application that displays sports news using a clean and interactive UI.

## Features

- Featured sports news section (horizontal RecyclerView)
- Latest sports news section (vertical RecyclerView)
- Search news by title or category
- Bookmark favorite news articles
- Detailed news screen
- Fragment-based navigation
- Clean Material UI design

## Tech Stack

- Java
- Android Studio
- RecyclerView
- Fragments
- XML Layouts

## Project Structure

- MainActivity.java -> Hosts fragments
- HomeFragment.java -> Main news dashboard
- DetailFragment.java -> Shows selected news details
- BookmarksFragment.java -> Displays saved bookmarks
- NewsAdapter.java -> Binds news data to RecyclerView
- DummyNewsData.java -> Provides sample news data
- BookmarkManager.java -> Manages bookmarks locally

## How It Works

1. App launches into HomeFragment
2. Featured and Latest news are loaded
3. User can search by sport category or title
4. Clicking a news item opens Detail screen
5. Bookmark button saves favorite news
6. Bookmarks page displays saved items

## Screens Included

- Home Screen
- Search
- News Details
- Bookmarks
