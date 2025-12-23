package lab5;

import java.io.IOException;
import java.io.Reader;
import java.util.List;


public class MultiReader extends Reader {//расширяет ридер
    private final List<Reader> readers;//список ридеров
    private int currentReader = 0;//индекс текущего активного ридера
    //конструктор принимает ридеры, которые будут читаться последовательно
    public MultiReader(List<Reader> readers) {
        this.readers = readers;
    }//сохраняем их в поле

    @Override//переопределяем стандартрый ридер. Читаем символы в массив buffer,начиня с offset длиной Length
    public int read(char[] buffer, int offset, int length) throws IOException {
        while (currentReader < readers.size()) {//пока все ридеры не закончились
            int read = readers.get(currentReader).read(buffer, offset, length);//читаем из текущего ридера
            if (read != -1) {//если ридер еще не закончился возвращаем сколько прочли
                return read;
            }
            currentReader++;//переходим к следующему если текущий кончился
        }
        return -1;//если все кончились возвращем -1 чтобы TextAnalyzer понял что конец поток
    }

    @Override
    public void close() throws IOException {//вызывается когда мультиридер не нужен
        for (Reader r : readers) {//по очереди закрывает все ридеры
            r.close();
        }
    }
}


