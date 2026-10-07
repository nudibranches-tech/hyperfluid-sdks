// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * What an organization holds right now.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditBalance {
    @JsonProperty("balance_micro_credits")
    private Long balanceMicroCredits;

    @JsonProperty("lifetime_granted_micro_credits")
    private Long lifetimeGrantedMicroCredits;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditBalance() {}

    private CreditBalance(Builder builder) {
        this.balanceMicroCredits = builder.balanceMicroCredits;
        this.lifetimeGrantedMicroCredits = builder.lifetimeGrantedMicroCredits;
        this.organizationId = builder.organizationId;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditBalance}.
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
        builder.balanceMicroCredits = balanceMicroCredits;
        builder.lifetimeGrantedMicroCredits = lifetimeGrantedMicroCredits;
        builder.organizationId = organizationId;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * May be negative: calls settle after admission, and a settlement refused for want of balance
     * would be a debit we simply lost. The gateway refuses at zero; the ledger records what
     * actually happened.
     *
     * @return the value, never null
     */
    public Long balanceMicroCredits() {
        return Utils.required(balanceMicroCredits, "balance_micro_credits");
    }

    /**
     * The {@code lifetime_granted_micro_credits} property.
     *
     * @return the value, never null
     */
    public Long lifetimeGrantedMicroCredits() {
        return Utils.required(lifetimeGrantedMicroCredits, "lifetime_granted_micro_credits");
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
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        CreditBalance that = (CreditBalance) o;
        return Objects.equals(balanceMicroCredits, that.balanceMicroCredits)
                && Objects.equals(lifetimeGrantedMicroCredits, that.lifetimeGrantedMicroCredits)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                balanceMicroCredits,
                lifetimeGrantedMicroCredits,
                organizationId,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditBalance{"
                + "balanceMicroCredits="
                + balanceMicroCredits
                + ", lifetimeGrantedMicroCredits="
                + lifetimeGrantedMicroCredits
                + ", organizationId="
                + organizationId
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditBalance}. */
    public static final class Builder {
        private Long balanceMicroCredits;
        private Long lifetimeGrantedMicroCredits;
        private UUID organizationId;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * May be negative: calls settle after admission, and a settlement refused for want of
         * balance would be a debit we simply lost. The gateway refuses at zero; the ledger records
         * what actually happened.
         *
         * @param balanceMicroCredits the value
         * @return this builder
         */
        public Builder balanceMicroCredits(Long balanceMicroCredits) {
            this.balanceMicroCredits = balanceMicroCredits;
            return this;
        }

        /**
         * The {@code lifetime_granted_micro_credits} property.
         *
         * @param lifetimeGrantedMicroCredits the value
         * @return this builder
         */
        public Builder lifetimeGrantedMicroCredits(Long lifetimeGrantedMicroCredits) {
            this.lifetimeGrantedMicroCredits = lifetimeGrantedMicroCredits;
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
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code CreditBalance}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditBalance build() {
            Utils.checkRequired(balanceMicroCredits, "balance_micro_credits");
            Utils.checkRequired(lifetimeGrantedMicroCredits, "lifetime_granted_micro_credits");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(updatedAt, "updated_at");
            return new CreditBalance(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditBalance}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreditBalance fromJson(String json) {
        return Utils.parse(json, CreditBalance.class);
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
