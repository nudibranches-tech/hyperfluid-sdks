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
 * Runs the app's container to completion on a schedule, instead of serving traffic. Setting it
 * makes the app a CronJob: it must listen on no port, not be exposed to the internet, and have
 * neither autoscaling, custom domains, a health check nor metrics.
 *
 * <p>Every field but <code>schedule</code> is optional and, when left out, takes the platform
 * default at reconcile time (<code>Forbid</code>, 1 retry, no deadline, not suspended).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CronJobInput {
    @JsonProperty("active_deadline_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> activeDeadlineSeconds = JsonField.missing();

    @JsonProperty("backoff_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> backoffLimit = JsonField.missing();

    @JsonProperty("concurrency_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CronConcurrencyPolicy> concurrencyPolicy = JsonField.missing();

    @JsonProperty("schedule")
    private String schedule;

    @JsonProperty("suspend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> suspend = JsonField.missing();

    @JsonProperty("time_zone")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> timeZone = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CronJobInput() {}

    private CronJobInput(Builder builder) {
        this.activeDeadlineSeconds = builder.activeDeadlineSeconds;
        this.backoffLimit = builder.backoffLimit;
        this.concurrencyPolicy = builder.concurrencyPolicy;
        this.schedule = builder.schedule;
        this.suspend = builder.suspend;
        this.timeZone = builder.timeZone;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CronJobInput}.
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
        builder.backoffLimit = backoffLimit;
        builder.concurrencyPolicy = concurrencyPolicy;
        builder.schedule = schedule;
        builder.suspend = suspend;
        builder.timeZone = timeZone;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Seconds a run may last before it is stopped and counts as failed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> activeDeadlineSeconds() {
        return activeDeadlineSeconds.asOptional();
    }

    /**
     * Times a failed run is retried before it counts as failed (at most 100).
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
     * Cron expression with five fields (minute hour day-of-month month day-of-week, numeric or
     * <code>MON</code>/<code>JAN</code> names), or <code>&#64;hourly</code>, <code>&#64;daily
     * </code>, <code>&#64;weekly</code>, <code>&#64;monthly</code>, <code>&#64;yearly</code>,
     * <code>&#64;every &lt;duration&gt;</code>. Read in <code>time_zone</code>, UTC when that is
     * absent.
     *
     * @return the value, never null
     */
    public String schedule() {
        return Utils.required(schedule, "schedule");
    }

    /**
     * When true no new run starts; a run already going finishes. The app being stopped (<code>
     * enabled: false</code>) suspends it too.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> suspend() {
        return suspend.asOptional();
    }

    /**
     * IANA time zone the schedule is read in (e.g. <code>Europe/Paris</code>).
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
        CronJobInput that = (CronJobInput) o;
        return Objects.equals(activeDeadlineSeconds, that.activeDeadlineSeconds)
                && Objects.equals(backoffLimit, that.backoffLimit)
                && Objects.equals(concurrencyPolicy, that.concurrencyPolicy)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(suspend, that.suspend)
                && Objects.equals(timeZone, that.timeZone)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeDeadlineSeconds,
                backoffLimit,
                concurrencyPolicy,
                schedule,
                suspend,
                timeZone,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CronJobInput{"
                + "activeDeadlineSeconds="
                + activeDeadlineSeconds
                + ", backoffLimit="
                + backoffLimit
                + ", concurrencyPolicy="
                + concurrencyPolicy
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

    /** Builds {@link CronJobInput}. */
    public static final class Builder {
        private JsonField<Integer> activeDeadlineSeconds = JsonField.missing();
        private JsonField<Integer> backoffLimit = JsonField.missing();
        private JsonField<CronConcurrencyPolicy> concurrencyPolicy = JsonField.missing();
        private String schedule;
        private JsonField<Boolean> suspend = JsonField.missing();
        private JsonField<String> timeZone = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Seconds a run may last before it is stopped and counts as failed.
         *
         * @param activeDeadlineSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activeDeadlineSeconds(Integer activeDeadlineSeconds) {
            this.activeDeadlineSeconds = JsonField.ofNullable(activeDeadlineSeconds);
            return this;
        }

        /**
         * Times a failed run is retried before it counts as failed (at most 100).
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
         * Cron expression with five fields (minute hour day-of-month month day-of-week, numeric or
         * <code>MON</code>/<code>JAN</code> names), or <code>&#64;hourly</code>, <code>&#64;daily
         * </code>, <code>&#64;weekly</code>, <code>&#64;monthly</code>, <code>&#64;yearly</code>,
         * <code>&#64;every &lt;duration&gt;</code>. Read in <code>time_zone</code>, UTC when that
         * is absent.
         *
         * @param schedule the value
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * When true no new run starts; a run already going finishes. The app being stopped (<code>
         * enabled: false</code>) suspends it too.
         *
         * @param suspend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder suspend(Boolean suspend) {
            this.suspend = JsonField.ofNullable(suspend);
            return this;
        }

        /**
         * IANA time zone the schedule is read in (e.g. <code>Europe/Paris</code>).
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
         * The {@code CronJobInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CronJobInput build() {
            Utils.checkRequired(schedule, "schedule");
            return new CronJobInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code CronJobInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CronJobInput fromJson(String json) {
        return Utils.parse(json, CronJobInput.class);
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
