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

import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class ValidationPlan {
    @JsonProperty("deployment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> deployment = JsonField.missing();

    @JsonProperty("local")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> local = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ValidationPlan() {}

    private ValidationPlan(Builder builder) {
        this.deployment = builder.deployment;
        this.local = builder.local;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ValidationPlan}.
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
        builder.deployment = deployment;
        builder.local = local;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code deployment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> deployment() {
        return deployment.asOptional();
    }

    /**
     * The {@code local} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> local() {
        return local.asOptional();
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
        ValidationPlan that = (ValidationPlan) o;
        return Objects.equals(deployment, that.deployment)
                && Objects.equals(local, that.local)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deployment, local, additionalProperties);
    }

    @Override
    public String toString() {
        return "ValidationPlan{"
                + "deployment="
                + deployment
                + ", local="
                + local
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ValidationPlan}. */
    public static final class Builder {
        private JsonField<String> deployment = JsonField.missing();
        private JsonField<String> local = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code deployment} property.
         *
         * @param deployment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deployment(String deployment) {
            this.deployment = JsonField.ofNullable(deployment);
            return this;
        }

        /**
         * The {@code local} property.
         *
         * @param local the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder local(String local) {
            this.local = JsonField.ofNullable(local);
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
         * The {@code ValidationPlan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ValidationPlan build() {
            return new ValidationPlan(this);
        }
    }

    /**
     * Parse {@code json} as {@code ValidationPlan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ValidationPlan fromJson(String json) {
        return Utils.parse(json, ValidationPlan.class);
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
