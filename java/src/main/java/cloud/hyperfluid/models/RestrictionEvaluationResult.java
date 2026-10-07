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
import java.util.UUID;

/**
 * Result of evaluating a single contextual restriction.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RestrictionEvaluationResult {
    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("restriction_id")
    private UUID restrictionId;

    @JsonProperty("restriction_name")
    private String restrictionName;

    @JsonProperty("satisfied")
    private Boolean satisfied;

    @JsonProperty("triggered")
    private Boolean triggered;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RestrictionEvaluationResult() {}

    private RestrictionEvaluationResult(Builder builder) {
        this.reason = builder.reason;
        this.restrictionId = builder.restrictionId;
        this.restrictionName = builder.restrictionName;
        this.satisfied = builder.satisfied;
        this.triggered = builder.triggered;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RestrictionEvaluationResult}.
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
        builder.reason = reason;
        builder.restrictionId = restrictionId;
        builder.restrictionName = restrictionName;
        builder.satisfied = satisfied;
        builder.triggered = triggered;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Human-readable explanation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code restriction_id} property.
     *
     * @return the value, never null
     */
    public UUID restrictionId() {
        return Utils.required(restrictionId, "restriction_id");
    }

    /**
     * The {@code restriction_name} property.
     *
     * @return the value, never null
     */
    public String restrictionName() {
        return Utils.required(restrictionName, "restriction_name");
    }

    /**
     * Whether the user satisfied the requirement.
     *
     * @return the value, never null
     */
    public Boolean satisfied() {
        return Utils.required(satisfied, "satisfied");
    }

    /**
     * Whether the restriction was triggered (data matched selector).
     *
     * @return the value, never null
     */
    public Boolean triggered() {
        return Utils.required(triggered, "triggered");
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
        RestrictionEvaluationResult that = (RestrictionEvaluationResult) o;
        return Objects.equals(reason, that.reason)
                && Objects.equals(restrictionId, that.restrictionId)
                && Objects.equals(restrictionName, that.restrictionName)
                && Objects.equals(satisfied, that.satisfied)
                && Objects.equals(triggered, that.triggered)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                reason, restrictionId, restrictionName, satisfied, triggered, additionalProperties);
    }

    @Override
    public String toString() {
        return "RestrictionEvaluationResult{"
                + "reason="
                + reason
                + ", restrictionId="
                + restrictionId
                + ", restrictionName="
                + restrictionName
                + ", satisfied="
                + satisfied
                + ", triggered="
                + triggered
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RestrictionEvaluationResult}. */
    public static final class Builder {
        private JsonField<String> reason = JsonField.missing();
        private UUID restrictionId;
        private String restrictionName;
        private Boolean satisfied;
        private Boolean triggered;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Human-readable explanation.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code restriction_id} property.
         *
         * @param restrictionId the value
         * @return this builder
         */
        public Builder restrictionId(UUID restrictionId) {
            this.restrictionId = restrictionId;
            return this;
        }

        /**
         * The {@code restriction_name} property.
         *
         * @param restrictionName the value
         * @return this builder
         */
        public Builder restrictionName(String restrictionName) {
            this.restrictionName = restrictionName;
            return this;
        }

        /**
         * Whether the user satisfied the requirement.
         *
         * @param satisfied the value
         * @return this builder
         */
        public Builder satisfied(Boolean satisfied) {
            this.satisfied = satisfied;
            return this;
        }

        /**
         * Whether the restriction was triggered (data matched selector).
         *
         * @param triggered the value
         * @return this builder
         */
        public Builder triggered(Boolean triggered) {
            this.triggered = triggered;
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
         * The {@code RestrictionEvaluationResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RestrictionEvaluationResult build() {
            Utils.checkRequired(restrictionId, "restriction_id");
            Utils.checkRequired(restrictionName, "restriction_name");
            Utils.checkRequired(satisfied, "satisfied");
            Utils.checkRequired(triggered, "triggered");
            return new RestrictionEvaluationResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code RestrictionEvaluationResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RestrictionEvaluationResult fromJson(String json) {
        return Utils.parse(json, RestrictionEvaluationResult.class);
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
