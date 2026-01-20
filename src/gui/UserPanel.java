package gui;

import comparators.HorseComparators;
import enums.HorseCondition;
import horseStableSystem.Horse;
import horseStableSystem.Stable;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class UserPanel extends JPanel {

    private JTable horseTable;
    private JTable stableTable;

    private GenericTableModel<Horse> horseModel;
    private GenericTableModel<Stable> stableModel;

    private JComboBox conditionFilterBox;
    private JTextField nameFilterField;
    private List<Stable> stables;

    public UserPanel(String login, List<Stable> stables) {
        this.stables = stables;
        setLayout(new BorderLayout());

        // tworzenie tabeli z modelami generycznymi dla stadnin i koni
        createStableModel();
        createHorseModel();
        createFilterPanel();
        ///

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(stableTable),
                new JScrollPane(horseTable));
        splitPane.setDividerLocation(250);
        add(splitPane, BorderLayout.CENTER);
    }

    // tutaj tworze model do tabeli stadnin
    public void createStableModel() {
        stableModel = new GenericTableModel<>(
                stables,
                List.of("Stable name: ", "Current capacity: "),
                List.of(Stable::getStableName, Stable::getMaxCapacity, Stable::getHorseList)
        );
        stableTable = new JTable(stableModel);
        //stableTable.setModel(stableModel);
        stableTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stableTable.getSelectionModel().addListSelectionListener(e ->{
            if(!e.getValueIsAdjusting()) loadHorses();
        });
    }

    private void createHorseModel() {
        horseModel = new GenericTableModel<>(
                List.of(),
                List.of("Name", "Age", "Breed", "Price", "Weight", "Condition", "Type"),
                List.of(
                        Horse::getHorseName,
                        Horse::getHorseAge,
                        Horse::getHorseBreed,
                        Horse::getHorsePrice,
                        Horse::getHorseWeight,
                        Horse::getHorseCondition,
                        Horse::getHorseType
                )
        );

        horseTable = new JTable(horseModel);
        horseTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void createFilterPanel() {
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        nameFilterField = new JTextField(15);
        nameFilterField.addActionListener(e -> applyFilters());

        conditionFilterBox = new JComboBox<>(HorseCondition.values());
        conditionFilterBox.insertItemAt(null, 0);
        conditionFilterBox.setSelectedIndex(0);
        conditionFilterBox.addActionListener(e -> applyFilters());

        //  po cenie
        JButton sortPriceBtn = new JButton("Sort by Price");
        sortPriceBtn.addActionListener(e -> {
            List<Horse> sorted = horseModel.getData().stream()
                    .sorted(HorseComparators.compareByPrice)
                    .collect(Collectors.toList());
            horseModel.setData(sorted);
        });

        // po wieku
        JButton sortAgeBtn = new JButton("Sort by Age");
        sortAgeBtn.addActionListener(e -> {
            List<Horse> sorted = horseModel.getData().stream()
                    .sorted(HorseComparators.compareByAge)
                    .collect(Collectors.toList());
            horseModel.setData(sorted);
        });

        filterPanel.add(new JLabel("Filter by name:"));
        filterPanel.add(nameFilterField);
        filterPanel.add(new JLabel("Filter by condition:"));
        filterPanel.add(conditionFilterBox);
        filterPanel.add(sortPriceBtn);
        filterPanel.add(sortAgeBtn);

        add(filterPanel, BorderLayout.NORTH);
    }

    private void loadHorses() {
        int row = stableTable.getSelectedRow();
        if (row < 0) return;

        Stable stable = stableModel.getRow(row);
        horseModel.setData(stable.getHorseList());
    }

    private void applyFilters() {
        int row = stableTable.getSelectedRow();
        if (row < 0) return;

        Stable stable = stableModel.getRow(row);

        List<Horse> filtered = stable.getHorseList();

        String nameFilter = nameFilterField.getText().trim().toLowerCase();
        if (!nameFilter.isEmpty()) {
            filtered = filtered.stream()
                    .filter(h -> h.getHorseName().toLowerCase().contains(nameFilter))
                    .collect(Collectors.toList());
        }

        HorseCondition selectedCondition = (HorseCondition) conditionFilterBox.getSelectedItem();
        if (selectedCondition != null) {
            filtered = filtered.stream()
                    .filter(h -> h.getHorseCondition() == selectedCondition)
                    .collect(Collectors.toList());
        }

        horseModel.setData(filtered);
    }
}
