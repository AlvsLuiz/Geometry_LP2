import java.util.Scanner;

class Main {
	static Scanner scanner = new Scanner(System.in);

	public static void menu() {
		Square square = new Square();
		Retangle retangle = new Retangle();
		Circle circle = new Circle();
		Triangle triangle = new Triangle();
		System.out.println("--- Menu ---");
		System.out.println("Qual a forma geometrica voce deseja calcular a area?");
		System.out.println("1 - Quadrado \n2 - Retangulo \n3 - Circulo\n4 - Triangulo");
		int selector = scanner.nextInt();
		switch (selector) {
			case 1:
				System.out.println("digite um numero inteiro, para o lado do quadrado:");
				int squareSide = scanner.nextInt();
				square.setSquareEdge(squareSide);
				System.out.println("Área: ");
				System.out.println(square.calculateArea(squareSide));
				square.printSquare();
				break;
				
			case 2:
				System.out.println("digite um numero inteiro, para o lado do retangulo:");
				int retangleEdge = scanner.nextInt();
				retangle.setRetangleEdge(retangleEdge);
				System.out.println("digite um numero inteiro, para a altura do retangulo:");
				int retangleHeight = scanner.nextInt();
				retangle.setRetangleHeight(retangleHeight);
				System.out.println("Área: ");
				System.out.println(retangle.calculateArea(retangleEdge, retangleHeight));
				retangle.printRetangle();
				break;
				
			case 3:
				System.out.println("digite um numero inteiro, para o raio do circulo:");
                int radius = scanner.nextInt();
                circle.setRadius(radius);
                System.out.println("Área: ");
                System.out.println(circle.circleArea(radius));
                circle.printCircle();
                break;
				
			case 4:
				System.out.println("digite um numero inteiro pra base do triangulo");
				int triangleBase = scanner.nextInt();
				triangle.setBase(triangleBase);
				System.out.println("digite um numero inteiro pra altura do triangulo");
				int triangleHeight = scanner.nextInt();
				triangle.setHeight(triangleHeight);
				System.out.println("area: " + triangle.printArea());
				triangle.printTriangle();
				break;
				
		}
}
	public static void main(String[] args) {
		menu();
	}

}
