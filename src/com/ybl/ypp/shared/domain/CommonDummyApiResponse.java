package com.ybl.ypp.shared.domain;

import com.ybl.ypp.shared.enumeration.ApiNameEnum;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * A CommonDummyApiResponse.
 */
@Entity
@Table(name = "dummy_api_response")

public class CommonDummyApiResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "lookup_key", nullable = false)
    private String key;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "api_name", nullable = false)
    private ApiNameEnum apiName;

    @Column(name = "value")
    private String value;

    @Lob
    @Column(name = "api_response")
    private String apiResponse;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    @Column(name = "editable")
    private Boolean editable = Boolean.TRUE;

    public Boolean getEditable() {
        return editable;
    }

    public void setEditable(Boolean editable) {
        this.editable = editable;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKey() {
        return key;
    }

    public CommonDummyApiResponse key(String key) {
        this.key = key;
        return this;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public ApiNameEnum getApiName() {
        return apiName;
    }

    public CommonDummyApiResponse apiName(ApiNameEnum apiName) {
        this.apiName = apiName;
        return this;
    }

    public void setApiName(ApiNameEnum apiName) {
        this.apiName = apiName;
    }

    public String getApiResponse() {
        return apiResponse;
    }

    public CommonDummyApiResponse apiResponse(String apiResponse) {
        this.apiResponse = apiResponse;
        return this;
    }

    public void setApiResponse(String apiResponse) {
        this.apiResponse = apiResponse;
    }

    public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonDummyApiResponse)) {
            return false;
        }
        return id != null && id.equals(((CommonDummyApiResponse) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CommonDummyApiResponse{" +
            "id=" + getId() +
            ", key='" + getKey() + "'" +
            ", apiName='" + getApiName() + "'" +
            ", apiResponse='" + getApiResponse() + "'" +
            ", editable='" + getEditable() + "'" +
            "}";
    }
}
