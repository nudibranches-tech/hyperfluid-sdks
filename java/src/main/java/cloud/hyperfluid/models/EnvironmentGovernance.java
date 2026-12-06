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

/**
 * What an organization says about an environment.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EnvironmentGovernance {
    @JsonProperty("classification")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EnvironmentLabel> classification = JsonField.missing();

    @JsonProperty("discoverable")
    private Boolean discoverable;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EnvironmentGovernance() {}

    private EnvironmentGovernance(Builder builder) {
        this.classification = builder.classification;
        this.discoverable = builder.discoverable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EnvironmentGovernance}.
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
        builder.classification = classification;
        builder.discoverable = discoverable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code classification} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EnvironmentLabel> classification() {
        return classification.asOptional();
    }

    /**
     * Whether members of the organization may find the environment by name in the directory, to ask
     * for access to it.
     *
     * @return the value, never null
     */
    public Boolean discoverable() {
        return Utils.required(discoverable, "discoverable");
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
        EnvironmentGovernance that = (EnvironmentGovernance) o;
        return Objects.equals(classification, that.classification)
                && Objects.equals(discoverable, that.discoverable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(classification, discoverable, additionalProperties);
    }

    @Override
    public String toString() {
        return "EnvironmentGovernance{"
                + "classification="
                + classification
                + ", discoverable="
                + discoverable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EnvironmentGovernance}. */
    public static final class Builder {
        private JsonField<EnvironmentLabel> classification = JsonField.missing();
        private Boolean discoverable;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code classification} property.
         *
         * @param classification the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder classification(EnvironmentLabel classification) {
            this.classification = JsonField.ofNullable(classification);
            return this;
        }

        /**
         * Whether members of the organization may find the environment by name in the directory, to
         * ask for access to it.
         *
         * @param discoverable the value
         * @return this builder
         */
        public Builder discoverable(Boolean discoverable) {
            this.discoverable = discoverable;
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
         * The {@code EnvironmentGovernance}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EnvironmentGovernance build() {
            Utils.checkRequired(discoverable, "discoverable");
            return new EnvironmentGovernance(this);
        }
    }

    /**
     * Parse {@code json} as {@code EnvironmentGovernance}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EnvironmentGovernance fromJson(String json) {
        return Utils.parse(json, EnvironmentGovernance.class);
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
