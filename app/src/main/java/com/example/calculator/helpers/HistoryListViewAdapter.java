package com.example.calculator.helpers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.calculator.R;

import java.util.List;

public class HistoryListViewAdapter extends BaseAdapter {

    private Context context;
    private List<EquationModel> equations;

    public HistoryListViewAdapter(Context context, List<EquationModel> equations) {
        this.context = context;
        this.equations = equations;
    }


    @Override
    public int getCount() {
        return equations.size();
    }

    @Override
    public Object getItem(int position) {
        return equations.get(position);
    }

    @Override
    public long getItemId(int position) {
        return equations.get(position).getId();
    }

    static class ViewHolder {
        TextView expression;
        TextView answer;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null)
        {
            convertView = LayoutInflater.from(context).inflate(R.layout.history_row, parent, false);
            holder = new ViewHolder();
            holder.expression = convertView.findViewById(R.id.expression);
            holder.answer = convertView.findViewById(R.id.answer);
            convertView.setTag(holder);
        }
        else
        {
            holder = (ViewHolder)convertView.getTag();
        }

        EquationModel equation = equations.get(position);
        if (equation != null)
        {
            holder.expression.setText(equation.getExpression());
            holder.answer.setText(equation.getAnswer());
        }

        return convertView;
    }
}
