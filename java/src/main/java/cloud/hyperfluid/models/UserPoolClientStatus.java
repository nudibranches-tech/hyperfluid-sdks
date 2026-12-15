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
public final class UserPoolClientStatus {
    @JsonProperty("clientId")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientId = JsonField.missing();

    @JsonProperty("conditions")
    private List<Map<String, Object>> conditions;

    @JsonProperty("observedGeneration")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> observedGeneration = JsonField.missing();

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UserPoolPhase> phase = JsonField.missing();

    @JsonProperty("poolId")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> poolId = JsonField.missing();

    @JsonProperty("secretName")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> secretName = JsonField.missing();

    @JsonProperty("secretRotation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> secretRotation = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserPoolClientStatus() {}

    private UserPoolClientStatus(Builder builder) {
        this.clientId = builder.clientId;
        this.conditions = Utils.copyList(builder.conditions);
        this.observedGeneration = builder.observedGeneration;
        this.phase = builder.phase;
        this.poolId = builder.poolId;
        this.secretName = builder.secretName;
        this.secretRotation = builder.secretRotation;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserPoolClientStatus}.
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
        builder.clientId = clientId;
        builder.conditions = Utils.mutableList(conditions);
        builder.observedGeneration = observedGeneration;
        builder.phase = phase;
        builder.poolId = poolId;
        builder.secretName = secretName;
        builder.secretRotation = secretRotation;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code clientId} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientId() {
        return clientId.asOptional();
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
     * Facade id of the pool <code>client_id</code> is registered in. A client whose <code>poolRef
     * </code> moved is unregistered from this pool first.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> poolId() {
        return poolId.asOptional();
    }

    /**
     * Secret in the same namespace holding <code>client_id</code>, <code>client_secret</code> and
     * <code>issuer</code> (Confidential and Machine only).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> secretName() {
        return secretName.asOptional();
    }

    /**
     * The <code>ROTATE_SECRET_ANNOTATION</code> value the current secret answers.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> secretRotation() {
        return secretRotation.asOptional();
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
        UserPoolClientStatus that = (UserPoolClientStatus) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(observedGeneration, that.observedGeneration)
                && Objects.equals(phase, that.phase)
                && Objects.equals(poolId, that.poolId)
                && Objects.equals(secretName, that.secretName)
                && Objects.equals(secretRotation, that.secretRotation)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientId,
                conditions,
                observedGeneration,
                phase,
                poolId,
                secretName,
                secretRotation,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UserPoolClientStatus{"
                + "clientId="
                + clientId
                + ", conditions="
                + conditions
                + ", observedGeneration="
                + observedGeneration
                + ", phase="
                + phase
                + ", poolId="
                + poolId
                + ", secretName="
                + secretName
                + ", secretRotation="
                + secretRotation
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserPoolClientStatus}. */
    public static final class Builder {
        private JsonField<String> clientId = JsonField.missing();
        private List<Map<String, Object>> conditions;
        private JsonField<Long> observedGeneration = JsonField.missing();
        private JsonField<UserPoolPhase> phase = JsonField.missing();
        private JsonField<String> poolId = JsonField.missing();
        private JsonField<String> secretName = JsonField.missing();
        private JsonField<String> secretRotation = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code clientId} property.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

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
         * Facade id of the pool <code>client_id</code> is registered in. A client whose <code>
         * poolRef</code> moved is unregistered from this pool first.
         *
         * @param poolId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder poolId(String poolId) {
            this.poolId = JsonField.ofNullable(poolId);
            return this;
        }

        /**
         * Secret in the same namespace holding <code>client_id</code>, <code>client_secret</code>
         * and <code>issuer</code> (Confidential and Machine only).
         *
         * @param secretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretName(String secretName) {
            this.secretName = JsonField.ofNullable(secretName);
            return this;
        }

        /**
         * The <code>ROTATE_SECRET_ANNOTATION</code> value the current secret answers.
         *
         * @param secretRotation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretRotation(String secretRotation) {
            this.secretRotation = JsonField.ofNullable(secretRotation);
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
         * The {@code UserPoolClientStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserPoolClientStatus build() {
            return new UserPoolClientStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserPoolClientStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserPoolClientStatus fromJson(String json) {
        return Utils.parse(json, UserPoolClientStatus.class);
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
