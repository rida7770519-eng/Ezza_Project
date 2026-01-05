package com.example.myapplication;

    public class Note {
        int id;
        String title;
        String content;

        public Note(int id, String title, String content) {
            this.id = id;
            this.title = title;
            this.content = content;
        }

        public String getTitle() { return title; }
        public String getContent() { return content; }
    }


