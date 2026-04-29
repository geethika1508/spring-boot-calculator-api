package calculator;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CalculatorController {

    @PostMapping("/calculate")
    public String calculate(@RequestBody Request request) {

        String aStr = request.getA();
        String bStr = request.getB();
        String op = request.getOperator();

        boolean aIsRoman = RomanUtil.isRoman(aStr);
        boolean bIsRoman = RomanUtil.isRoman(bStr);

        if (aIsRoman != bIsRoman) {
            throw new IllegalArgumentException("Both inputs must be either Roman or numeric");
        }

        boolean isRoman = aIsRoman;

        int a;
        int b;

        try {
            a = isRoman ? RomanUtil.romanToInt(aStr) : Integer.parseInt(aStr);
            b = isRoman ? RomanUtil.romanToInt(bStr) : Integer.parseInt(bStr);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid number format");
        }

        int result;

        switch (op) {
            case "+": result = a + b; break;
            case "-": result = a - b; break;
            case "*": result = a * b; break;
            case "/":
                if (b == 0) throw new ArithmeticException("Cannot divide by zero");
                result = a / b;
                break;
            default:
                throw new IllegalArgumentException("Invalid operator");
        }

        if (isRoman && result <= 0) {
            throw new IllegalArgumentException("Roman numerals cannot represent zero or negative numbers");
        }

        return isRoman ? RomanUtil.intToRoman(result) : String.valueOf(result);
    }
}