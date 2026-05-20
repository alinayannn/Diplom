package com.com.map.fragments;

import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.com.map.R;

public class CrashMapFragment extends Fragment {
    private WebView webView;
    private String address = "32.3,23.5";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_crash_map, container, false);
        webView = view.findViewById(R.id.mapWebViewCrash);
        if (getArguments() != null) {
            address = getArguments().getString("coordinates");
        }

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);

        webView.setWebViewClient(new WebViewClient());

        String mapUrl = "https://www.google.com/maps/search/" + Uri.encode(address);


        // String mapUrl = "https://2gis.ru/search/" + Uri.encode(address);

        webView.loadUrl(mapUrl);

        return view;
    }
}