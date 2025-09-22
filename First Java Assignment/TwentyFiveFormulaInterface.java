// Program TwentyFiveFormulaInterface: This program creates an interface FORMULA
// and uses it in classes for different mathematical formulas.
interface FORMULA {
    void showFormula();
}

class AreaOfCircle implements FORMULA {
    public void showFormula() {
        System.out.println("Area of Circle = π * r^2");
    }
}

class PerimeterOfSquare implements FORMULA {
    public void showFormula() {
        System.out.println("Perimeter of Square = 4 * side");
    }
}

public class TwentyFiveFormulaInterface {
    public static void main(String[] args) {
        FORMULA f1 = new AreaOfCircle();
        FORMULA f2 = new PerimeterOfSquare();

        f1.showFormula();
        f2.showFormula();
    }
}
