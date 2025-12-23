package lab5;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;



public abstract class GraphWriter {
    protected PrintWriter writer;//доступно во всех наследниках

    public GraphWriter(PrintWriter writer) {
        this.writer = writer;
    }

    public abstract void writeResults(Map<Character, Integer> results) throws IOException;//каждый подкласс обязан реализовать этот метод
}

