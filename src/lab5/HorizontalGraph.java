package lab5;

import java.io.PrintWriter;
import java.util.Collections;
import java.util.Map;


public class HorizontalGraph extends GraphWriter {

    public HorizontalGraph(PrintWriter writer) {
        super(writer);
    }//получает printwriter и передает его родителю где он сохраняется в protected writer

    @Override
    public void writeResults(Map<Character, Integer> results) {
        if (results.isEmpty()) return;//если мапа пустая ничего не печатаем

        writer.println("Горизонтальный график:");

        int maxWidth = 80;
        int maxValue = Collections.max(results.values());//максимальное значение в словаре для масштаба

        for (Map.Entry<Character, Integer> entry : results.entrySet()) {//перебираем все пары
            int scaledValue = maxValue == 0 ? 0 ://масштабируем длину полоски
                    (int) Math.ceil((double) entry.getValue() / maxValue * maxWidth);

            String bar = "■".repeat(Math.min(scaledValue, maxWidth));//рисуем

            writer.printf("%c │ %s (%d)%n", entry.getKey(), bar, entry.getValue());//форматированый вывод наш
        }
    }
}

