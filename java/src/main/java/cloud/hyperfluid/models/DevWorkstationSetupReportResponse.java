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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DevWorkstationSetupReportResponse {
    @JsonProperty("exit_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> exitCode = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> finishedAt = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("outcome")
    private SetupOutcome outcome;

    @JsonProperty("output_truncated")
    private Boolean outputTruncated;

    @JsonProperty("script_output")
    private List<String> scriptOutput;

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> startedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DevWorkstationSetupReportResponse() {}

    private DevWorkstationSetupReportResponse(Builder builder) {
        this.exitCode = builder.exitCode;
        this.finishedAt = builder.finishedAt;
        this.message = builder.message;
        this.outcome = builder.outcome;
        this.outputTruncated = builder.outputTruncated;
        this.scriptOutput = Utils.copyList(builder.scriptOutput);
        this.startedAt = builder.startedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DevWorkstationSetupReportResponse}.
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
        builder.outcome = outcome;
        builder.outputTruncated = outputTruncated;
        builder.scriptOutput = Utils.mutableList(scriptOutput);
        builder.startedAt = startedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Exit code parsed from the failure marker, when the run failed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> exitCode() {
        return exitCode.asOptional();
    }

    /**
     * RFC3339 timestamp of the run's completion/failure marker.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> finishedAt() {
        return finishedAt.asOptional();
    }

    /**
     * The raw marker line the verdict was derived from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public SetupOutcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The {@code output_truncated} property.
     *
     * @return the value, never null
     */
    public Boolean outputTruncated() {
        return Utils.required(outputTruncated, "output_truncated");
    }

    /**
     * The script's own output for the reported run, oldest first, with the log prefix stripped.
     * Capped; <code>output_truncated</code> says whether lines were dropped.
     *
     * @return the value, never null
     */
    public List<String> scriptOutput() {
        return Utils.required(scriptOutput, "script_output");
    }

    /**
     * RFC3339 timestamp of the run's start marker.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> startedAt() {
        return startedAt.asOptional();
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
        DevWorkstationSetupReportResponse that = (DevWorkstationSetupReportResponse) o;
        return Objects.equals(exitCode, that.exitCode)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(message, that.message)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(outputTruncated, that.outputTruncated)
                && Objects.equals(scriptOutput, that.scriptOutput)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                exitCode,
                finishedAt,
                message,
                outcome,
                outputTruncated,
                scriptOutput,
                startedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DevWorkstationSetupReportResponse{"
                + "exitCode="
                + exitCode
                + ", finishedAt="
                + finishedAt
                + ", message="
                + message
                + ", outcome="
                + outcome
                + ", outputTruncated="
                + outputTruncated
                + ", scriptOutput="
                + scriptOutput
                + ", startedAt="
                + startedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DevWorkstationSetupReportResponse}. */
    public static final class Builder {
        private JsonField<Integer> exitCode = JsonField.missing();
        private JsonField<String> finishedAt = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private SetupOutcome outcome;
        private Boolean outputTruncated;
        private List<String> scriptOutput;
        private JsonField<String> startedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Exit code parsed from the failure marker, when the run failed.
         *
         * @param exitCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exitCode(Integer exitCode) {
            this.exitCode = JsonField.ofNullable(exitCode);
            return this;
        }

        /**
         * RFC3339 timestamp of the run's completion/failure marker.
         *
         * @param finishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedAt(String finishedAt) {
            this.finishedAt = JsonField.ofNullable(finishedAt);
            return this;
        }

        /**
         * The raw marker line the verdict was derived from.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(SetupOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code output_truncated} property.
         *
         * @param outputTruncated the value
         * @return this builder
         */
        public Builder outputTruncated(Boolean outputTruncated) {
            this.outputTruncated = outputTruncated;
            return this;
        }

        /**
         * The script's own output for the reported run, oldest first, with the log prefix stripped.
         * Capped; <code>output_truncated</code> says whether lines were dropped.
         *
         * @param scriptOutput the value
         * @return this builder
         */
        public Builder scriptOutput(List<String> scriptOutput) {
            this.scriptOutput = Utils.mutableList(scriptOutput);
            return this;
        }

        /**
         * Adds an item to {@code script_output}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScriptOutputItem(String item) {
            if (this.scriptOutput == null) {
                this.scriptOutput = new ArrayList<>();
            }
            this.scriptOutput.add(item);
            return this;
        }

        /**
         * RFC3339 timestamp of the run's start marker.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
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
         * The {@code DevWorkstationSetupReportResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DevWorkstationSetupReportResponse build() {
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(outputTruncated, "output_truncated");
            Utils.checkRequired(scriptOutput, "script_output");
            return new DevWorkstationSetupReportResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DevWorkstationSetupReportResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DevWorkstationSetupReportResponse fromJson(String json) {
        return Utils.parse(json, DevWorkstationSetupReportResponse.class);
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
