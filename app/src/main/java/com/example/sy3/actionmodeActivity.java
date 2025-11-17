package com.example.sy3;

import android.os.Bundle;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class actionmodeActivity extends AppCompatActivity {
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private ActionMode actionMode;
    private List<String> items;
    private ArrayList<Integer> selectedPositions = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.list_view2);

        // 初始化数据
        items = Arrays.asList("One", "Two", "Three", "Four", "Five");

        // 初始化ListView
        listView = findViewById(R.id.listView2);

        // 使用 ArrayAdapter 显示简单文本列表
        // 替换原来的ArrayAdapter初始化
        adapter = new ArrayAdapter<String>(this, R.layout.list_item2, R.id.item_text, items) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                ImageView icon = view.findViewById(R.id.item_icon);
                return view;
            }
        };
        listView.setAdapter(adapter);

        // 设置ListView为多选模式（这是触发ActionMode的关键）
        listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE_MODAL);

        // 设置多选模式的回调监听
        listView.setMultiChoiceModeListener(new AbsListView.MultiChoiceModeListener() {
            @Override
            public void onItemCheckedStateChanged(ActionMode mode, int position, long id, boolean checked) {
                // 更新选中项数量
                int count = listView.getCheckedItemCount();
                mode.setTitle(count + " selected");
            }

            @Override
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                // 加载菜单资源（下面会创建 context_menu.xml）
                MenuInflater inflater = mode.getMenuInflater();
                inflater.inflate(R.menu.context_menu, menu);
                return true;
            }

            @Override
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                if (item.getItemId() == R.id.menu_delete) {
                    // 删除选中的项
                    for (int i = selectedPositions.size() - 1; i >= 0; i--) {
                        int pos = selectedPositions.get(i);
                        items.remove(pos);
                    }
                    selectedPositions.clear();
                    adapter.notifyDataSetChanged();
                    mode.finish(); // 关闭ActionMode
                    Toast.makeText(actionmodeActivity.this, "已删除选中项", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            }


            @Override
            public void onDestroyActionMode(ActionMode mode) {
                actionMode = null;
                selectedPositions.clear();
                adapter.notifyDataSetChanged();
            }
        });
    }
}
