package lab5;

import java.io.PrintWriter;
import java.util.*;


public class VerticalGraph extends GraphWriter {

    public VerticalGraph(PrintWriter writer) {
        super(writer);
    }

    @Override
    public void writeResults(Map<Character, Integer> results) {
        if (results.isEmpty()) return;//проверка мапы

        writer.println("Вертикальный график:");

        int maxHeight = 20;
        int maxValue = Collections.max(results.values());//самое большое количество повторений символа
        double scale = maxValue > 0 ? (double) maxHeight / maxValue : 0;//scale - коэф масштабирования
        //готовим 2 списка
        List<Map.Entry<Character, Integer>> entries = new ArrayList<>(results.entrySet());//для подписей осей
        List<Integer> values = new ArrayList<>(); //для отрисовки столбцов
        for (Map.Entry<Character, Integer> entry : entries) {
            values.add(entry.getValue());
        }

        int maxDigits = String.valueOf(maxValue).length();//определяем сколько цифр чтобы выровнять Y

        for (int level = maxHeight; level > 0; level--) {//идем сверху вниз
            int currentValue = (int) Math.round((double) maxValue * level / maxHeight);
            writer.printf("%" + maxDigits + "d │ ", currentValue);
            for (int count : values) {//если scaled>=level то выводим - иначе пробел, так поулчаются стобики
                int scaled = (int) Math.ceil(count * scale);
                writer.print(scaled >= level ? "█ " : "  ");
            }
            writer.println();
        }
        //рисуем ось Х
        writer.print(String.format("%" + maxDigits + "s ─", ""));
        for (int i = 0; i < entries.size(); i++) {
            writer.print("──");
        }
        writer.println();
        //под каждой колонкой выводим соотвествующий символ
        writer.print(String.format("%" + maxDigits + "s   ", ""));
        for (Map.Entry<Character, Integer> entry : entries) {
            writer.print(entry.getKey() + " ");
        }
        writer.println();
    }

}

