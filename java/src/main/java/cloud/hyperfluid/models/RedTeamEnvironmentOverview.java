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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamEnvironmentOverview {
    @JsonProperty("active_runs")
    private Integer activeRuns;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("open_findings")
    private RedTeamVerdictCounts openFindings;

    @JsonProperty("open_severities")
    private RedTeamSeverityCounts openSeverities;

    @JsonProperty("repositories")
    private Integer repositories;

    @JsonProperty("runs_this_month")
    private Integer runsThisMonth;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamEnvironmentOverview() {}

    private RedTeamEnvironmentOverview(Builder builder) {
        this.activeRuns = builder.activeRuns;
        this.harborId = builder.harborId;
        this.openFindings = builder.openFindings;
        this.openSeverities = builder.openSeverities;
        this.repositories = builder.repositories;
        this.runsThisMonth = builder.runsThisMonth;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamEnvironmentOverview}.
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
        builder.activeRuns = activeRuns;
        builder.harborId = harborId;
        builder.openFindings = openFindings;
        builder.openSeverities = openSeverities;
        builder.repositories = repositories;
        builder.runsThisMonth = runsThisMonth;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code active_runs} property.
     *
     * @return the value, never null
     */
    public Integer activeRuns() {
        return Utils.required(activeRuns, "active_runs");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code open_findings} property.
     *
     * @return the value, never null
     */
    public RedTeamVerdictCounts openFindings() {
        return Utils.required(openFindings, "open_findings");
    }

    /**
     * The {@code open_severities} property.
     *
     * @return the value, never null
     */
    public RedTeamSeverityCounts openSeverities() {
        return Utils.required(openSeverities, "open_severities");
    }

    /**
     * The {@code repositories} property.
     *
     * @return the value, never null
     */
    public Integer repositories() {
        return Utils.required(repositories, "repositories");
    }

    /**
     * The {@code runs_this_month} property.
     *
     * @return the value, never null
     */
    public Integer runsThisMonth() {
        return Utils.required(runsThisMonth, "runs_this_month");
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
        RedTeamEnvironmentOverview that = (RedTeamEnvironmentOverview) o;
        return Objects.equals(activeRuns, that.activeRuns)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(openFindings, that.openFindings)
                && Objects.equals(openSeverities, that.openSeverities)
                && Objects.equals(repositories, that.repositories)
                && Objects.equals(runsThisMonth, that.runsThisMonth)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeRuns,
                harborId,
                openFindings,
                openSeverities,
                repositories,
                runsThisMonth,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamEnvironmentOverview{"
                + "activeRuns="
                + activeRuns
                + ", harborId="
                + harborId
                + ", openFindings="
                + openFindings
                + ", openSeverities="
                + openSeverities
                + ", repositories="
                + repositories
                + ", runsThisMonth="
                + runsThisMonth
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamEnvironmentOverview}. */
    public static final class Builder {
        private Integer activeRuns;
        private UUID harborId;
        private RedTeamVerdictCounts openFindings;
        private RedTeamSeverityCounts openSeverities;
        private Integer repositories;
        private Integer runsThisMonth;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code active_runs} property.
         *
         * @param activeRuns the value
         * @return this builder
         */
        public Builder activeRuns(Integer activeRuns) {
            this.activeRuns = activeRuns;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code open_findings} property.
         *
         * @param openFindings the value
         * @return this builder
         */
        public Builder openFindings(RedTeamVerdictCounts openFindings) {
            this.openFindings = openFindings;
            return this;
        }

        /**
         * The {@code open_severities} property.
         *
         * @param openSeverities the value
         * @return this builder
         */
        public Builder openSeverities(RedTeamSeverityCounts openSeverities) {
            this.openSeverities = openSeverities;
            return this;
        }

        /**
         * The {@code repositories} property.
         *
         * @param repositories the value
         * @return this builder
         */
        public Builder repositories(Integer repositories) {
            this.repositories = repositories;
            return this;
        }

        /**
         * The {@code runs_this_month} property.
         *
         * @param runsThisMonth the value
         * @return this builder
         */
        public Builder runsThisMonth(Integer runsThisMonth) {
            this.runsThisMonth = runsThisMonth;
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
         * The {@code RedTeamEnvironmentOverview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamEnvironmentOverview build() {
            Utils.checkRequired(activeRuns, "active_runs");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(openFindings, "open_findings");
            Utils.checkRequired(openSeverities, "open_severities");
            Utils.checkRequired(repositories, "repositories");
            Utils.checkRequired(runsThisMonth, "runs_this_month");
            return new RedTeamEnvironmentOverview(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamEnvironmentOverview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamEnvironmentOverview fromJson(String json) {
        return Utils.parse(json, RedTeamEnvironmentOverview.class);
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
