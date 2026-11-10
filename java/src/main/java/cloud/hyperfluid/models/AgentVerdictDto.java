// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A data-access verdict on an AI agent's service account. While <code>active</code>, the account
 * reads nothing on any data dock.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AgentVerdictDto {
    @JsonProperty("active")
    private Boolean active;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("evidence")
    private VerdictEvidence evidence;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("lift_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> liftReason = JsonField.missing();

    @JsonProperty("lifted_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> liftedAt = JsonField.missing();

    @JsonProperty("lifted_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> liftedBy = JsonField.missing();

    @JsonProperty("lifted_by_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> liftedByName = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("rule")
    private VerdictRule rule;

    @JsonProperty("service_account_id")
    private UUID serviceAccountId;

    @JsonProperty("service_account_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> serviceAccountName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AgentVerdictDto() {}

    private AgentVerdictDto(Builder builder) {
        this.active = builder.active;
        this.createdAt = builder.createdAt;
        this.evidence = builder.evidence;
        this.id = builder.id;
        this.liftReason = builder.liftReason;
        this.liftedAt = builder.liftedAt;
        this.liftedBy = builder.liftedBy;
        this.liftedByName = builder.liftedByName;
        this.organizationId = builder.organizationId;
        this.rule = builder.rule;
        this.serviceAccountId = builder.serviceAccountId;
        this.serviceAccountName = builder.serviceAccountName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AgentVerdictDto}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.active = active;
        builder.createdAt = createdAt;
        builder.evidence = evidence;
        builder.id = id;
        builder.liftReason = liftReason;
        builder.liftedAt = liftedAt;
        builder.liftedBy = liftedBy;
        builder.liftedByName = liftedByName;
        builder.organizationId = organizationId;
        builder.rule = rule;
        builder.serviceAccountId = serviceAccountId;
        builder.serviceAccountName = serviceAccountName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code active} property.
     *
     * @return the value, never null
     */
    public Boolean active() {
        return Utils.required(active, "active");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code evidence} property.
     *
     * @return the value, never null
     */
    public VerdictEvidence evidence() {
        return Utils.required(evidence, "evidence");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code lift_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> liftReason() {
        return liftReason.asOptional();
    }

    /**
     * The {@code lifted_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> liftedAt() {
        return liftedAt.asOptional();
    }

    /**
     * The Keycloak subject of the human who lifted it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> liftedBy() {
        return liftedBy.asOptional();
    }

    /**
     * The name of the human who lifted it, when it can be resolved.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> liftedByName() {
        return liftedByName.asOptional();
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public VerdictRule rule() {
        return Utils.required(rule, "rule");
    }

    /**
     * The {@code service_account_id} property.
     *
     * @return the value, never null
     */
    public UUID serviceAccountId() {
        return Utils.required(serviceAccountId, "service_account_id");
    }

    /**
     * The account's name, when it can be resolved.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> serviceAccountName() {
        return serviceAccountName.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AgentVerdictDto that = (AgentVerdictDto) o;
        return Objects.equals(active, that.active)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(evidence, that.evidence)
                && Objects.equals(id, that.id)
                && Objects.equals(liftReason, that.liftReason)
                && Objects.equals(liftedAt, that.liftedAt)
                && Objects.equals(liftedBy, that.liftedBy)
                && Objects.equals(liftedByName, that.liftedByName)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(rule, that.rule)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(serviceAccountName, that.serviceAccountName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                active,
                createdAt,
                evidence,
                id,
                liftReason,
                liftedAt,
                liftedBy,
                liftedByName,
                organizationId,
                rule,
                serviceAccountId,
                serviceAccountName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AgentVerdictDto{"
                + "active="
                + active
                + ", createdAt="
                + createdAt
                + ", evidence="
                + evidence
                + ", id="
                + id
                + ", liftReason="
                + liftReason
                + ", liftedAt="
                + liftedAt
                + ", liftedBy="
                + liftedBy
                + ", liftedByName="
                + liftedByName
                + ", organizationId="
                + organizationId
                + ", rule="
                + rule
                + ", serviceAccountId="
                + serviceAccountId
                + ", serviceAccountName="
                + serviceAccountName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AgentVerdictDto}. */
    public static final class Builder {
        private Boolean active;
        private OffsetDateTime createdAt;
        private VerdictEvidence evidence;
        private UUID id;
        private JsonField<String> liftReason = JsonField.missing();
        private JsonField<OffsetDateTime> liftedAt = JsonField.missing();
        private JsonField<String> liftedBy = JsonField.missing();
        private JsonField<String> liftedByName = JsonField.missing();
        private UUID organizationId;
        private VerdictRule rule;
        private UUID serviceAccountId;
        private JsonField<String> serviceAccountName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code active} property.
         *
         * @param active the value
         * @return this builder
         */
        public Builder active(Boolean active) {
            this.active = active;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code evidence} property.
         *
         * @param evidence the value
         * @return this builder
         */
        public Builder evidence(VerdictEvidence evidence) {
            this.evidence = evidence;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code lift_reason} property.
         *
         * @param liftReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder liftReason(String liftReason) {
            this.liftReason = JsonField.ofNullable(liftReason);
            return this;
        }

        /**
         * The {@code lifted_at} property.
         *
         * @param liftedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder liftedAt(OffsetDateTime liftedAt) {
            this.liftedAt = JsonField.ofNullable(liftedAt);
            return this;
        }

        /**
         * The Keycloak subject of the human who lifted it.
         *
         * @param liftedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder liftedBy(String liftedBy) {
            this.liftedBy = JsonField.ofNullable(liftedBy);
            return this;
        }

        /**
         * The name of the human who lifted it, when it can be resolved.
         *
         * @param liftedByName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder liftedByName(String liftedByName) {
            this.liftedByName = JsonField.ofNullable(liftedByName);
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(VerdictRule rule) {
            this.rule = rule;
            return this;
        }

        /**
         * The {@code service_account_id} property.
         *
         * @param serviceAccountId the value
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = serviceAccountId;
            return this;
        }

        /**
         * The account's name, when it can be resolved.
         *
         * @param serviceAccountName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountName(String serviceAccountName) {
            this.serviceAccountName = JsonField.ofNullable(serviceAccountName);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code AgentVerdictDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AgentVerdictDto build() {
            Utils.checkRequired(active, "active");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(evidence, "evidence");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(rule, "rule");
            Utils.checkRequired(serviceAccountId, "service_account_id");
            return new AgentVerdictDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AgentVerdictDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AgentVerdictDto fromJson(String json) {
        return Utils.parse(json, AgentVerdictDto.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
