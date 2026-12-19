package com.novastack.promptpulse.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="engineers")
public class Engineer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="full_name",nullable=false)
	private String fullName;
	
	@Column(nullable=false)
	private String team;
	
	@Column(name="monthly_token_limit",nullable=false)
	private Integer monthlyTokenLimit;
	
	@Column(nullable=false)
	private Boolean active=true;
	
	@OneToMany(mappedBy="engineer",cascade=CascadeType.ALL)
	private Set<UsageLog> usageLogs=new HashSet<>();
	
	@ManyToMany
	@JoinTable(
		name="engineer_models",
		joinColumns = @JoinColumn(name="engineer_id"),
		inverseJoinColumns = @JoinColumn(name="model_id")
	)
	private Set<LlmModel> models=new HashSet<>();
	
	public Engineer() {}
	
	public Engineer(String fullName,String team,Integer monthlyTokenLimit,Boolean active) {
		this.fullName=fullName;
		this.team=team;
		this.monthlyTokenLimit=monthlyTokenLimit;
		this.active=active;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public Integer getMonthlyTokenLimit() {
		return monthlyTokenLimit;
	}

	public void setMonthlyTokenLimit(Integer monthlyTokenLimit) {
		this.monthlyTokenLimit = monthlyTokenLimit;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Set<UsageLog> getUsageLogs() {
		return usageLogs;
	}

	public void setUsageLogs(Set<UsageLog> usageLogs) {
		this.usageLogs = usageLogs;
	}

	public Set<LlmModel> getModels() {
		return models;
	}

	public void setModels(Set<LlmModel> models) {
		this.models = models;
	}
	
}
