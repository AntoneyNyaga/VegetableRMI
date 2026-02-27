package compute;

import java.util.Map;

public class CalculateCost implements Task {

    @Override
    public Object execute() {

        if (VegetableComputeEngine.vegetableTable.isEmpty()) {
            return "No vegetables in system.";
        }

        StringBuilder receipt = new StringBuilder();
        receipt.append("===== RECEIPT =====\n");

        for (Map.Entry<String, Double> entry :
                VegetableComputeEngine.vegetableTable.entrySet()) {

            receipt.append(entry.getKey())
                    .append(" - Price: ")
                    .append(entry.getValue())
                    .append("\n");
        }

        receipt.append("===================");

        return receipt.toString();
    }
}
