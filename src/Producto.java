public class Producto {
     private String nombre;
    private double precio;
    private String color;
  private int stock;
  public Producto(String nombre, double precio, String color, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.color = color;
        this.stock = stock;


  }
  public String getNombre() {
      return nombre;
  }
  public double getPrecio() {
      return precio;
  }
  public String getColor() {
      return color;
  }
  public int getStock() {
      return stock;
  }
  public void setStock(int stock) {
      if (stock<0){System.out.println("tienes que comoprar");}
      else if (stock>99){System.out.println("tienes de sobra");}
      else {
          this.stock = stock;
      }


  }
  @Override
  public String toString() {
      return "Es "+nombre+" tiene un precio de : " +precio+ " euros ,es de color " +color+ " y nos quedan : "+stock;
  }

}
