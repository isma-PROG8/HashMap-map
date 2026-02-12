import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class Main {
    public static void main(String[] args) {
        ArrayList<Producto> productos = new ArrayList<Producto>();
        productos.add(new Producto("Auriculares", 24.95, "blanco", 49));
        productos.add(new Producto("Tablet", 149.99, "gris", 4));
        productos.add(new Producto("Procesador", 349.15, "negro", 19));
        productos.add(new Producto("Lapiz tactil", 14.90, "blanco", 114));
        double precioFiltrado=31.50;
        ArrayList<Producto>productosFiltrados=filtrarPorPrecio(productos,precioFiltrado);
        System.out.println("productos con precio >= "+precioFiltrado+ ":");
        for(Producto p:productosFiltrados){
            System.out.println(p);
        }
        int stockFiltrado=5;
        ArrayList<Producto> stock  = filtrarPorStock(productos,stockFiltrado);
        System.out.println("los productos con stock <"+stockFiltrado+ ": ");
        for(Producto p: stock){
            System.out.println(p.getNombre());
        }
        String colorFiltrado="rojo";
        ArrayList<Producto>color1=filtrarPorColor(productos,colorFiltrado);
        System.out.println("Los productos que son de color "+colorFiltrado+ " son : ");
        for (Producto p : color1) {
            System.out.println(p);
        }
        HashMap<String, ArrayList<Producto>> mapa = agruparPorColor(productos);

        for (String color : mapa.keySet()) {
            System.out.println("Color: " + color);
            for (Producto p : mapa.get(color)) {
                System.out.println("  - " + p.getNombre());
            }
        }
        Map<String, Integer> mapaStock = stockPorProducto(productos);

        for (String nombre : mapaStock.keySet()) {
            System.out.println(nombre + " → " + mapaStock.get(nombre));
        }
        Map<String,Integer> stockPorColor = sumarStockPorColor(productos);

        for (String color : stockPorColor.keySet()) {
            System.out.println(color + " → " + stockPorColor.get(color));
        }
        HashMap<String, ArrayList<String>> mapaPorColor = productosPorColor(productos);

        for (String color : mapaPorColor.keySet()) {
            System.out.println(color + " → " + mapaPorColor.get(color));
        }
        Map<String, Double> precioSumadoPorColor = precioTotalPorColor(productos);
        for (String color : precioSumadoPorColor.keySet()) {
            System.out.println(color + "----" + precioSumadoPorColor.get(color));
        }
        Map<String, Integer> productosBajoStock = contarProductosPorStockBajo(productos, 50);

        for (String color : productosBajoStock.keySet()) {
            System.out.println(color + " → " + productosBajoStock.get(color));
        }



    }


    public static ArrayList<Producto> filtrarPorPrecio(ArrayList<Producto> productos, double precioMenor) {
        ArrayList<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= precioMenor) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public static ArrayList<Producto> filtrarPorStock(ArrayList<Producto> productos, int stockFiltrado) {
        ArrayList<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() < stockFiltrado) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public static ArrayList<Producto> filtrarPorColor(ArrayList<Producto> productos, String colorFiltrado) {
        ArrayList<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getColor().equals(colorFiltrado)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public static HashMap<String, ArrayList<Producto>> agruparPorColor(ArrayList<Producto> productos) {

        HashMap<String, ArrayList<Producto>> resultado = new HashMap<>();

        for (Producto p : productos) {
            String color = p.getColor();

            if (!resultado.containsKey(color)) {
                resultado.put(color, new ArrayList<>());
            }

            resultado.get(color).add(p);
        }

        return resultado;
    }

    public static HashMap<String, Integer> stockPorProducto(ArrayList<Producto> productos) {
        HashMap<String, Integer> resultado = new HashMap<>();
        for (Producto p : productos) {
            String p1 = p.getNombre();
            int s1 = p.getStock();
            resultado.put(p1, s1);

        }
        return resultado;
    }

    public static Map<String, Integer> sumarStockPorColor(ArrayList<Producto> productos) {
        Map<String, Integer> resultado = new HashMap<>();
        for (Producto p : productos) {
            String color = p.getColor();
            int stock = p.getStock();
            if (!resultado.containsKey(color)) {
                resultado.put(color, stock);
            } else {
                int stockActual = resultado.get(color);
                resultado.put(color, stockActual + stock);
            }

        }
        return resultado;
    }

    public static HashMap<String, ArrayList<String>> productosPorColor(ArrayList<Producto> productos) {
        HashMap<String, ArrayList<String>> resultado = new HashMap<>();
        for (Producto p : productos) {
            String color = p.getColor();
            String nombre = p.getNombre();
            if (!resultado.containsKey(color)) {
                resultado.put(color, new ArrayList<>());
            }
            resultado.get(color).add(nombre);
        }
        return resultado;
    }

    public static Map<String, Double> precioTotalPorColor(ArrayList<Producto> productos) {
        Map<String, Double> resultado = new HashMap<>();
        for (Producto p : productos) {
            String color = p.getColor();
            double precio = p.getPrecio();
            if (!resultado.containsKey(color)) {
                resultado.put(color, precio);
            } else {
                double precioActual = resultado.get(color);
                resultado.put(color, precioActual + precio);
            }

        }
        return resultado;
    }


    public static Map<String, Integer> contarProductosPorStockBajo(ArrayList<Producto> productos, int limiteStock) {
        Map<String, Integer> resultado = new HashMap<>();

        for (Producto p : productos) {
            int stock = p.getStock();
            String color = p.getColor();

            if (stock < limiteStock) { // solo productos que cumplen el filtro
                if (!resultado.containsKey(color)) {
                    resultado.put(color,1); // primera vez
                } else {
                    int actual = resultado.get(color);
                    resultado.put(color, actual + 1); // incrementamos
                }
            }
        }

        return resultado;
    }

}