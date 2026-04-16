package com.example.sportsnewsfeed.fragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sportsnewsfeed.MainActivity;
import com.example.sportsnewsfeed.R;
import com.example.sportsnewsfeed.adapters.NewsAdapter;
import com.example.sportsnewsfeed.models.NewsItem;
import com.example.sportsnewsfeed.utils.BookmarkManager;
import com.example.sportsnewsfeed.utils.DummyNewsData;

import java.util.ArrayList;
import java.util.List;

public class DetailFragment extends Fragment {

    public DetailFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        Button backBtn = view.findViewById(R.id.backBtn);
        ImageView detailImage = view.findViewById(R.id.detailImage);
        TextView detailTitle = view.findViewById(R.id.detailTitle);
        TextView detailDescription = view.findViewById(R.id.detailDescription);
        Button bookmarkBtn = view.findViewById(R.id.bookmarkBtn);
        RecyclerView relatedRecyclerView = view.findViewById(R.id.relatedRecyclerView);

        backBtn.setOnClickListener(v -> requireActivity()
                .getSupportFragmentManager()
                .popBackStack());

        Bundle bundle = getArguments();
        if (bundle == null) {
            return view;
        }

        NewsItem item = (NewsItem) bundle.getSerializable("newsItem");
        if (item == null) {
            return view;
        }

        detailImage.setImageResource(item.getImageResId());
        detailTitle.setText(item.getTitle());
        detailDescription.setText(item.getDescription());

        bookmarkBtn.setOnClickListener(v -> {
            BookmarkManager.saveBookmark(requireContext(), item);
            bookmarkBtn.setText("Bookmarked");
            Toast.makeText(getContext(), "Story bookmarked", Toast.LENGTH_SHORT).show();
        });

        List<NewsItem> relatedList = new ArrayList<>();
        for (NewsItem news : DummyNewsData.getRelatedNews(item.getCategory())) {
            if (!TextUtils.equals(news.getTitle(), item.getTitle())) {
                relatedList.add(news);
            }
        }

        NewsAdapter relatedAdapter = new NewsAdapter(relatedList, selectedItem -> {
            DetailFragment fragment = new DetailFragment();
            Bundle relatedBundle = new Bundle();
            relatedBundle.putSerializable("newsItem", selectedItem);
            fragment.setArguments(relatedBundle);
            ((MainActivity) requireActivity()).loadFragment(fragment, true);
        }, false);

        relatedRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        relatedRecyclerView.setAdapter(relatedAdapter);

        return view;
    }
}