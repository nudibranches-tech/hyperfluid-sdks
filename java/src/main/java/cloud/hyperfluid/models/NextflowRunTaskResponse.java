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
 * One task pod of a <code>NextflowRun</code> - a pod <code>nf-k8s</code> created for one process
 * invocation, labelled with the run (ADR-0050 §3).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowRunTaskResponse {
    @JsonProperty("exit_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> exitCode = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("node")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> node = JsonField.missing();

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("process")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> process = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("task_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> taskName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowRunTaskResponse() {}

    private NextflowRunTaskResponse(Builder builder) {
        this.exitCode = builder.exitCode;
        this.finishedAt = builder.finishedAt;
        this.message = builder.message;
        this.name = builder.name;
        this.node = builder.node;
        this.phase = builder.phase;
        this.process = builder.process;
        this.reason = builder.reason;
        this.startedAt = builder.startedAt;
        this.taskName = builder.taskName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowRunTaskResponse}.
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
        builder.exitCode = exitCode;
        builder.finishedAt = finishedAt;
        builder.message = message;
        builder.name = name;
        builder.node = node;
        builder.phase = phase;
        builder.process = process;
        builder.reason = reason;
        builder.startedAt = startedAt;
        builder.taskName = taskName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Exit status of the task's container, once it has terminated.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> exitCode() {
        return exitCode.asOptional();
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
     * Termination message, same fallback as <code>reason</code> (for <code>Unschedulable</code>,
     * the scheduler's own message), capped at [<code>MAX_TASK_MESSAGE_BYTES</code>].
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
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
     * The {@code node} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> node() {
        return node.asOptional();
    }

    /**
     * Pod phase, or <code>Terminating</code> while a deletion is pending.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * <code>nextflow.io/processName</code>, when the pod carries it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> process() {
        return process.asOptional();
    }

    /**
     * Brief termination reason (<code>OOMKilled</code>, <code>Error</code>, …) from the container's
     * own terminated state, or - when the container never ran at all - from the pod's own status (
     * <code>DeadlineExceeded</code>, <code>Evicted</code>). A Pending pod the scheduler cannot
     * place reports <code>Unschedulable</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> startedAt() {
        return startedAt.asOptional();
    }

    /**
     * <code>nextflow.io/taskName</code>, when the pod carries it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> taskName() {
        return taskName.asOptional();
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
        NextflowRunTaskResponse that = (NextflowRunTaskResponse) o;
        return Objects.equals(exitCode, that.exitCode)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(node, that.node)
                && Objects.equals(phase, that.phase)
                && Objects.equals(process, that.process)
                && Objects.equals(reason, that.reason)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(taskName, that.taskName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                exitCode,
                finishedAt,
                message,
                name,
                node,
                phase,
                process,
                reason,
                startedAt,
                taskName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowRunTaskResponse{"
                + "exitCode="
                + exitCode
                + ", finishedAt="
                + finishedAt
                + ", message="
                + message
                + ", name="
                + name
                + ", node="
                + node
                + ", phase="
                + phase
                + ", process="
                + process
                + ", reason="
                + reason
                + ", startedAt="
                + startedAt
                + ", taskName="
                + taskName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowRunTaskResponse}. */
    public static final class Builder {
        private JsonField<Integer> exitCode = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String name;
        private JsonField<String> node = JsonField.missing();
        private String phase;
        private JsonField<String> process = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private JsonField<String> taskName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Exit status of the task's container, once it has terminated.
         *
         * @param exitCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exitCode(Integer exitCode) {
            this.exitCode = JsonField.ofNullable(exitCode);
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
         * Termination message, same fallback as <code>reason</code> (for <code>Unschedulable</code>
         * , the scheduler's own message), capped at [<code>MAX_TASK_MESSAGE_BYTES</code>].
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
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
         * The {@code node} property.
         *
         * @param node the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder node(String node) {
            this.node = JsonField.ofNullable(node);
            return this;
        }

        /**
         * Pod phase, or <code>Terminating</code> while a deletion is pending.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * <code>nextflow.io/processName</code>, when the pod carries it.
         *
         * @param process the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder process(String process) {
            this.process = JsonField.ofNullable(process);
            return this;
        }

        /**
         * Brief termination reason (<code>OOMKilled</code>, <code>Error</code>, …) from the
         * container's own terminated state, or - when the container never ran at all - from the
         * pod's own status (<code>DeadlineExceeded</code>, <code>Evicted</code>). A Pending pod the
         * scheduler cannot place reports <code>Unschedulable</code>.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
            return this;
        }

        /**
         * <code>nextflow.io/taskName</code>, when the pod carries it.
         *
         * @param taskName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskName(String taskName) {
            this.taskName = JsonField.ofNullable(taskName);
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
         * The {@code NextflowRunTaskResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowRunTaskResponse build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(phase, "phase");
            return new NextflowRunTaskResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowRunTaskResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowRunTaskResponse fromJson(String json) {
        return Utils.parse(json, NextflowRunTaskResponse.class);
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
