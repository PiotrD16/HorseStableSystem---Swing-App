package gui;

import comparators.HorseComparators;
import enums.HorseCondition;
import enums.HorseType;
import exceptions.HorseNotFoundException;
import exceptions.StableFullException;
import horseStableSystem.Horse;
import horseStableSystem.Stable;
import horseStableSystem.StableManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class AdminPanel extends JPanel {
    private JTable horseTable;
    private JTable stableTable;

    private GenericTableModel<Horse> horseModel;
    private GenericTableModel<Stable> stableModel;

    private JComboBox<HorseCondition> conditionFilterBox;
    private JTextField nameFilterField;
    private StableManager stableManager;

    public AdminPanel(String login, List<Stable> stables) throws HorseNotFoundException, StableFullException {
        this.stableManager = new StableManager();
        stables.forEach(stableManager::addStable);

        setLayout(new BorderLayout());

        createStableModel();
        createHorseModel();
        createFilterPanel();
        createAdminButtons();

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(stableTable),
                new JScrollPane(horseTable));
        splitPane.setDividerLocation(250);
        add(splitPane, BorderLayout.CENTER);
    }

    private void createStableModel() {
        stableModel = new GenericTableModel<>(
                stableManager.getAllStables(),
                List.of("Stable name", "Max capacity"),
                List.of(Stable::getStableName, Stable::getMaxCapacity)
        );
        stableTable = new JTable(stableModel);
        stableTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stableTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadHorses();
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

        JButton sortPriceBtn = new JButton("Sort by Price");
        sortPriceBtn.addActionListener(e -> {
            List<Horse> sorted = horseModel.getData().stream()
                    .sorted(HorseComparators.compareByPrice)
                    .collect(Collectors.toList());
            horseModel.setData(sorted);
        });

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

    private void createAdminButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        // Stadniny
        JButton addStableBtn = new JButton("Add Stable");
        addStableBtn.addActionListener(e -> addStable());
        JButton removeStableBtn = new JButton("Remove Stable");
        removeStableBtn.addActionListener(e -> removeStable());

        // Konie
        JButton addHorseBtn = new JButton("Add Horse");
        addHorseBtn.addActionListener(e -> {
            try {
                addHorse();
            } catch (StableFullException ex) {
                throw new RuntimeException(ex);
            }
        });

        JButton removeHorseBtn = new JButton("Remove Horse");
        removeHorseBtn.addActionListener(e -> {
            try {
                removeHorse();
            } catch (HorseNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        });

        JButton editHorseBtn = new JButton("Edit Horse");
        editHorseBtn.addActionListener(e -> editHorse());

        buttonPanel.add(addStableBtn);
        buttonPanel.add(removeStableBtn);
        buttonPanel.add(addHorseBtn);
        buttonPanel.add(removeHorseBtn);
        buttonPanel.add(editHorseBtn);

        add(buttonPanel, BorderLayout.SOUTH);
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

    private void addHorse() throws StableFullException {
        int row = stableTable.getSelectedRow();
        if (row < 0) return;

        Stable stable = stableModel.getRow(row);
        Horse newHorse = new Horse("NewHorse", 0, 0, HorseCondition.Healthy, HorseType.Hot_blooded, "Breed", 0);
        stable.addHorse(newHorse);
        horseModel.setData(stable.getHorseList());
    }

    private void removeHorse() throws HorseNotFoundException {
        int row = horseTable.getSelectedRow();
        int stableRow = stableTable.getSelectedRow();
        if (row < 0 || stableRow < 0) return;

        Stable stable = stableModel.getRow(stableRow);
        Horse horse = horseModel.getRow(row);
        stable.removeHorse(horse);
        horseModel.setData(stable.getHorseList());
    }

    private void editHorse() {
        int row = horseTable.getSelectedRow();
        int stableRow = stableTable.getSelectedRow();
        if (row < 0 || stableRow < 0) return;

        Stable stable = stableModel.getRow(stableRow);
        Horse horse = horseModel.getRow(row);

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));

        JTextField nameField = new JTextField(horse.getHorseName());
        JTextField breedField = new JTextField(horse.getHorseBreed());
        JTextField ageField = new JTextField(String.valueOf(horse.getHorseAge()));
        JTextField priceField = new JTextField(String.valueOf(horse.getHorsePrice()));
        JTextField weightField = new JTextField(String.valueOf(horse.getHorseWeight()));
        JComboBox<HorseCondition> conditionBox = new JComboBox<>(HorseCondition.values());
        conditionBox.setSelectedItem(horse.getHorseCondition());
        JComboBox<HorseType> typeBox = new JComboBox<>(HorseType.values());
        typeBox.setSelectedItem(horse.getHorseType());

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Breed:"));
        panel.add(breedField);
        panel.add(new JLabel("Age:"));
        panel.add(ageField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);
        panel.add(new JLabel("Weight:"));
        panel.add(weightField);
        panel.add(new JLabel("Condition:"));
        panel.add(conditionBox);
        panel.add(new JLabel("Type:"));
        panel.add(typeBox);

        int result = JOptionPane.showConfirmDialog(this, panel,
                "Edit Horse", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                horse.setHorseName(nameField.getText());
                horse.setHorseBreed(breedField.getText());
                horse.setHorseAge(Integer.parseInt(ageField.getText()));
                horse.setHorsePrice(Double.parseDouble(priceField.getText()));
                horse.setHorseWeight(Double.parseDouble(weightField.getText()));
                horse.setHorseCondition((HorseCondition) conditionBox.getSelectedItem());
                horse.setHorseType((HorseType) typeBox.getSelectedItem());

                horseModel.setData(stable.getHorseList());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age, Price and Weight must be numbers!",
                        "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void addStable() {
        JTextField nameField = new JTextField();
        JTextField capacityField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        panel.add(new JLabel("Stable name:"));
        panel.add(nameField);
        panel.add(new JLabel("Max capacity:"));
        panel.add(capacityField);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Add Stable",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText().trim();
                int capacity = Integer.parseInt(capacityField.getText());

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Stable name cannot be empty!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean exists = stableManager.getAllStables().stream()
                        .anyMatch(s -> s.getStableName().equalsIgnoreCase(name));
                if (exists) {
                    JOptionPane.showMessageDialog(this,
                            "Stable with this name already exists!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Stable newStable = new Stable(name, capacity);
                stableManager.addStable(newStable);

                stableModel.setData(stableManager.getAllStables());

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Capacity must be a number!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void removeStable() {
        int row = stableTable.getSelectedRow();
        if (row < 0) return;

        Stable stable = stableModel.getRow(row);

        stableManager.removeStable(stable);
        stableModel.setData(stableManager.getAllStables());
        horseModel.setData(List.of());
    }
}
