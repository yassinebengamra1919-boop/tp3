package com.novastack.promptpulse.mcpserver.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "engineers")
public class Engineer {

    @Id
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "monthly_token_limit")
    private Integer monthlyTokenLimit;

    @Column
    private Boolean active;

    @OneToMany(mappedBy = "engineer")
    private List<UsageLog> usageLogs;

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public Integer getMonthlyTokenLimit() { return monthlyTokenLimit; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}