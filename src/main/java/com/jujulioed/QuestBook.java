package com.jujulioed;

import java.util.ArrayList;
import java.util.Arrays;

public class QuestBook {
    private String BEGIN_PATTERN = ":";

    public static ArrayList<String> allTheQuests;

    public ArrayList<String> started;
    public ArrayList<String> finished;
    private String progress;
    private float progressPercentage;

    public QuestBook(String allQuestsPath) {
        if (allTheQuests == null) {
            String data = Utils.getFileData(allQuestsPath);
            allTheQuests = getQuestIds(data);
        }
    }

    private ArrayList<String> getQuestIds(String data) {
        String[] allData = data.split("\\s+");
        ArrayList<String> allQuests = new ArrayList<>();

        for(String i : allData) {
            if(i.contains("quest.") && i.contains(".title")) {
                allQuests.add(i.replace("quest.", "").replace(".title:", ""));
            }
        }
        return allQuests;
    }

    public void updateFinishedQuests(String playerDataPath) {
        String data = Utils.getFileData(playerDataPath);
        this.finished = extractData("completed", data);
        this.progress = this.finished.size() + "/" + allTheQuests.size() ;
        this.progressPercentage = ((float) this.finished.size() /allTheQuests.size()) * 100;
    }

    private ArrayList<String> extractData(String element, String data) {
        ArrayList<String> quests = new ArrayList<>();
        element = element + BEGIN_PATTERN;

        // Separa a string pelos espaços em branco
        String[] elements = data.split("\\s+");

        boolean take = false;
        for (String i : elements) {
            if(i.equals("}")) {
                take = false;
            }

            if(take && !i.contains("{") && !i.contains("L") ) {
                // Usando replace para remover o ":" do fim da string
                quests.add(i.replace(":", ""));
            }

            if(i.equals(element)) {
                take = true;
            }
        }

        return quests;
    }

    public String getProgressPercentage() {
        return this.progressPercentage + "%";
    }

    public String getProgress() {
        return this.progress;
    }
}
