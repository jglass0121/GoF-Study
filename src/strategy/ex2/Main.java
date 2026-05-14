package strategy.ex2;

public class Main {
    public static void main(String[] args) {
        Compressor compressor = new Compressor();
        String data = "abddfd";
        compressor.setStrategy(
                new RunLengthEncoding()
        );
        System.out.println("RLE Compression : " + compressor.compress(data));

        compressor.setStrategy(
                new SimpleReplacementCompression()
        );

        System.out.println("Simple Replacement : "+compressor.compress(datas));
    }
}
