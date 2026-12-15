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
 * The schedule of a CronJob app, as declared, with what the CronJob reports. An absent tunable
 * means the platform default applies.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CronJobResponse {
    @JsonProperty("active_deadline_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> activeDeadlineSeconds = JsonField.missing();

    @JsonProperty("active_jobs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> activeJobs = JsonField.missing();

    @JsonProperty("backoff_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> backoffLimit = JsonField.missing();

    @JsonProperty("concurrency_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CronConcurrencyPolicy> concurrencyPolicy = JsonField.missing();

    @JsonProperty("last_schedule_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastScheduleTime = JsonField.missing();

    @JsonProperty("last_successful_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastSuccessfulTime = JsonField.missing();

    @JsonProperty("schedule")
    private String schedule;

    @JsonProperty("suspend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> suspend = JsonField.missing();

    @JsonProperty("time_zone")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> timeZone = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CronJobResponse() {}

    private CronJobResponse(Builder builder) {
        this.activeDeadlineSeconds = builder.activeDeadlineSeconds;
        this.activeJobs = builder.activeJobs;
        this.backoffLimit = builder.backoffLimit;
        this.concurrencyPolicy = builder.concurrencyPolicy;
        this.lastScheduleTime = builder.lastScheduleTime;
        this.lastSuccessfulTime = builder.lastSuccessfulTime;
        this.schedule = builder.schedule;
        this.suspend = builder.suspend;
        this.timeZone = builder.timeZone;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CronJobResponse}.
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
        builder.activeDeadlineSeconds = activeDeadlineSeconds;
        builder.activeJobs = activeJobs;
        builder.backoffLimit = backoffLimit;
        builder.concurrencyPolicy = concurrencyPolicy;
        builder.lastScheduleTime = lastScheduleTime;
        builder.lastSuccessfulTime = lastSuccessfulTime;
        builder.schedule = schedule;
        builder.suspend = suspend;
        builder.timeZone = timeZone;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code active_deadline_seconds} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> activeDeadlineSeconds() {
        return activeDeadlineSeconds.asOptional();
    }

    /**
     * Runs going right now. Absent until the operator has read the CronJob.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> activeJobs() {
        return activeJobs.asOptional();
    }

    /**
     * The {@code backoff_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> backoffLimit() {
        return backoffLimit.asOptional();
    }

    /**
     * The {@code concurrency_policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CronConcurrencyPolicy> concurrencyPolicy() {
        return concurrencyPolicy.asOptional();
    }

    /**
     * RFC 3339 time the CronJob last started a run. Absent before the first run.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastScheduleTime() {
        return lastScheduleTime.asOptional();
    }

    /**
     * RFC 3339 time a run last completed successfully. Absent until one has.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastSuccessfulTime() {
        return lastSuccessfulTime.asOptional();
    }

    /**
     * The {@code schedule} property.
     *
     * @return the value, never null
     */
    public String schedule() {
        return Utils.required(schedule, "schedule");
    }

    /**
     * The {@code suspend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> suspend() {
        return suspend.asOptional();
    }

    /**
     * The {@code time_zone} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> timeZone() {
        return timeZone.asOptional();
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
        CronJobResponse that = (CronJobResponse) o;
        return Objects.equals(activeDeadlineSeconds, that.activeDeadlineSeconds)
                && Objects.equals(activeJobs, that.activeJobs)
                && Objects.equals(backoffLimit, that.backoffLimit)
                && Objects.equals(concurrencyPolicy, that.concurrencyPolicy)
                && Objects.equals(lastScheduleTime, that.lastScheduleTime)
                && Objects.equals(lastSuccessfulTime, that.lastSuccessfulTime)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(suspend, that.suspend)
                && Objects.equals(timeZone, that.timeZone)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeDeadlineSeconds,
                activeJobs,
                backoffLimit,
                concurrencyPolicy,
                lastScheduleTime,
                lastSuccessfulTime,
                schedule,
                suspend,
                timeZone,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CronJobResponse{"
                + "activeDeadlineSeconds="
                + activeDeadlineSeconds
                + ", activeJobs="
                + activeJobs
                + ", backoffLimit="
                + backoffLimit
                + ", concurrencyPolicy="
                + concurrencyPolicy
                + ", lastScheduleTime="
                + lastScheduleTime
                + ", lastSuccessfulTime="
                + lastSuccessfulTime
                + ", schedule="
                + schedule
                + ", suspend="
                + suspend
                + ", timeZone="
                + timeZone
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CronJobResponse}. */
    public static final class Builder {
        private JsonField<Integer> activeDeadlineSeconds = JsonField.missing();
        private JsonField<Integer> activeJobs = JsonField.missing();
        private JsonField<Integer> backoffLimit = JsonField.missing();
        private JsonField<CronConcurrencyPolicy> concurrencyPolicy = JsonField.missing();
        private JsonField<String> lastScheduleTime = JsonField.missing();
        private JsonField<String> lastSuccessfulTime = JsonField.missing();
        private String schedule;
        private JsonField<Boolean> suspend = JsonField.missing();
        private JsonField<String> timeZone = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code active_deadline_seconds} property.
         *
         * @param activeDeadlineSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activeDeadlineSeconds(Integer activeDeadlineSeconds) {
            this.activeDeadlineSeconds = JsonField.ofNullable(activeDeadlineSeconds);
            return this;
        }

        /**
         * Runs going right now. Absent until the operator has read the CronJob.
         *
         * @param activeJobs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activeJobs(Integer activeJobs) {
            this.activeJobs = JsonField.ofNullable(activeJobs);
            return this;
        }

        /**
         * The {@code backoff_limit} property.
         *
         * @param backoffLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backoffLimit(Integer backoffLimit) {
            this.backoffLimit = JsonField.ofNullable(backoffLimit);
            return this;
        }

        /**
         * The {@code concurrency_policy} property.
         *
         * @param concurrencyPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder concurrencyPolicy(CronConcurrencyPolicy concurrencyPolicy) {
            this.concurrencyPolicy = JsonField.ofNullable(concurrencyPolicy);
            return this;
        }

        /**
         * RFC 3339 time the CronJob last started a run. Absent before the first run.
         *
         * @param lastScheduleTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastScheduleTime(String lastScheduleTime) {
            this.lastScheduleTime = JsonField.ofNullable(lastScheduleTime);
            return this;
        }

        /**
         * RFC 3339 time a run last completed successfully. Absent until one has.
         *
         * @param lastSuccessfulTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSuccessfulTime(String lastSuccessfulTime) {
            this.lastSuccessfulTime = JsonField.ofNullable(lastSuccessfulTime);
            return this;
        }

        /**
         * The {@code schedule} property.
         *
         * @param schedule the value
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * The {@code suspend} property.
         *
         * @param suspend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder suspend(Boolean suspend) {
            this.suspend = JsonField.ofNullable(suspend);
            return this;
        }

        /**
         * The {@code time_zone} property.
         *
         * @param timeZone the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder timeZone(String timeZone) {
            this.timeZone = JsonField.ofNullable(timeZone);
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
         * The {@code CronJobResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CronJobResponse build() {
            Utils.checkRequired(schedule, "schedule");
            return new CronJobResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CronJobResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CronJobResponse fromJson(String json) {
        return Utils.parse(json, CronJobResponse.class);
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
