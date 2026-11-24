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
public final class SeverityAssessment {
    @JsonProperty("impact")
    private ScoredReason impact;

    @JsonProperty("likelihood")
    private ScoredReason likelihood;

    @JsonProperty("overall_severity")
    private RedTeamSeverity overallSeverity;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SeverityAssessment() {}

    private SeverityAssessment(Builder builder) {
        this.impact = builder.impact;
        this.likelihood = builder.likelihood;
        this.overallSeverity = builder.overallSeverity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SeverityAssessment}.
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
        builder.impact = impact;
        builder.likelihood = likelihood;
        builder.overallSeverity = overallSeverity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code impact} property.
     *
     * @return the value, never null
     */
    public ScoredReason impact() {
        return Utils.required(impact, "impact");
    }

    /**
     * The {@code likelihood} property.
     *
     * @return the value, never null
     */
    public ScoredReason likelihood() {
        return Utils.required(likelihood, "likelihood");
    }

    /**
     * The {@code overall_severity} property.
     *
     * @return the value, never null
     */
    public RedTeamSeverity overallSeverity() {
        return Utils.required(overallSeverity, "overall_severity");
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
        SeverityAssessment that = (SeverityAssessment) o;
        return Objects.equals(impact, that.impact)
                && Objects.equals(likelihood, that.likelihood)
                && Objects.equals(overallSeverity, that.overallSeverity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(impact, likelihood, overallSeverity, additionalProperties);
    }

    @Override
    public String toString() {
        return "SeverityAssessment{"
                + "impact="
                + impact
                + ", likelihood="
                + likelihood
                + ", overallSeverity="
                + overallSeverity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SeverityAssessment}. */
    public static final class Builder {
        private ScoredReason impact;
        private ScoredReason likelihood;
        private RedTeamSeverity overallSeverity;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code impact} property.
         *
         * @param impact the value
         * @return this builder
         */
        public Builder impact(ScoredReason impact) {
            this.impact = impact;
            return this;
        }

        /**
         * The {@code likelihood} property.
         *
         * @param likelihood the value
         * @return this builder
         */
        public Builder likelihood(ScoredReason likelihood) {
            this.likelihood = likelihood;
            return this;
        }

        /**
         * The {@code overall_severity} property.
         *
         * @param overallSeverity the value
         * @return this builder
         */
        public Builder overallSeverity(RedTeamSeverity overallSeverity) {
            this.overallSeverity = overallSeverity;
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
         * The {@code SeverityAssessment}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SeverityAssessment build() {
            Utils.checkRequired(impact, "impact");
            Utils.checkRequired(likelihood, "likelihood");
            Utils.checkRequired(overallSeverity, "overall_severity");
            return new SeverityAssessment(this);
        }
    }

    /**
     * Parse {@code json} as {@code SeverityAssessment}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SeverityAssessment fromJson(String json) {
        return Utils.parse(json, SeverityAssessment.class);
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
