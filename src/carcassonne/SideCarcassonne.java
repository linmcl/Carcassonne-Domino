package carcassonne;
import model.Side;

public class SideCarcassonne extends Side{
    protected Type [] element;

    @Override
    public String toString() {
        String r="";
        for(int i =0;i<element.length;i++){
            r+=element[i].toString();
        }
        return r;
    }

    public SideCarcassonne(){
        this.element = null;
    }

    public Type[] getElement() {
        return element;
    }

    public SideCarcassonne(Type[] e){
        this.element = e;
    }

    public Type get0(){
        return this.element[0];
    }

    public Type get1(){
        return this.element[1];
    }

    public Type get2(){
        return this.element[2];
    }

    @Override
    public void affichageTerminal() {}

    @Override
    public boolean isEquals(Side s) {
        if(s==null){return false;}
        
        if(s instanceof SideCarcassonne){
            SideCarcassonne tmp = (SideCarcassonne) s;
            for (int i = 0; i < 3; i++) {
                if (!tmp.element[i].isEquals(element[i])) {
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public Side clone() {
        // TODO Auto-generated method stub
        return null;
    }

}
