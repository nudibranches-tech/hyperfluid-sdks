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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * <code>GET …/runs/{id}/timeline</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunTimelineView {
    @JsonProperty("build")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunTimelineBuild> build_ = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("last_activity_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastActivityAt = JsonField.missing();

    @JsonProperty("limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunLimitsView> limits = JsonField.missing();

    @JsonProperty("preview_ready_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> previewReadyAt = JsonField.missing();

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("stages")
    private List<RunStageEntry> stages;

    @JsonProperty("status")
    private YggRunStatus status;

    @JsonProperty("usage")
    private RunUsage usage;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunTimelineView() {}

    private RunTimelineView(Builder builder) {
        this.build_ = builder.build_;
        this.createdAt = builder.createdAt;
        this.finishedAt = builder.finishedAt;
        this.lastActivityAt = builder.lastActivityAt;
        this.limits = builder.limits;
        this.previewReadyAt = builder.previewReadyAt;
        this.runId = builder.runId;
        this.stages = Utils.copyList(builder.stages);
        this.status = builder.status;
        this.usage = builder.usage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunTimelineView}.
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
        builder.build_ = build_;
        builder.createdAt = createdAt;
        builder.finishedAt = finishedAt;
        builder.lastActivityAt = lastActivityAt;
        builder.limits = limits;
        builder.previewReadyAt = previewReadyAt;
        builder.runId = runId;
        builder.stages = Utils.mutableList(stages);
        builder.status = status;
        builder.usage = usage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunTimelineBuild> build_() {
        return build_.asOptional();
    }

    /**
     * "Build it" (or the instruction): the run was queued.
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
     * The latest moment anything happened in the run's session or a subagent's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastActivityAt() {
        return lastActivityAt.asOptional();
    }

    /**
     * The {@code limits} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunLimitsView> limits() {
        return limits.asOptional();
    }

    /**
     * When the Preview of the Change was up on that Build; absent while it is not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> previewReadyAt() {
        return previewReadyAt.asOptional();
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
     * Each change of status or stage, the oldest first.
     *
     * @return the value, never null
     */
    public List<RunStageEntry> stages() {
        return Utils.required(stages, "stages");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public YggRunStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code usage} property.
     *
     * @return the value, never null
     */
    public RunUsage usage() {
        return Utils.required(usage, "usage");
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
        RunTimelineView that = (RunTimelineView) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(lastActivityAt, that.lastActivityAt)
                && Objects.equals(limits, that.limits)
                && Objects.equals(previewReadyAt, that.previewReadyAt)
                && Objects.equals(runId, that.runId)
                && Objects.equals(stages, that.stages)
                && Objects.equals(status, that.status)
                && Objects.equals(usage, that.usage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                build_,
                createdAt,
                finishedAt,
                lastActivityAt,
                limits,
                previewReadyAt,
                runId,
                stages,
                status,
                usage,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RunTimelineView{"
                + "build_="
                + build_
                + ", createdAt="
                + createdAt
                + ", finishedAt="
                + finishedAt
                + ", lastActivityAt="
                + lastActivityAt
                + ", limits="
                + limits
                + ", previewReadyAt="
                + previewReadyAt
                + ", runId="
                + runId
                + ", stages="
                + stages
                + ", status="
                + status
                + ", usage="
                + usage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunTimelineView}. */
    public static final class Builder {
        private JsonField<RunTimelineBuild> build_ = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private JsonField<OffsetDateTime> lastActivityAt = JsonField.missing();
        private JsonField<RunLimitsView> limits = JsonField.missing();
        private JsonField<OffsetDateTime> previewReadyAt = JsonField.missing();
        private UUID runId;
        private List<RunStageEntry> stages;
        private YggRunStatus status;
        private RunUsage usage;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build} property.
         *
         * @param build_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder build_(RunTimelineBuild build_) {
            this.build_ = JsonField.ofNullable(build_);
            return this;
        }

        /**
         * "Build it" (or the instruction): the run was queued.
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
         * The latest moment anything happened in the run's session or a subagent's.
         *
         * @param lastActivityAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastActivityAt(OffsetDateTime lastActivityAt) {
            this.lastActivityAt = JsonField.ofNullable(lastActivityAt);
            return this;
        }

        /**
         * The {@code limits} property.
         *
         * @param limits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limits(RunLimitsView limits) {
            this.limits = JsonField.ofNullable(limits);
            return this;
        }

        /**
         * When the Preview of the Change was up on that Build; absent while it is not.
         *
         * @param previewReadyAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previewReadyAt(OffsetDateTime previewReadyAt) {
            this.previewReadyAt = JsonField.ofNullable(previewReadyAt);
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
         * Each change of status or stage, the oldest first.
         *
         * @param stages the value
         * @return this builder
         */
        public Builder stages(List<RunStageEntry> stages) {
            this.stages = Utils.mutableList(stages);
            return this;
        }

        /**
         * Adds an item to {@code stages}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStagesItem(RunStageEntry item) {
            if (this.stages == null) {
                this.stages = new ArrayList<>();
            }
            this.stages.add(item);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(YggRunStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code usage} property.
         *
         * @param usage the value
         * @return this builder
         */
        public Builder usage(RunUsage usage) {
            this.usage = usage;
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
         * The {@code RunTimelineView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunTimelineView build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(runId, "run_id");
            Utils.checkRequired(stages, "stages");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(usage, "usage");
            return new RunTimelineView(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunTimelineView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunTimelineView fromJson(String json) {
        return Utils.parse(json, RunTimelineView.class);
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
