package org.gfg;

public class Client {
    public static void main(String[] args) {
        KeyAnalyzer keyAnalyzer = new MapKeyAnalyzerImpl();
        keyAnalyzer.storeKeyword("pen");
        keyAnalyzer.storeKeyword("pencil");
        keyAnalyzer.storeKeyword("pen");
        keyAnalyzer.storeKeyword("pencil");
        keyAnalyzer.storeKeyword("mobile");
        keyAnalyzer.storeKeyword("laptop");
        keyAnalyzer.storeKeyword("Hoodie");
        keyAnalyzer.storeKeyword("laptop");
        keyAnalyzer.storeKeyword("Table");
        System.out.println(keyAnalyzer.getTop5Records());
    }
}
