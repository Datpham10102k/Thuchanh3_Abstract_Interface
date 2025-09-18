//[Thực hành] Hệ các đối tượng hình học (v.2023)
public class ShapeMain {
    public static void main(String[] args) {
        Shape shape = new Shape();
        System.out.println(shape);

        shape = new Shape("red",false);
        System.out.println(shape);
    }
}