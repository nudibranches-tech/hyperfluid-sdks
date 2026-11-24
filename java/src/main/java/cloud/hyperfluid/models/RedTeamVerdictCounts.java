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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamVerdictCounts {
    @JsonProperty("confirmed")
    private Integer confirmed;

    @JsonProperty("needs_validation")
    private Integer needsValidation;

    @JsonProperty("rejected")
    private Integer rejected;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamVerdictCounts() {}

    private RedTeamVerdictCounts(Builder builder) {
        this.confirmed = builder.confirmed;
        this.needsValidation = builder.needsValidation;
        this.rejected = builder.rejected;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamVerdictCounts}.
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
        builder.confirmed = confirmed;
        builder.needsValidation = needsValidation;
        builder.rejected = rejected;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code confirmed} property.
     *
     * @return the value, never null
     */
    public Integer confirmed() {
        return Utils.required(confirmed, "confirmed");
    }

    /**
     * The {@code needs_validation} property.
     *
     * @return the value, never null
     */
    public Integer needsValidation() {
        return Utils.required(needsValidation, "needs_validation");
    }

    /**
     * The {@code rejected} property.
     *
     * @return the value, never null
     */
    public Integer rejected() {
        return Utils.required(rejected, "rejected");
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
        RedTeamVerdictCounts that = (RedTeamVerdictCounts) o;
        return Objects.equals(confirmed, that.confirmed)
                && Objects.equals(needsValidation, that.needsValidation)
                && Objects.equals(rejected, that.rejected)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(confirmed, needsValidation, rejected, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamVerdictCounts{"
                + "confirmed="
                + confirmed
                + ", needsValidation="
                + needsValidation
                + ", rejected="
                + rejected
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamVerdictCounts}. */
    public static final class Builder {
        private Integer confirmed;
        private Integer needsValidation;
        private Integer rejected;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code confirmed} property.
         *
         * @param confirmed the value
         * @return this builder
         */
        public Builder confirmed(Integer confirmed) {
            this.confirmed = confirmed;
            return this;
        }

        /**
         * The {@code needs_validation} property.
         *
         * @param needsValidation the value
         * @return this builder
         */
        public Builder needsValidation(Integer needsValidation) {
            this.needsValidation = needsValidation;
            return this;
        }

        /**
         * The {@code rejected} property.
         *
         * @param rejected the value
         * @return this builder
         */
        public Builder rejected(Integer rejected) {
            this.rejected = rejected;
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
         * The {@code RedTeamVerdictCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamVerdictCounts build() {
            Utils.checkRequired(confirmed, "confirmed");
            Utils.checkRequired(needsValidation, "needs_validation");
            Utils.checkRequired(rejected, "rejected");
            return new RedTeamVerdictCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamVerdictCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamVerdictCounts fromJson(String json) {
        return Utils.parse(json, RedTeamVerdictCounts.class);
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
