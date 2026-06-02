class InterfaceImp{
    interface PLayable{
        void play();
    }
    static class Guitar implements PLayable{
        public void play(){
            System.out.println("Playing guitar");
        }
    }
    static class Piano implements PLayable{
        public void play(){
            System.out.println("Playing piano");
        }
    }
    public static void main(String[] args){
        Guitar g=new Guitar();
        Piano p=new Piano();
        g.play();
        p.play();
    }
}