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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogInvestigationResultFoundVariant {
    @JsonProperty("cause")
    private String cause;

    @JsonProperty("confidence")
    private InvestigationConfidence confidence;

    @JsonProperty("evidence")
    private List<Evidence> evidence;

    @JsonProperty("fixes")
    private List<SuggestedFix> fixes;

    @JsonProperty("outcome")
    private String outcome = "found";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationResultFoundVariant() {}

    private LogInvestigationResultFoundVariant(Builder builder) {
        this.cause = builder.cause;
        this.confidence = builder.confidence;
        this.evidence = Utils.copyList(builder.evidence);
        this.fixes = Utils.copyList(builder.fixes);
        this.outcome = builder.outcome;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationResultFoundVariant}.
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
        builder.cause = cause;
        builder.confidence = confidence;
        builder.evidence = Utils.mutableList(evidence);
        builder.fixes = Utils.mutableList(fixes);
        builder.outcome = outcome;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * At most 1200 characters, plain text.
     *
     * @return the value, never null
     */
    public String cause() {
        return Utils.required(cause, "cause");
    }

    /**
     * The {@code confidence} property.
     *
     * @return the value, never null
     */
    public InvestigationConfidence confidence() {
        return Utils.required(confidence, "confidence");
    }

    /**
     * 1 to 8 entries.
     *
     * @return the value, never null
     */
    public List<Evidence> evidence() {
        return Utils.required(evidence, "evidence");
    }

    /**
     * 0 to 4 entries.
     *
     * @return the value, never null
     */
    public List<SuggestedFix> fixes() {
        return Utils.required(fixes, "fixes");
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public String outcome() {
        return Utils.required(outcome, "outcome");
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
        LogInvestigationResultFoundVariant that = (LogInvestigationResultFoundVariant) o;
        return Objects.equals(cause, that.cause)
                && Objects.equals(confidence, that.confidence)
                && Objects.equals(evidence, that.evidence)
                && Objects.equals(fixes, that.fixes)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cause, confidence, evidence, fixes, outcome, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationResultFoundVariant{"
                + "cause="
                + cause
                + ", confidence="
                + confidence
                + ", evidence="
                + evidence
                + ", fixes="
                + fixes
                + ", outcome="
                + outcome
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationResultFoundVariant}. */
    public static final class Builder {
        private String cause;
        private InvestigationConfidence confidence;
        private List<Evidence> evidence;
        private List<SuggestedFix> fixes;
        private String outcome = "found";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * At most 1200 characters, plain text.
         *
         * @param cause the value
         * @return this builder
         */
        public Builder cause(String cause) {
            this.cause = cause;
            return this;
        }

        /**
         * The {@code confidence} property.
         *
         * @param confidence the value
         * @return this builder
         */
        public Builder confidence(InvestigationConfidence confidence) {
            this.confidence = confidence;
            return this;
        }

        /**
         * 1 to 8 entries.
         *
         * @param evidence the value
         * @return this builder
         */
        public Builder evidence(List<Evidence> evidence) {
            this.evidence = Utils.mutableList(evidence);
            return this;
        }

        /**
         * Adds an item to {@code evidence}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEvidenceItem(Evidence item) {
            if (this.evidence == null) {
                this.evidence = new ArrayList<>();
            }
            this.evidence.add(item);
            return this;
        }

        /**
         * 0 to 4 entries.
         *
         * @param fixes the value
         * @return this builder
         */
        public Builder fixes(List<SuggestedFix> fixes) {
            this.fixes = Utils.mutableList(fixes);
            return this;
        }

        /**
         * Adds an item to {@code fixes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFixesItem(SuggestedFix item) {
            if (this.fixes == null) {
                this.fixes = new ArrayList<>();
            }
            this.fixes.add(item);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(String outcome) {
            this.outcome = outcome;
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
         * The {@code LogInvestigationResultFoundVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationResultFoundVariant build() {
            Utils.checkRequired(cause, "cause");
            Utils.checkRequired(confidence, "confidence");
            Utils.checkRequired(evidence, "evidence");
            Utils.checkRequired(fixes, "fixes");
            Utils.checkRequired(outcome, "outcome");
            return new LogInvestigationResultFoundVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationResultFoundVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationResultFoundVariant fromJson(String json) {
        return Utils.parse(json, LogInvestigationResultFoundVariant.class);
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
