package lab5;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AppConfig {

    private final List<File> inputFiles;
    private final boolean sortByCount;
    private final boolean descending;
    private final File outputFile;
    private final boolean horizontal;
    private final boolean allChars;
    private final boolean ignoreCase;

    private AppConfig(Builder builder) {//конструктор вызываемый только из builder(копирует значения из builder в AppConfig)
        this.inputFiles = Collections.unmodifiableList(builder.inputFiles);
        this.sortByCount = builder.sortByCount;
        this.descending = builder.descending;
        this.outputFile = builder.outputFile;
        this.horizontal = builder.horizontal;
        this.allChars = builder.allChars;
        this.ignoreCase = builder.ignoreCase;


    }
    //геттеры-даем доступ к полям, но не позволяем их менять
    public List<File> getInputFiles() { return inputFiles; }
    public boolean isSortByCount() { return sortByCount; }
    public boolean isDescending() { return descending; }
    public File getOutputFile() { return outputFile; }
    public boolean isHorizontal() { return horizontal; }
    public boolean isAllChars() { return allChars; }
    public boolean isIgnoreCase() { return ignoreCase; }

    public static class Builder {
        private final List<File> inputFiles = new ArrayList<>();
        private boolean sortByCount, descending, horizontal, allChars, ignoreCase;
        private File outputFile;

        public Builder addInputFile(File file) {
            inputFiles.add(file);
            return this;
        }

        public Builder setSortByCount(boolean value) {
            sortByCount = value;
            return this;
        }

        public Builder setDescending(boolean value) {
            descending = value;
            return this;
        }

        public Builder setOutputFile(File file) {
            outputFile = file;
            return this;
        }

        public Builder setHorizontal(boolean value) {
            horizontal = value;
            return this;
        }

        public Builder setAllChars(boolean value) {
            allChars = value;
            return this;
        }

        public Builder setIgnoreCase(boolean value) {
            ignoreCase = value;
            return this;
        }
        //передаем текущий builder в appconfig
        public AppConfig build() {
            return new AppConfig(this);
        }
    }
}

