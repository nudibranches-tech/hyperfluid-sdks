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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One tracked run of the repository that stored results.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamTrendPoint {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("profile")
    private RedTeamProfile profile;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("scoped")
    private Boolean scoped;

    @JsonProperty("source_commit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceCommit = JsonField.missing();

    @JsonProperty("status")
    private RedTeamRunState status;

    @JsonProperty("summary")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamRunSummary> summary = JsonField.missing();

    @JsonProperty("trigger")
    private RedTeamRunTrigger trigger;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamTrendPoint() {}

    private RedTeamTrendPoint(Builder builder) {
        this.createdAt = builder.createdAt;
        this.finishedAt = builder.finishedAt;
        this.profile = builder.profile;
        this.runId = builder.runId;
        this.scoped = builder.scoped;
        this.sourceCommit = builder.sourceCommit;
        this.status = builder.status;
        this.summary = builder.summary;
        this.trigger = builder.trigger;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamTrendPoint}.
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
        builder.createdAt = createdAt;
        builder.finishedAt = finishedAt;
        builder.profile = profile;
        builder.runId = runId;
        builder.scoped = scoped;
        builder.sourceCommit = sourceCommit;
        builder.status = status;
        builder.summary = summary;
        builder.trigger = trigger;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code finished_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> finishedAt() {
        return finishedAt.asOptional();
    }

    /**
     * The {@code profile} property.
     *
     * @return the value, never null
     */
    public RedTeamProfile profile() {
        return Utils.required(profile, "profile");
    }

    /**
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
    }

    /**
     * A scoped or diff run covered part of the repository: its counts do not compare with a full
     * run's.
     *
     * @return the value, never null
     */
    public Boolean scoped() {
        return Utils.required(scoped, "scoped");
    }

    /**
     * The {@code source_commit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourceCommit() {
        return sourceCommit.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public RedTeamRunState status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamRunSummary> summary() {
        return summary.asOptional();
    }

    /**
     * The {@code trigger} property.
     *
     * @return the value, never null
     */
    public RedTeamRunTrigger trigger() {
        return Utils.required(trigger, "trigger");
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
        RedTeamTrendPoint that = (RedTeamTrendPoint) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(profile, that.profile)
                && Objects.equals(runId, that.runId)
                && Objects.equals(scoped, that.scoped)
                && Objects.equals(sourceCommit, that.sourceCommit)
                && Objects.equals(status, that.status)
                && Objects.equals(summary, that.summary)
                && Objects.equals(trigger, that.trigger)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                finishedAt,
                profile,
                runId,
                scoped,
                sourceCommit,
                status,
                summary,
                trigger,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamTrendPoint{"
                + "createdAt="
                + createdAt
                + ", finishedAt="
                + finishedAt
                + ", profile="
                + profile
                + ", runId="
                + runId
                + ", scoped="
                + scoped
                + ", sourceCommit="
                + sourceCommit
                + ", status="
                + status
                + ", summary="
                + summary
                + ", trigger="
                + trigger
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamTrendPoint}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private RedTeamProfile profile;
        private UUID runId;
        private Boolean scoped;
        private JsonField<String> sourceCommit = JsonField.missing();
        private RedTeamRunState status;
        private JsonField<RedTeamRunSummary> summary = JsonField.missing();
        private RedTeamRunTrigger trigger;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code finished_at} property.
         *
         * @param finishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = JsonField.ofNullable(finishedAt);
            return this;
        }

        /**
         * The {@code profile} property.
         *
         * @param profile the value
         * @return this builder
         */
        public Builder profile(RedTeamProfile profile) {
            this.profile = profile;
            return this;
        }

        /**
         * The {@code run_id} property.
         *
         * @param runId the value
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
            return this;
        }

        /**
         * A scoped or diff run covered part of the repository: its counts do not compare with a
         * full run's.
         *
         * @param scoped the value
         * @return this builder
         */
        public Builder scoped(Boolean scoped) {
            this.scoped = scoped;
            return this;
        }

        /**
         * The {@code source_commit} property.
         *
         * @param sourceCommit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceCommit(String sourceCommit) {
            this.sourceCommit = JsonField.ofNullable(sourceCommit);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(RedTeamRunState status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder summary(RedTeamRunSummary summary) {
            this.summary = JsonField.ofNullable(summary);
            return this;
        }

        /**
         * The {@code trigger} property.
         *
         * @param trigger the value
         * @return this builder
         */
        public Builder trigger(RedTeamRunTrigger trigger) {
            this.trigger = trigger;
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
         * The {@code RedTeamTrendPoint}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamTrendPoint build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(profile, "profile");
            Utils.checkRequired(runId, "run_id");
            Utils.checkRequired(scoped, "scoped");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(trigger, "trigger");
            return new RedTeamTrendPoint(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamTrendPoint}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamTrendPoint fromJson(String json) {
        return Utils.parse(json, RedTeamTrendPoint.class);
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
