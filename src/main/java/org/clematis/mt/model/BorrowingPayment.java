package org.clematis.mt.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import lombok.Getter;
import lombok.Setter;

/**
 * For the table
 * <p>
 * {code}
 * create table BORROWINGPAYMENT
 * (
 * 	ID INTEGER not null
 * 		constraint INTEG_214
 * 			primary key,
 * 	ACCOUNT INTEGER
 * 		constraint INTEG_215
 * 			references ACCOUNT
 * 			on update cascade,
 * 	CALENDARLABEL INTEGER
 * 		constraint INTEG_216
 * 			references CALENDARLABEL
 * 			on update cascade,
 * 	CREDIT INTEGER not null
 * 		constraint INTEG_218
 * 			references BORROWING
 * 			on delete cascade on update cascade,
 * 	GENERATED INTEGER not null,
 * 	HIDDENINCALENDAR INTEGER not null,
 * 	INDX INTEGER not null,
 * 	INTEREST DOUBLE PRECISION,
 * 	INTERESTCOMM INTEGER
 * 		constraint INTEG_223
 * 			references COMMODITY
 * 			on update cascade,
 * 	PAYMENTDATE DATE not null,
 * 	PRINCIPAL DOUBLE PRECISION,
 * 	PRINCIPALCOMM INTEGER
 * 		constraint INTEG_226
 * 			references COMMODITY
 * 			on update cascade,
 * 	REMARKS VARCHAR(512),
 * 	STATUS INTEGER not null,
 * 	TOTALPAID DOUBLE PRECISION,
 * 	USERMT INTEGER
 * 		constraint INTEG_228
 * 			references USERMT
 * 			on update cascade,
 * 	PAYMENTTYPE INTEGER not null,
 * 	INCREASE DOUBLE PRECISION,
 * 	INCREASECOMM INTEGER
 * 		constraint INTEG_269
 * 			references COMMODITY
 * 			on update cascade
 * );
 * {code}
 *
 */
@Entity
@Getter
@Setter
@Table(name = "BORROWINGPAYMENT")
@SuppressFBWarnings
public class BorrowingPayment extends IdAware {

    @ManyToOne
    @JoinColumn(name = "ACCOUNT")
    private Account account;

    @Column(name = "CALENDARLABEL")
    private Integer calendarlabel;

    @ManyToOne
    @JoinColumn(name = "CREDIT")
    private Borrowing credit;

    @Column(name = "GENERATED")
    private Integer generated;

    @Column(name = "HIDDENINCALENDAR")
    private Integer hiddenincalendar;

    private Integer indx;

    private Double interest;

    @ManyToOne
    @JoinColumn(name = "INTERESTCOMM")
    private Commodity interestcomm;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Column(name = "PAYMENTDATE")
    private Date paymentdate;

    private Double principal;

    @ManyToOne
    @JoinColumn(name = "PRINCIPALCOMM")
    private Commodity principalcomm;

    private String remarks;

    private Integer status;

    @Column(name = "TOTALPAID")
    private Double totalpaid;

    @ManyToOne
    @JoinColumn(name = "USERMT")
    private User userMt;

    @Column(name = "PAYMENTTYPE")
    private Integer paymenttype;

    private Double increase;

    @ManyToOne
    @JoinColumn(name = "INCREASECOMM")
    private Commodity increasecomm;

    public Date getPaymentdate() {
        return paymentdate != null ? (Date) paymentdate.clone() : null;
    }

    public void setPaymentdate(Date date) {
        this.paymentdate = date != null ? (Date) date.clone() : null;
    }
}
