package task5;

import java.util.Collections;
import java.util.List;

public class StudentResult {

    private final String name;
    private final List<Double> marks;
    private final double total;
    private final double maxTotal;
    private final double percentage;
    private final String grade;

    public StudentResult(String name, List<Double> marks, double total, double maxTotal, double percentage, String grade) {
        this.name = name;
        this.marks = Collections.unmodifiableList(marks);
        this.total = total;
        this.maxTotal = maxTotal;
        this.percentage = percentage;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public List<Double> getMarks() {
        return marks;
    }

    public double getTotal() {
        return total;
    }

    public double getMaxTotal() {
        return maxTotal;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getGrade() {
        return grade;
    }
}
