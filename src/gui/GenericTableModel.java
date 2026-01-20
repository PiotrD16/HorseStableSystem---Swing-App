package gui;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.util.function.Function;

public class GenericTableModel<T> extends AbstractTableModel {

    private List<T> data;
    private final List<String> columnNames;
    private final List<Function<T, Object>> getters;

    public GenericTableModel(List<T> data, List<String> columnNames, List<Function<T, Object>> getters) {
        this.data = data;
        this.columnNames = columnNames;
        this.getters = getters;
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.size();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return getters.get(columnIndex).apply(data.get(rowIndex));
    }

    @Override
    public String getColumnName(int column) {
        return columnNames.get(column);
    }

    public T getRow(int row) {
        return data.get(row);
    }

    public void setData(List<T> data){
        this.data = data;
        fireTableDataChanged();
    }

    public List<T> getData(){
        return data;
    }
}
