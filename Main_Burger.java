import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Main_Burger extends Application {

    Burger burger;

    ComboBox<String> burgerBox = new ComboBox<>();
    ListView<Ingredient> ingredientList = new ListView<>();
    TextArea output = new TextArea();

    @Override
    public void start(Stage stage) {

        burgerBox.getItems().addAll(
                "Beef Burger",
                "Chicken Burger",
                "Fish Burger"
        );

        Button btnSelect = new Button("Select Burger");
        Button btnAdd = new Button("Add Cheese");
        Button btnRemove = new Button("Remove Selected");
        Button btnCalculate = new Button("Calculate");
        Button btnClear = new Button("Clear");

        btnSelect.setOnAction(e -> {

            String type = burgerBox.getValue();

            if(type == null) return;

            burger = new Burger(type);

            burger.addIngredient(
                    new Ingredient("Bun",1.5,120,true));

            if(type.equals("Beef Burger")) {

                burger.addIngredient(
                        new Ingredient("Beef Patty",
                                5.0,250,true));
            }
            else if(type.equals("Chicken Burger")) {

                burger.addIngredient(
                        new Ingredient("Chicken Patty",
                                4.5,220,true));
            }
            else {

                burger.addIngredient(
                        new Ingredient("Fish Patty",
                                4.8,230,true));
            }

            ingredientList.setItems(
                    FXCollections.observableArrayList(
                            burger.ingredients));
        });

        btnAdd.setOnAction(e -> {

            if(burger == null) return;

            burger.addIngredient(
                    new Ingredient("Cheese",
                            1.0,
                            80,
                            false));

            ingredientList.setItems(
                    FXCollections.observableArrayList(
                            burger.ingredients));
        });

        btnRemove.setOnAction(e -> {

            Ingredient item =
                    ingredientList.getSelectionModel()
                            .getSelectedItem();

            if(item == null) return;

            burger.removeIngredient(item);

            ingredientList.setItems(
                    FXCollections.observableArrayList(
                            burger.ingredients));
        });

        btnCalculate.setOnAction(e -> {

            double price = burger.getPrice();
            int calories = burger.getCalories();

            output.setText(
                    "Burger : " + burger.name +
                    "\nPrice : RM" + price +
                    "\nCalories : " + calories
            );
        });

        btnClear.setOnAction(e -> {

            burger = null;
            ingredientList.getItems().clear();
            output.clear();
        });

        VBox root = new VBox(10);

        root.getChildren().addAll(
                burgerBox,
                btnSelect,
                ingredientList,
                btnAdd,
                btnRemove,
                btnCalculate,
                btnClear,
                output
        );

        Scene scene =
                new Scene(root,400,500);

        stage.setTitle("Burger System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    static class Ingredient {

        String name;
        double price;
        int calories;
        boolean required;

        Ingredient(String name,
                   double price,
                   int calories,
                   boolean required) {

            this.name = name;
            this.price = price;
            this.calories = calories;
            this.required = required;
        }

        public String toString() {
            return name;
        }
    }

    static class Burger {

        String name;

        ArrayList<Ingredient> ingredients =
                new ArrayList<>();

        Burger(String name) {
            this.name = name;
        }

        void addIngredient(Ingredient i) {

            for(Ingredient item : ingredients) {

                if(item.name.equals(i.name))
                    return;
            }

            ingredients.add(i);
        }

        void removeIngredient(Ingredient i) {

            if(i.required)
                return;

            ingredients.remove(i);
        }

        double getPrice() {

            double total = 0;

            for(Ingredient i : ingredients) {
                total += i.price;
            }

            return total;
        }

        int getCalories() {

            int total = 0;

            for(Ingredient i : ingredients) {
                total += i.calories;
            }

            return total;
        }
    }
}