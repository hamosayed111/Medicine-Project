
package com.university.medicine.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "customer_phone",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "customer_phone_phone_key",
            columnNames = {"phone"}
        )
    }
)
public class CustomerPhone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_phone_id")
    private Long customerPhoneId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "phone", nullable = false, unique = true, length = 20)
    private String phone;

    public CustomerPhone() {
    }

    public Long getCustomerPhoneId() {
        return customerPhoneId;
    }

    public void setCustomerPhoneId(Long customerPhoneId) {
        this.customerPhoneId = customerPhoneId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
