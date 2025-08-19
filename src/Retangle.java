public class Retangle {
	private int retangleEdge;
	private int retangleHeight;
	
	public void setRetangleEdge(int retangleEdge) {
		this.retangleEdge = retangleEdge;
	}
	public int getRetangleEdge() {
		return retangleEdge;
	}
	public void setRetangleHeight(int retangleHeight) {
		this.retangleHeight = retangleHeight;
	}
	public int getRetangleHeight() {
		return retangleHeight;
	}
	public int calculateArea(int retangleEdge, int retangleHeight) {
		int retangleArea = retangleEdge * retangleHeight;
		return retangleArea;
	}
	
	public void printRetangle() {
		for (int i = 0; i < retangleHeight; i++) {
            for (int j = 0; j < retangleEdge; j++) { 
                System.out.print(" * ");
            }
            System.out.println();
        }
	}
}
