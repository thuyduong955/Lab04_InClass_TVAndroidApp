package com.example.tvandroidapp;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;

/**
 * MainActivity cho Modern Family TV App.
 * Với ứng dụng Android TV sử dụng Leanback, chúng ta kế thừa từ FragmentActivity 
 * để hỗ trợ các BrowseSupportFragment mượt mà hơn.
 */
public class MainActivity extends FragmentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Nạp layout activity_main.xml chứa MainFragment
        setContentView(R.layout.activity_main);
    }
}
