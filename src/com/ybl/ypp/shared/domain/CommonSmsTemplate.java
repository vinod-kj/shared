package com.ybl.ypp.shared.domain;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import javax.persistence.*;

import java.io.Serializable;

import com.ybl.ypp.shared.enumeration.ProgramNameEnum;
import com.ybl.ypp.shared.enumeration.PurposeEnum;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * A SmsTemplate.
 */
@Entity
@Table(name = "sms_template")
@Setter @Getter @ToString
public class CommonSmsTemplate extends AbstractAuditTime implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "program_name")
    private ProgramNameEnum programName;

    @Enumerated(EnumType.STRING)
    @Column(name = "purpose")
    private PurposeEnum purpose;

    @Column(name = "dlt_template_id")
    private String dltTemplateId;

    @Column(name = "dlt_template_name")
    private String dltTemplateName;

    @Column(name = "sms_template")
    private String smsTemplate;

    @Column(name = "sms_variables")
    private String smsVariables;

    @Column(name = "details")
    private String details;

    

    public CommonSmsTemplate programName(ProgramNameEnum programName) {
        this.programName = programName;
        return this;
    }

    public CommonSmsTemplate purpose(PurposeEnum purpose) {
        this.purpose = purpose;
        return this;
    }

    public CommonSmsTemplate dltTemplateId(String dltTemplateId) {
        this.dltTemplateId = dltTemplateId;
        return this;
    }

    public CommonSmsTemplate dltTemplateName(String dltTemplateName) {
        this.dltTemplateName = dltTemplateName;
        return this;
    }

    public CommonSmsTemplate smsTemplate(String smsTemplate) {
        this.smsTemplate = smsTemplate;
        return this;
    }

    public CommonSmsTemplate smsVariables(String smsVariables) {
        this.smsVariables = smsVariables;
        return this;
    }

    public CommonSmsTemplate details(String details) {
        this.details = details;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonSmsTemplate)) {
            return false;
        }
        return id != null && id.equals(((CommonSmsTemplate) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

}
