package lab5;

import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;


public class TextAnalyzer {

    public Map<Character, Integer> analyze(Reader reader, AppConfig config) throws IOException {
        Map<Character, Integer> counts = new HashMap<>();
        //цикл читает по одному символу из потока
        int ch;
        while ((ch = reader.read()) != -1) {// пока не достигнем конца файла
            char c = (char) ch;//преобразуем int в char тк рид возвращает инт, а нам нужны символы
            //условие для all
            if (!config.isAllChars() && (Character.isWhitespace(c) || !Character.isDefined(c))) {
                continue;//пропускаем текущий символ
            }

            if (config.isIgnoreCase()) {
                c = Character.toLowerCase(c);
            }

            counts.put(c, counts.getOrDefault(c, 0) + 1);//увеличиваем  счетчик
        }
        return counts;//возвращаем готовую мапу
    }
}


