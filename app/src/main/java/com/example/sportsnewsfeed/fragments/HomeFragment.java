package com.example.sportsnewsfeed.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sportsnewsfeed.MainActivity;
import com.example.sportsnewsfeed.R;
import com.example.sportsnewsfeed.adapters.NewsAdapter;
import com.example.sportsnewsfeed.models.NewsItem;
import com.example.sportsnewsfeed.utils.DummyNewsData;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private List<NewsItem> allNews;
    private NewsAdapter latestAdapter;

    public HomeFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        RecyclerView featuredRecyclerView = view.findViewById(R.id.featuredRecyclerView);
        RecyclerView latestRecyclerView = view.findViewById(R.id.latestRecyclerView);
        EditText searchBar = view.findViewById(R.id.searchBar);
        ImageButton bookmarkButton = view.findViewById(R.id.bookmarkButton);

        List<NewsItem> featuredNews = DummyNewsData.getFeaturedNews();
        allNews = DummyNewsData.getAllNews();

        NewsAdapter featuredAdapter = new NewsAdapter(featuredNews, this::openDetailFragment, true);
        latestAdapter = new NewsAdapter(allNews, this::openDetailFragment, false);

        featuredRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false)
        );
        featuredRecyclerView.setAdapter(featuredAdapter);
        featuredRecyclerView.setNestedScrollingEnabled(false);

        latestRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        latestRecyclerView.setAdapter(latestAdapter);
        latestRecyclerView.setNestedScrollingEnabled(false);

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterNews(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        bookmarkButton.setOnClickListener(v ->
                ((MainActivity) requireActivity()).loadFragment(new BookmarksFragment(), true)
        );

        return view;
    }

    private void openDetailFragment(NewsItem item) {
        DetailFragment detailFragment = new DetailFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("newsItem", item);
        detailFragment.setArguments(bundle);

        ((MainActivity) requireActivity()).loadFragment(detailFragment, true);
    }

    private void filterNews(String query) {
        List<NewsItem> filteredList = new ArrayList<>();

        for (NewsItem item : allNews) {
            if (item.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                    item.getCategory().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(item);
            }
        }

        latestAdapter.updateList(filteredList);
    }
}