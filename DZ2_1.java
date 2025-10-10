public class Main {
  public static void main(String[] args){
    int vanyaMax;
    int andreyMax;
    int katyaMin;
    vanyaMax = 500;
    andreyMax = 400;
    katyaMin = 300;
    boolean vanyaCanGo3D = true;
    boolean andreyCanGo3D = true;
    boolean katyaCanGo3D = true;
    boolean vikaCanGo3D = true;
    boolean vanyaCanGo2D = false;
    boolean andreyCanGo2D = true;
    boolean katyaCanGo2D = true;
    boolean vikaCanGo2D = true;

    boolean canGo2D = vanyaCanGo2D && andreyCanGo2D && katyaCanGo2D && vikaCanGo2D;
    boolean canGo3D = vanyaCanGo3D && andreyCanGo3D && katyaCanGo3D && vikaCanGo3D;

    if (canGo2D == true){
      System.out.println("Они пойдут на 2D");
    }
    if (canGo3D == true){
      System.out.println("Они пойдут на 3D");
    }

    System.out.println("Подходят следующие фильмы:");
    for (int i = 0; i< 1000; i = i + 27){
      if (i < vanyaMax && i < andreyMax && i > katyaMin && canGo2D){
        System.out.println("2D - " + "цена без скидки: " + i + " | цена со скидкой: " + i*0.85);
      }
    }
    for (int i = 0; i< 1000; i = i + 35){
      if (i < vanyaMax && i < andreyMax && i > katyaMin && canGo3D){
        System.out.println("3D - " + "цена без скидки: " + i + " | цена со скидкой: " + i*0.85);
      }
    }
  }
}