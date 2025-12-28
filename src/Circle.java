public class Circle extends Figure{
    @Override
    public double calculateArea(double radius, double pi){
        double result = pi * (radius * radius);
        return result;
    }
}
