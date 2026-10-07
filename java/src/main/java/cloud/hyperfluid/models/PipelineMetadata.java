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
 * Pipeline metadata configuration (common to all pipeline types)
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PipelineMetadata {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("max_duration_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxDurationMinutes = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("organization_slug")
    private String organizationSlug;

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("trigger_immediate_run")
    private Boolean triggerImmediateRun;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineMetadata() {}

    private PipelineMetadata(Builder builder) {
        this.enabled = builder.enabled;
        this.harborId = builder.harborId;
        this.maxDurationMinutes = builder.maxDurationMinutes;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.organizationSlug = builder.organizationSlug;
        this.schedule = builder.schedule;
        this.triggerImmediateRun = builder.triggerImmediateRun;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineMetadata}.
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
        builder.enabled = enabled;
        builder.harborId = harborId;
        builder.maxDurationMinutes = maxDurationMinutes;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.organizationSlug = organizationSlug;
        builder.schedule = schedule;
        builder.triggerImmediateRun = triggerImmediateRun;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the pipeline is enabled. A disabled pipeline is created suspended and runs nothing
     * until it is resumed.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> enabled() {
        return Optional.ofNullable(enabled);
    }

    /**
     * The harbor the pipeline belongs to; the pipeline runs in that harbor's namespace.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * Wall-clock budget for one run, in minutes (1..=1440).
     *
     * <p>Omit it — the default — to let the run's budget follow its own cadence: three times the
     * schedule's interval, clamped into 15 minutes ..= 6 hours. Set it for the run that genuinely
     * needs longer than its cadence suggests, such as a bulk ingest on a tight polling schedule.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxDurationMinutes() {
        return maxDurationMinutes.asOptional();
    }

    /**
     * Pipeline name
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Organization ID
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * Organization slug (used for Keycloak realm)
     *
     * @return the value, never null
     */
    public String organizationSlug() {
        return Utils.required(organizationSlug, "organization_slug");
    }

    /**
     * Cron expression (5-field) or "one_off" for a one-time run.
     *
     * <p>Omit it to get the pipeline type's own default cadence — every ten minutes for most, every
     * six hours for the context enricher — which is the value each of them used to apply. Send
     * <code>"one_off"</code> explicitly to ask for a single run.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
    }

    /**
     * When true, spawn an immediate Job in addition to the CronJob on creation. Only meaningful for
     * scheduled (non-one_off), enabled pipelines.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> triggerImmediateRun() {
        return Optional.ofNullable(triggerImmediateRun);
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
        PipelineMetadata that = (PipelineMetadata) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(maxDurationMinutes, that.maxDurationMinutes)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(organizationSlug, that.organizationSlug)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(triggerImmediateRun, that.triggerImmediateRun)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                enabled,
                harborId,
                maxDurationMinutes,
                name,
                organizationId,
                organizationSlug,
                schedule,
                triggerImmediateRun,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineMetadata{"
                + "enabled="
                + enabled
                + ", harborId="
                + harborId
                + ", maxDurationMinutes="
                + maxDurationMinutes
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", organizationSlug="
                + organizationSlug
                + ", schedule="
                + schedule
                + ", triggerImmediateRun="
                + triggerImmediateRun
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelineMetadata}. */
    public static final class Builder {
        private Boolean enabled;
        private UUID harborId;
        private JsonField<Integer> maxDurationMinutes = JsonField.missing();
        private String name;
        private UUID organizationId;
        private String organizationSlug;
        private JsonField<String> schedule = JsonField.missing();
        private Boolean triggerImmediateRun;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the pipeline is enabled. A disabled pipeline is created suspended and runs
         * nothing until it is resumed.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The harbor the pipeline belongs to; the pipeline runs in that harbor's namespace.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * Wall-clock budget for one run, in minutes (1..=1440).
         *
         * <p>Omit it — the default — to let the run's budget follow its own cadence: three times
         * the schedule's interval, clamped into 15 minutes ..= 6 hours. Set it for the run that
         * genuinely needs longer than its cadence suggests, such as a bulk ingest on a tight
         * polling schedule.
         *
         * @param maxDurationMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxDurationMinutes(Integer maxDurationMinutes) {
            this.maxDurationMinutes = JsonField.ofNullable(maxDurationMinutes);
            return this;
        }

        /**
         * Pipeline name
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Organization ID
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * Organization slug (used for Keycloak realm)
         *
         * @param organizationSlug the value
         * @return this builder
         */
        public Builder organizationSlug(String organizationSlug) {
            this.organizationSlug = organizationSlug;
            return this;
        }

        /**
         * Cron expression (5-field) or "one_off" for a one-time run.
         *
         * <p>Omit it to get the pipeline type's own default cadence — every ten minutes for most,
         * every six hours for the context enricher — which is the value each of them used to apply.
         * Send <code>"one_off"</code> explicitly to ask for a single run.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
            return this;
        }

        /**
         * When true, spawn an immediate Job in addition to the CronJob on creation. Only meaningful
         * for scheduled (non-one_off), enabled pipelines.
         *
         * @param triggerImmediateRun the value
         * @return this builder
         */
        public Builder triggerImmediateRun(Boolean triggerImmediateRun) {
            this.triggerImmediateRun = triggerImmediateRun;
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
         * The {@code PipelineMetadata}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineMetadata build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(organizationSlug, "organization_slug");
            return new PipelineMetadata(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineMetadata}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineMetadata fromJson(String json) {
        return Utils.parse(json, PipelineMetadata.class);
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
