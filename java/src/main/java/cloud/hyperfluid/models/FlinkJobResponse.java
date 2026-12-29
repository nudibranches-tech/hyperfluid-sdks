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

/**
 * The deployment's current job: the live one, else the most recently changed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkJobResponse {
    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("end_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> endTime = JsonField.missing();

    @JsonProperty("job_id")
    private String jobId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("start_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startTime = JsonField.missing();

    @JsonProperty("state")
    private String state;

    @JsonProperty("tasks")
    private FlinkJobTasksDto tasks;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkJobResponse() {}

    private FlinkJobResponse(Builder builder) {
        this.durationMs = builder.durationMs;
        this.endTime = builder.endTime;
        this.jobId = builder.jobId;
        this.name = builder.name;
        this.startTime = builder.startTime;
        this.state = builder.state;
        this.tasks = builder.tasks;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkJobResponse}.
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
        builder.durationMs = durationMs;
        builder.endTime = endTime;
        builder.jobId = jobId;
        builder.name = name;
        builder.startTime = startTime;
        builder.state = state;
        builder.tasks = tasks;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code duration_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * The {@code end_time} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> endTime() {
        return endTime.asOptional();
    }

    /**
     * The {@code job_id} property.
     *
     * @return the value, never null
     */
    public String jobId() {
        return Utils.required(jobId, "job_id");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code start_time} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> startTime() {
        return startTime.asOptional();
    }

    /**
     * The Flink job status (<code>RUNNING</code>, <code>FAILED</code>, ...), or <code>UNKNOWN
     * </code>.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code tasks} property.
     *
     * @return the value, never null
     */
    public FlinkJobTasksDto tasks() {
        return Utils.required(tasks, "tasks");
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
        FlinkJobResponse that = (FlinkJobResponse) o;
        return Objects.equals(durationMs, that.durationMs)
                && Objects.equals(endTime, that.endTime)
                && Objects.equals(jobId, that.jobId)
                && Objects.equals(name, that.name)
                && Objects.equals(startTime, that.startTime)
                && Objects.equals(state, that.state)
                && Objects.equals(tasks, that.tasks)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                durationMs, endTime, jobId, name, startTime, state, tasks, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkJobResponse{"
                + "durationMs="
                + durationMs
                + ", endTime="
                + endTime
                + ", jobId="
                + jobId
                + ", name="
                + name
                + ", startTime="
                + startTime
                + ", state="
                + state
                + ", tasks="
                + tasks
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkJobResponse}. */
    public static final class Builder {
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<OffsetDateTime> endTime = JsonField.missing();
        private String jobId;
        private String name;
        private JsonField<OffsetDateTime> startTime = JsonField.missing();
        private String state;
        private FlinkJobTasksDto tasks;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code duration_ms} property.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * The {@code end_time} property.
         *
         * @param endTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endTime(OffsetDateTime endTime) {
            this.endTime = JsonField.ofNullable(endTime);
            return this;
        }

        /**
         * The {@code job_id} property.
         *
         * @param jobId the value
         * @return this builder
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code start_time} property.
         *
         * @param startTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startTime(OffsetDateTime startTime) {
            this.startTime = JsonField.ofNullable(startTime);
            return this;
        }

        /**
         * The Flink job status (<code>RUNNING</code>, <code>FAILED</code>, ...), or <code>UNKNOWN
         * </code>.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code tasks} property.
         *
         * @param tasks the value
         * @return this builder
         */
        public Builder tasks(FlinkJobTasksDto tasks) {
            this.tasks = tasks;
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
         * The {@code FlinkJobResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkJobResponse build() {
            Utils.checkRequired(jobId, "job_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(tasks, "tasks");
            return new FlinkJobResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkJobResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkJobResponse fromJson(String json) {
        return Utils.parse(json, FlinkJobResponse.class);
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
