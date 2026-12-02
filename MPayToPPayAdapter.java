public class MPayToPPayAdapter implements PPay {

    private String custCardNo;
    private String cardOwnerName;
    private String cardExpMonthDate;
    private Integer cVVNo;
    private Double totalAmount;

    private final MPay mpay;

    public MPayToPPayAdapter(MPay mpay) {
        this.mpay = mpay;
        setProp();
    }

    private void setProp() {
        setCardOwnerName(this.mpay.getCustomerName());
        setCustCardNo(this.mpay.getCreditCardNo());
        setCardExpMonthDate(this.mpay.getCardExpMonth() + "/" + this.mpay.getCardExpYear());
        setCVVNo(this.mpay.getCardCVVNo().intValue());
        setTotalAmount(this.mpay.getAmount());
    }

    @Override
    public String getCustCardNo() {
        return custCardNo;
    }

    @Override
    public String getCardOwnerName() {
        return cardOwnerName;
    }

    @Override
    public String getCardExpMonthDate() {
        return cardExpMonthDate;
    }

    @Override
    public Integer getCVVNo() {
        return cVVNo;
    }

    @Override
    public Double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public void setCustCardNo(String custCardNo) {
        this.custCardNo = custCardNo;
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        this.cardOwnerName = cardOwnerName;
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        this.cardExpMonthDate = cardExpMonthDate;
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        this.cVVNo = cVVNo;
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}