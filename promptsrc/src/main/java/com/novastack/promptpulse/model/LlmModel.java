package com.novastack.promptpulse.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="llm_models")
public class LlmModel {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(nullable=false)
	private String provider;
	@Column(name="model_name",nullable=false)
	private String modelName;
	@Column(nullable=false)
	private Boolean active;
	
	@OneToMany(mappedBy="model")
	private Set<UsageLog> usageLogs = new HashSet<>();
	
	@ManyToMany(mappedBy="models")
	private Set<Engineer> engineers = new HashSet<>();
	
	public LlmModel() {}
	
	public LlmModel(String provider,String modelName,Boolean active) {
		this.provider=provider;
		this.modelName=modelName;
		this.active=active;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProvider() {
		return provider;
	}

	public void setProvider(String provider) {
		this.provider = provider;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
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

	public Set<Engineer> getEngineers() {
		return engineers;
	}

	public void setEngineers(Set<Engineer> engineers) {
		this.engineers = engineers;
	}
	
	
}
