package com.ybl.ypp.shared.domain;

import com.ybl.ypp.shared.enumeration.DataTypeEnum;
import src.com.ybl.ypp.shared.enumeration.AccessTypeEnum;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.io.Serializable;

/**
 * A AppSetting.
 */
@Entity
@Table(name = "parameter_management")
public class CommonParameterManagement implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Please enter Name.")
    @Pattern(regexp = "^[a-zA-Z0-9 ,_\\-]{3,100}$", message = "Please enter Name")
    @Size(min = 3, max = 100)
    @Column(name = "name", length = 100, nullable = false, unique = true)
    private String name;

    @NotNull
    @Size(min = 1, max = 1000)
    @Column(name = "value", length = 1000, nullable = false)
    private String value;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "data_type", length = 100, nullable = false)
    private DataTypeEnum dataType;

    @Column(name = "comments")
    private String comments;

    @Column(name = "unit")
    private String unit;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "access_type", length = 100, nullable = false)
    private AccessTypeEnum accessType;

    @Column(name = "created_by", nullable = false, length = 50, updatable = false)
    private String createdBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public CommonParameterManagement name(String name) {
        this.name = name;
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public CommonParameterManagement value(String value) {
        this.value = value;
        return this;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public DataTypeEnum getDataType() {
        return dataType;
    }

    public CommonParameterManagement dataType(DataTypeEnum dataType) {
        this.dataType = dataType;
        return this;
    }

    public void setDataType(DataTypeEnum dataType) {
        this.dataType = dataType;
    }

    public String getComments() {
        return comments;
    }

    public CommonParameterManagement comments(String comments) {
        this.comments = comments;
        return this;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getUnit() {
        return unit;
    }

    public CommonParameterManagement unit(String unit) {
        this.unit = unit;
        return this;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public AccessTypeEnum getAccessType() {
		return accessType;
	}
    
    public CommonParameterManagement accessType(AccessTypeEnum accessType) {
        this.accessType = accessType;
        return this;
    }
    
	public void setAccessType(AccessTypeEnum accessType) {
		this.accessType = accessType;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonParameterManagement)) {
            return false;
        }
        return id != null && id.equals(((CommonParameterManagement) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
	public String toString() {
		return "CommonParameterManagement [id=" + id + ", name=" + name + ", value=" + value + ", comments=" + comments
				+ ", unit=" + unit +  ", accessType=" + accessType  + ", createdBy=" + createdBy + "]";
	}
}
