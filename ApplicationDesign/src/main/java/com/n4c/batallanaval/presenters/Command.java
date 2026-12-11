package com.n4c.batallanaval.presenters;




    public class Command {
        private String id;
        private Object parametro;

        public Command(String unId, Object unParametro) {
            this.id = unId;
            this.parametro = unParametro;
        }

        public Command() {
        }

        public String getId() {
            return id;
        }

        public void setId(String unId) {
            this.id = unId;
        }

        public Object getParametro() {
            return parametro;
        }

        public void setParametro(Object unParametro) {
            this.parametro = unParametro;
        }
    }


