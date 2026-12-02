public class MPayToPPayAdapter implements PPay {

    private final MPay mpay;

    public MPayToPPayAdapter(MPay mpay) {
        if (mpay == null) {
            throw new IllegalArgumentException("O objeto MPay nao pode ser nulo.");
        }
        this.mpay = mpay;
    }

    @Override
    public String getCustCardNo() {
        return mpay.getCreditCardNo();
    }

    @Override
    public String getCardOwnerName() {
        return mpay.getCustomerName();
    }

    @Override
    public String getCardExpMonthDate() {
        String mes = mpay.getCardExpMonth();
        String ano = mpay.getCardExpYear();
        if (mes == null && ano == null) {
            return null;
        }
        return (mes != null ? mes : "") + "/" + (ano != null ? ano : "");
    }

    @Override
    public Integer getCVVNo() {
        Short cvv = mpay.getCardCVVNo();
        return (cvv != null) ? cvv.intValue() : null;
    }

    @Override
    public Double getTotalAmount() {
        return mpay.getAmount();
    }

    @Override
    public void setCustCardNo(String custCardNo) {
        mpay.setCreditCardNo(custCardNo);
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        mpay.setCustomerName(cardOwnerName);
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        if (cardExpMonthDate == null) {
            mpay.setCardExpMonth(null);
            mpay.setCardExpYear(null);
            return;
        }
        String[] partes = cardExpMonthDate.split("/", -1);
        if (partes.length != 2 || partes[0].trim().isEmpty() || partes[1].trim().isEmpty()) {
            throw new IllegalArgumentException("Data de validade invalida. Use o formato MM/AA ou MM/AAAA.");
        }
        mpay.setCardExpMonth(partes[0].trim());
        mpay.setCardExpYear(partes[1].trim());
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        if (cVVNo == null) {
            mpay.setCardCVVNo(null);
            return;
        }
        if (cVVNo < 0 || cVVNo > Short.MAX_VALUE) {
            throw new IllegalArgumentException("CVV fora do intervalo valido para Short: " + cVVNo);
        }
        mpay.setCardCVVNo(cVVNo.shortValue());
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        mpay.setAmount(totalAmount);
    }
}