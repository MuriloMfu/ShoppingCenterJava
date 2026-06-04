public class Data {

    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {

        if (dataValida(dia, mes, ano)) {

            this.dia = dia;
            this.mes = mes;
            this.ano = ano;

        } else {

            System.out.println("Data invalida!");

            this.dia = 1;
            this.mes = 1;
            this.ano = 2000;
        }
    }

    private boolean dataValida(int dia, int mes, int ano) {

        if (mes < 1 || mes > 12) {
            return false;
        }

        int[] diasMes = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if ((ano % 4 == 0 && ano % 100 != 0)
                || (ano % 400 == 0)) {

            diasMes[1] = 29;
        }

        return dia >= 1 &&
               dia <= diasMes[mes - 1];
    }

    public boolean verificaAnoBissexto() {

        return (ano % 4 == 0 && ano % 100 != 0)
                || (ano % 400 == 0);
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    @Override
    public String toString() {

        return dia + "/" + mes + "/" + ano;
    }
}