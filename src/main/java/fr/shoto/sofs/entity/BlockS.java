package fr.shoto.sofs.entity;

import java.util.Objects;

public class BlockS {
    private int x;
    private int y;
    private int z;
    private int txu;
    private  String data;

    /**
     * C'est la classe qui est l'équivalent d'un block dans une Structuration
     * @param x Position X
     * @param y Position Y
     * @param z Position Z
     * @param txu texture sous forme de Int
     */
    public BlockS(int x, int y, int z, int txu) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.txu = txu;
        this.data="";

    }

    public int getTxu() {
        return txu;
    }

    public String getData() {
        return data;
    }


    public void changeData(String data){
        this.data=data;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BlockS)) return false;
        BlockS blockS = (BlockS) o;
        return x == blockS.x && y == blockS.y && z == blockS.z && txu == blockS.txu;
    }


    @Override
    public String toString() {
        return "BlockS{" +
                "x=" + x +
                ", y=" + y +
                ", z=" + z +
                ", txu=" + txu +
                ", data=" + data.toString() +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, z, txu);
    }

    public int getX() {
        return x;
    }



    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }
}
