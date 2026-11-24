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

/**
 * Counts per verdict, per severity and per coverage status, computed by the console from validated
 * rows (never taken from the bundle). The only shape of a run's results <code>red_team:read</code>
 * sees.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamRunSummary {
    @JsonProperty("coverage")
    private RedTeamCoverageCounts coverage;

    @JsonProperty("secrets_redacted")
    private Long secretsRedacted;

    @JsonProperty("severities")
    private RedTeamSeverityCounts severities;

    @JsonProperty("verdicts")
    private RedTeamVerdictCounts verdicts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamRunSummary() {}

    private RedTeamRunSummary(Builder builder) {
        this.coverage = builder.coverage;
        this.secretsRedacted = builder.secretsRedacted;
        this.severities = builder.severities;
        this.verdicts = builder.verdicts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamRunSummary}.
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
        builder.coverage = coverage;
        builder.secretsRedacted = secretsRedacted;
        builder.severities = severities;
        builder.verdicts = verdicts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code coverage} property.
     *
     * @return the value, never null
     */
    public RedTeamCoverageCounts coverage() {
        return Utils.required(coverage, "coverage");
    }

    /**
     * The {@code secrets_redacted} property.
     *
     * @return the value, never null
     */
    public Long secretsRedacted() {
        return Utils.required(secretsRedacted, "secrets_redacted");
    }

    /**
     * The {@code severities} property.
     *
     * @return the value, never null
     */
    public RedTeamSeverityCounts severities() {
        return Utils.required(severities, "severities");
    }

    /**
     * The {@code verdicts} property.
     *
     * @return the value, never null
     */
    public RedTeamVerdictCounts verdicts() {
        return Utils.required(verdicts, "verdicts");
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
        RedTeamRunSummary that = (RedTeamRunSummary) o;
        return Objects.equals(coverage, that.coverage)
                && Objects.equals(secretsRedacted, that.secretsRedacted)
                && Objects.equals(severities, that.severities)
                && Objects.equals(verdicts, that.verdicts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coverage, secretsRedacted, severities, verdicts, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamRunSummary{"
                + "coverage="
                + coverage
                + ", secretsRedacted="
                + secretsRedacted
                + ", severities="
                + severities
                + ", verdicts="
                + verdicts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamRunSummary}. */
    public static final class Builder {
        private RedTeamCoverageCounts coverage;
        private Long secretsRedacted;
        private RedTeamSeverityCounts severities;
        private RedTeamVerdictCounts verdicts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code coverage} property.
         *
         * @param coverage the value
         * @return this builder
         */
        public Builder coverage(RedTeamCoverageCounts coverage) {
            this.coverage = coverage;
            return this;
        }

        /**
         * The {@code secrets_redacted} property.
         *
         * @param secretsRedacted the value
         * @return this builder
         */
        public Builder secretsRedacted(Long secretsRedacted) {
            this.secretsRedacted = secretsRedacted;
            return this;
        }

        /**
         * The {@code severities} property.
         *
         * @param severities the value
         * @return this builder
         */
        public Builder severities(RedTeamSeverityCounts severities) {
            this.severities = severities;
            return this;
        }

        /**
         * The {@code verdicts} property.
         *
         * @param verdicts the value
         * @return this builder
         */
        public Builder verdicts(RedTeamVerdictCounts verdicts) {
            this.verdicts = verdicts;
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
         * The {@code RedTeamRunSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamRunSummary build() {
            Utils.checkRequired(coverage, "coverage");
            Utils.checkRequired(secretsRedacted, "secrets_redacted");
            Utils.checkRequired(severities, "severities");
            Utils.checkRequired(verdicts, "verdicts");
            return new RedTeamRunSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamRunSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamRunSummary fromJson(String json) {
        return Utils.parse(json, RedTeamRunSummary.class);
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
