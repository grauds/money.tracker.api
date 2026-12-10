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
 * create table BORROWING
 * (
 * 	ID INTEGER not null
 * 		constraint INTEG_151
 * 			primary key,
 * 	ACCOUNT INTEGER not null
 * 		constraint INTEG_169
 * 			references ACCOUNT
 * 			on update cascade,
 * 	AUTOBUILDPAYMENTS INTEGER not null,
 * 	BALANCE DOUBLE PRECISION not null,
 * 	CLOSEDATE DATE,
 * 	COMM INTEGER not null
 * 		constraint INTEG_184
 * 			references COMMODITY
 * 			on update cascade,
 * 	CREDITDATE DATE not null,
 * 	CREDITSUM DOUBLE PRECISION not null,
 * 	INTERESTRATE DOUBLE PRECISION,
 * 	INTERESTTYPE INTEGER,
 * 	MONEYTYPE INTEGER not null
 * 		constraint INTEG_205
 * 			references MONEYTYPE
 * 			on update cascade,
 * 	NAME VARCHAR(128) not null,
 * 	NAME_MIR VARCHAR(128),
 * 	ORGANIZATION INTEGER not null
 * 		constraint INTEG_208
 * 			references ORGANIZATION
 * 			on update cascade,
 * 	PAYMENTBASESUM DOUBLE PRECISION,
 * 	PAYMENTCOUNT INTEGER,
 * 	PAYMENTSSTATE INTEGER not null,
 * 	PERIODICITY INTEGER not null,
 * 	PERIODICITYDAYS INTEGER,
 * 	REMARKS VARCHAR(512),
 * 	USERMT INTEGER not null
 * 		constraint INTEG_212
 * 			references USERMT
 * 			on update cascade,
 * 	OBJVERSION INTEGER,
 * 	ISCLOSED INTEGER not null,
 * 	INTERESTBASE INTEGER not null,
 * 	LOCKAUTOCALCPAYMENT INTEGER not null
 * );
 * {code}
 *
 */
@Entity
@Getter
@Setter
@Table(name = "BORROWING")
@SuppressFBWarnings
public class Borrowing extends VersionedEntity {

    @ManyToOne
    @JoinColumn(name = "ACCOUNT")
    private Account account;

    @Column(name = "AUTOBUILDPAYMENTS")
    private Integer autobuildpayments;

    private Double balance;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Column(name = "CLOSEDATE")
    private Date closedate;

    @ManyToOne
    @JoinColumn(name = "COMM")
    private Commodity commodity;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Column(name = "CREDITDATE")
    private Date creditdate;

    @Column(name = "CREDITSUM")
    private Double creditsum;

    @Column(name = "INTERESTRATE")
    private Double interestrate;

    @Column(name = "INTERESTTYPE")
    private Integer interesttype;

    @ManyToOne
    @JoinColumn(name = "MONEYTYPE")
    private MoneyType moneyType;

    @Column(name = "NAME_MIR")
    private String nameMir;

    @ManyToOne
    @JoinColumn(name = "ORGANIZATION")
    private Organization organization;

    @Column(name = "PAYMENTBASESUM")
    private Double paymentbasesum;

    @Column(name = "PAYMENTCOUNT")
    private Integer paymentcount;

    @Column(name = "PAYMENTSSTATE")
    private Integer paymentsstate;

    @Column(name = "PERIODICITY")
    private Integer periodicity;

    @Column(name = "PERIODICITYDAYS")
    private Integer periodicitydays;

    private String remarks;

    @ManyToOne
    @JoinColumn(name = "USERMT")
    private User userMt;

    @Column(name = "ISCLOSED")
    private Integer isclosed;

    @Column(name = "INTERESTBASE")
    private Integer interestbase;

    @Column(name = "LOCKAUTOCALCPAYMENT")
    private Integer lockautocalcpayment;

    public Date getClosedate() {
        return closedate != null ? (Date) closedate.clone() : null;
    }

    public void setClosedate(Date date) {
        this.closedate = date != null ? (Date) date.clone() : null;
    }

    public Date getCreditdate() {
        return creditdate != null ? (Date) creditdate.clone() : null;
    }

    public void setCreditdate(Date date) {
        this.creditdate = date != null ? (Date) date.clone() : null;
    }
}
