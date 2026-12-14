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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UserPoolStatus {
    @JsonProperty("conditions")
    private List<Map<String, Object>> conditions;

    @JsonProperty("host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> host = JsonField.missing();

    @JsonProperty("issuer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> issuer = JsonField.missing();

    @JsonProperty("observedGeneration")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> observedGeneration = JsonField.missing();

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UserPoolPhase> phase = JsonField.missing();

    @JsonProperty("poolId")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> poolId = JsonField.missing();

    @JsonProperty("restrictions")
    private List<String> restrictions;

    @JsonProperty("staffClient")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> staffClient = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserPoolStatus() {}

    private UserPoolStatus(Builder builder) {
        this.conditions = Utils.copyList(builder.conditions);
        this.host = builder.host;
        this.issuer = builder.issuer;
        this.observedGeneration = builder.observedGeneration;
        this.phase = builder.phase;
        this.poolId = builder.poolId;
        this.restrictions = Utils.copyList(builder.restrictions);
        this.staffClient = builder.staffClient;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserPoolStatus}.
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
        builder.conditions = Utils.mutableList(conditions);
        builder.host = host;
        builder.issuer = issuer;
        builder.observedGeneration = observedGeneration;
        builder.phase = phase;
        builder.poolId = poolId;
        builder.restrictions = Utils.mutableList(restrictions);
        builder.staffClient = staffClient;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code conditions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Map<String, Object>>> conditions() {
        return Optional.ofNullable(conditions);
    }

    /**
     * The host the pool is served on, allocated once and never recomputed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> host() {
        return host.asOptional();
    }

    /**
     * The {@code issuer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> issuer() {
        return issuer.asOptional();
    }

    /**
     * The {@code observedGeneration} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> observedGeneration() {
        return observedGeneration.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UserPoolPhase> phase() {
        return phase.asOptional();
    }

    /**
     * The facade's id for the pool, stable for its whole life.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> poolId() {
        return poolId.asOptional();
    }

    /**
     * Codes of the security rules the operator applied to the spec (<code>Restriction::code</code>
     * ), for the console to explain.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> restrictions() {
        return Optional.ofNullable(restrictions);
    }

    /**
     * The pool's client in the organization's realm, deleted once the staff connection leaves the
     * spec.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> staffClient() {
        return staffClient.asOptional();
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
        UserPoolStatus that = (UserPoolStatus) o;
        return Objects.equals(conditions, that.conditions)
                && Objects.equals(host, that.host)
                && Objects.equals(issuer, that.issuer)
                && Objects.equals(observedGeneration, that.observedGeneration)
                && Objects.equals(phase, that.phase)
                && Objects.equals(poolId, that.poolId)
                && Objects.equals(restrictions, that.restrictions)
                && Objects.equals(staffClient, that.staffClient)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                conditions,
                host,
                issuer,
                observedGeneration,
                phase,
                poolId,
                restrictions,
                staffClient,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UserPoolStatus{"
                + "conditions="
                + conditions
                + ", host="
                + host
                + ", issuer="
                + issuer
                + ", observedGeneration="
                + observedGeneration
                + ", phase="
                + phase
                + ", poolId="
                + poolId
                + ", restrictions="
                + restrictions
                + ", staffClient="
                + staffClient
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserPoolStatus}. */
    public static final class Builder {
        private List<Map<String, Object>> conditions;
        private JsonField<String> host = JsonField.missing();
        private JsonField<String> issuer = JsonField.missing();
        private JsonField<Long> observedGeneration = JsonField.missing();
        private JsonField<UserPoolPhase> phase = JsonField.missing();
        private JsonField<String> poolId = JsonField.missing();
        private List<String> restrictions;
        private JsonField<String> staffClient = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(List<Map<String, Object>> conditions) {
            this.conditions = Utils.mutableList(conditions);
            return this;
        }

        /**
         * Adds an item to {@code conditions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConditionsItem(Map<String, Object> item) {
            if (this.conditions == null) {
                this.conditions = new ArrayList<>();
            }
            this.conditions.add(item);
            return this;
        }

        /**
         * The host the pool is served on, allocated once and never recomputed.
         *
         * @param host the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder host(String host) {
            this.host = JsonField.ofNullable(host);
            return this;
        }

        /**
         * The {@code issuer} property.
         *
         * @param issuer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder issuer(String issuer) {
            this.issuer = JsonField.ofNullable(issuer);
            return this;
        }

        /**
         * The {@code observedGeneration} property.
         *
         * @param observedGeneration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder observedGeneration(Long observedGeneration) {
            this.observedGeneration = JsonField.ofNullable(observedGeneration);
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(UserPoolPhase phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * The facade's id for the pool, stable for its whole life.
         *
         * @param poolId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder poolId(String poolId) {
            this.poolId = JsonField.ofNullable(poolId);
            return this;
        }

        /**
         * Codes of the security rules the operator applied to the spec (<code>Restriction::code
         * </code>), for the console to explain.
         *
         * @param restrictions the value
         * @return this builder
         */
        public Builder restrictions(List<String> restrictions) {
            this.restrictions = Utils.mutableList(restrictions);
            return this;
        }

        /**
         * Adds an item to {@code restrictions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRestrictionsItem(String item) {
            if (this.restrictions == null) {
                this.restrictions = new ArrayList<>();
            }
            this.restrictions.add(item);
            return this;
        }

        /**
         * The pool's client in the organization's realm, deleted once the staff connection leaves
         * the spec.
         *
         * @param staffClient the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder staffClient(String staffClient) {
            this.staffClient = JsonField.ofNullable(staffClient);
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
         * The {@code UserPoolStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserPoolStatus build() {
            return new UserPoolStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserPoolStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserPoolStatus fromJson(String json) {
        return Utils.parse(json, UserPoolStatus.class);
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
