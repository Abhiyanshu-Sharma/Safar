package com.safar.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "operator_route_stops",
    uniqueConstraints = @UniqueConstraint(columnNames = {"operator_route_id", "route_stop_id"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OperatorRouteStop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "operator_route_stop_id")
    private Integer operatorRouteStopId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operator_route_id", nullable = false)
    private OperatorRoute operatorRoute;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_stop_id", nullable = false)
    private RouteStop routeStop;

    @Column(name = "stop_order", nullable = false)
    private Integer stopOrder;
}