public class Artist {
    private String name;
    private int numFans;

    public Artist(){
        this.name = "Mitski";
        this.numFans = 21000000;
    }

    public Artist(String name, int numFans){
        setInfo(name, numFans);
    }

    public Artist(Artist anotherArtist){
        this.name = anotherArtist.name;
        this.numFans = anotherArtist.numFans;
    }

    public void setInfo(String name, int numFans){
        this.name = name;
        this.numFans = numFans;
    }
}
