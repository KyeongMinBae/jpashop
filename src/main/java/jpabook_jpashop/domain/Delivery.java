package jpabook_jpashop.domain;

import jakarta.persistence.*;

import static jakarta.persistence.FetchType.LAZY;

@Entity
public class Delivery extends BaseEntity{

    @Id @GeneratedValue
    private Long id;

    @Embedded
    private Address address;

    private DelivertyStatus status;

    @OneToOne(mappedBy = "delivery", fetch = LAZY)
    private Order order;
}
