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
 * GC schedule and last-run status for a harbor's registry.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GcStatusResponse {
    @JsonProperty("last_gc_result")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastGcResult = JsonField.missing();

    @JsonProperty("last_gc_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastGcTime = JsonField.missing();

    @JsonProperty("schedule")
    private String schedule;

    @JsonProperty("suspended")
    private Boolean suspended;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GcStatusResponse() {}

    private GcStatusResponse(Builder builder) {
        this.lastGcResult = builder.lastGcResult;
        this.lastGcTime = builder.lastGcTime;
        this.schedule = builder.schedule;
        this.suspended = builder.suspended;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GcStatusResponse}.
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
        builder.lastGcResult = lastGcResult;
        builder.lastGcTime = lastGcTime;
        builder.schedule = schedule;
        builder.suspended = suspended;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Result of the most-recent GC job: <code>"WaitingForBackup"</code>, <code>"WaitingForReadOnly"
     * </code>, <code>"Running"</code>, <code>"Succeeded"</code>, or <code>"Failed"</code>. <code>
     * null</code> until the first GC run is recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastGcResult() {
        return lastGcResult.asOptional();
    }

    /**
     * RFC3339 timestamp of the most-recent GC job's completion (or creation time if still running).
     * <code>null</code> until the first GC run completes.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastGcTime() {
        return lastGcTime.asOptional();
    }

    /**
     * Active cron schedule (5-field). Falls back to <code>"0 3 * * *"</code> when not set on the
     * spec — matches the platform default.
     *
     * @return the value, never null
     */
    public String schedule() {
        return Utils.required(schedule, "schedule");
    }

    /**
     * Whether the daily GC CronJob is suspended. <code>false</code> when not set on the spec.
     *
     * @return the value, never null
     */
    public Boolean suspended() {
        return Utils.required(suspended, "suspended");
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
        GcStatusResponse that = (GcStatusResponse) o;
        return Objects.equals(lastGcResult, that.lastGcResult)
                && Objects.equals(lastGcTime, that.lastGcTime)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(suspended, that.suspended)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lastGcResult, lastGcTime, schedule, suspended, additionalProperties);
    }

    @Override
    public String toString() {
        return "GcStatusResponse{"
                + "lastGcResult="
                + lastGcResult
                + ", lastGcTime="
                + lastGcTime
                + ", schedule="
                + schedule
                + ", suspended="
                + suspended
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GcStatusResponse}. */
    public static final class Builder {
        private JsonField<String> lastGcResult = JsonField.missing();
        private JsonField<String> lastGcTime = JsonField.missing();
        private String schedule;
        private Boolean suspended;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Result of the most-recent GC job: <code>"WaitingForBackup"</code>, <code>
         * "WaitingForReadOnly"</code>, <code>"Running"</code>, <code>"Succeeded"</code>, or <code>
         * "Failed"</code>. <code>null</code> until the first GC run is recorded.
         *
         * @param lastGcResult the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastGcResult(String lastGcResult) {
            this.lastGcResult = JsonField.ofNullable(lastGcResult);
            return this;
        }

        /**
         * RFC3339 timestamp of the most-recent GC job's completion (or creation time if still
         * running). <code>null</code> until the first GC run completes.
         *
         * @param lastGcTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastGcTime(String lastGcTime) {
            this.lastGcTime = JsonField.ofNullable(lastGcTime);
            return this;
        }

        /**
         * Active cron schedule (5-field). Falls back to <code>"0 3 * * *"</code> when not set on
         * the spec — matches the platform default.
         *
         * @param schedule the value
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * Whether the daily GC CronJob is suspended. <code>false</code> when not set on the spec.
         *
         * @param suspended the value
         * @return this builder
         */
        public Builder suspended(Boolean suspended) {
            this.suspended = suspended;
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
         * The {@code GcStatusResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GcStatusResponse build() {
            Utils.checkRequired(schedule, "schedule");
            Utils.checkRequired(suspended, "suspended");
            return new GcStatusResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code GcStatusResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GcStatusResponse fromJson(String json) {
        return Utils.parse(json, GcStatusResponse.class);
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
