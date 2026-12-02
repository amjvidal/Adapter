public class Main {

    public static void main(String[] args) {
        MPay mpay = new MpayImpl();
        mpay.setCreditCardNo("4789565874102365");
        mpay.setCustomerName("Mario Vidal");
        mpay.setCardExpMonth("09");
        mpay.setCardExpYear("2028");
        mpay.setCardCVVNo((short) 235);
        mpay.setAmount(2565.23);

        PPay ppay = new MPayToPPayAdapter(mpay);

        System.out.println("=== Teste de compatibilidade com PPay (PayPal) ===");
        testPPay(ppay);

        System.out.println("\n=== Validando sincronizacao apos atualizacao via PPay ===");
        ppay.setCardExpMonthDate("12/2030");
        ppay.setCVVNo(987);
        ppay.setTotalAmount(3100.50);

        testPPay(ppay);
        System.out.println("Conferencia no objeto legado MPay -> Mes: " + mpay.getCardExpMonth()
                + ", Ano: " + mpay.getCardExpYear()
                + ", CVV: " + mpay.getCardCVVNo()
                + ", Valor: " + mpay.getAmount());
    }

    public static void testPPay(PPay pp) {
        System.out.println(pp.getCardOwnerName());
        System.out.println(pp.getCustCardNo());
        System.out.println(pp.getCardExpMonthDate());
        System.out.println(pp.getCVVNo());
        System.out.println(pp.getTotalAmount());
    }
}