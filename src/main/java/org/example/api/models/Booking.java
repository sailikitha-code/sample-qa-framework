package org.example.api.models;

public class Booking {

    private String firstname;
    private String lastname;
    private Integer totalprice;
    private Boolean depositpaid;
    private org.example.api.models.BookingDates bookingdates;
    private String additionalneeds;

    public Booking() {
    }

    public Booking(String firstname,
                   String lastname,
                   Integer totalprice,
                   Boolean depositpaid,
                   org.example.api.models.BookingDates bookingdates,
                   String additionalneeds) {

        this.firstname = firstname;
        this.lastname = lastname;
        this.totalprice = totalprice;
        this.depositpaid = depositpaid;
        this.bookingdates = bookingdates;
        this.additionalneeds = additionalneeds;
    }

    public static Booking sample() {

        return new Booking(
                "John",
                "Doe",
                150,
                true,
                new org.example.api.models.BookingDates("2026-06-01", "2026-06-10"),
                "Breakfast"
        );
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public Integer getTotalprice() {
        return totalprice;
    }

    public void setTotalprice(Integer totalprice) {
        this.totalprice = totalprice;
    }

    public Boolean getDepositpaid() {
        return depositpaid;
    }

    public void setDepositpaid(Boolean depositpaid) {
        this.depositpaid = depositpaid;
    }

    public org.example.api.models.BookingDates getBookingdates() {
        return bookingdates;
    }

    public void setBookingdates(org.example.api.models.BookingDates bookingdates) {
        this.bookingdates = bookingdates;
    }

    public String getAdditionalneeds() {
        return additionalneeds;
    }

    public void setAdditionalneeds(String additionalneeds) {
        this.additionalneeds = additionalneeds;
    }
}