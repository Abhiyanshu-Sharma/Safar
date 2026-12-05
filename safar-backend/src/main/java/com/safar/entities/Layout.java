package com.safar.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "layouts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Layout {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "layout_id")
    private Integer layoutId;

    @Column(name = "layout_name", length = 100, nullable = false)
    private String layoutName;

    @Column(name = "total_seats", nullable = false)
    private Integer totalSeats;

    @Column(name = "total_columns", nullable = false)
    private Integer totalColumns;

    @Column(name = "left_rows", nullable = false)
    private Integer leftRows;

    @Column(name = "right_rows", nullable = false)
    private Integer rightRows;

    @Column(name = "deck", length = 10, nullable = false)
    private String deck;

    @Column(name = "is_sleeper", nullable = false)
    private Boolean isSleeper = false;

    @Column(name = "last_extra_seat", nullable = false)
    private Boolean lastExtraSeat = true;
}
