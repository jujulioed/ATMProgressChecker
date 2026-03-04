package com.jujulioed;

public class Main {
    public static void main(String[] args) {
        String PLAYER_QUEST_PATH = "C:\\Users\\julio\\curseforge\\minecraft\\Instances\\All the Mods 10 - ATM10\\saves\\Test\\ftbquests\\79948541-84ae-45a0-b2a2-0b8352c3d2bb.snbt";
        String ALL_QUESTS_PATH = "C:\\Users\\julio\\curseforge\\minecraft\\Instances\\All the Mods 10 - ATM10\\config\\ftbquests\\quests\\lang\\pt_br.snbt";

        QuestBook qb = new QuestBook(ALL_QUESTS_PATH);
        qb.updateFinishedQuests(PLAYER_QUEST_PATH);

        System.out.println(qb.getProgress());
        System.out.println(qb.getProgressPercentage());

    }
}