class SevenWonders {
    void details() {
        System.out.println("Displaying information about the Seven Wonders of the World.");
    }
}

class GreatWallOfChina extends SevenWonders {
    @Override
    void details() {
        System.out.println("Great Wall of China - Located in China.");
    }
}

class Petra extends SevenWonders {
    @Override
    void details() {
        System.out.println("Petra - Located in Jordan.");
    }
}

class ChristTheRedeemer extends SevenWonders {
    @Override
    void details() {
        System.out.println("Christ the Redeemer - Located in Brazil.");
    }
}

class MachuPicchu extends SevenWonders {
    @Override
    void details() {
        System.out.println("Machu Picchu - Located in Peru.");
    }
}

class ChichenItza extends SevenWonders {
    @Override
    void details() {
        System.out.println("Chichen Itza - Located in Mexico.");
    }
}

class Colosseum extends SevenWonders {
    @Override
    void details() {
        System.out.println("Colosseum - Located in Italy.");
    }
}

class TajMahal extends SevenWonders {
    @Override
    void details() {
        System.out.println("Taj Mahal - Located in India.");
    }
}

public class Wonders {
    public static void main(String[] args) {
        SevenWonders wonder;

        wonder = new GreatWallOfChina();
        wonder.details();

        wonder = new Petra();
        wonder.details();

        wonder = new ChristTheRedeemer();
        wonder.details();

        wonder = new MachuPicchu();
        wonder.details();

        wonder = new ChichenItza();
        wonder.details();

        wonder = new Colosseum();
        wonder.details();

        wonder = new TajMahal();
        wonder.details();
    }
}