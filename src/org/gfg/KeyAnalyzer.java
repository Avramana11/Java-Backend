package org.gfg;
import java.util.*;

public interface KeyAnalyzer {

     void storeKeyword(String keyword);

     List<String> getAllKeywords();

     default Map<String,Keyword> getKeysFrequencies(){
         return null;
     }

     default Map<String, Integer> getTop5Records(){
         return null;
     }
}
