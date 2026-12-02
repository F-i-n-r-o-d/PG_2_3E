package duska.zoo;

public class Zvire {
    
    private String jmeno;
        protected int vek;
        protected int hmotnost;
        
        public Zvire(String Jmeno, int Vek){

            this.jmeno = Jmeno;
            this.vek = Vek;
        }



        public void spi() {
            IO.println("Chrrrr");
        

    }

    @Override 
    public String toString(){
        return this.jmeno;
    }
}
