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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogInvestigationEventStepStartedVariant {
    @JsonProperty("call")
    private String call;

    @JsonProperty("kind")
    private String kind = "step_started";

    @JsonProperty("purpose")
    private String purpose;

    @JsonProperty("step")
    private Integer step;

    @JsonProperty("tool")
    private ToolName tool;

    @JsonProperty("turn")
    private Integer turn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationEventStepStartedVariant() {}

    private LogInvestigationEventStepStartedVariant(Builder builder) {
        this.call = builder.call;
        this.kind = builder.kind;
        this.purpose = builder.purpose;
        this.step = builder.step;
        this.tool = builder.tool;
        this.turn = builder.turn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationEventStepStartedVariant}.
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
        builder.call = call;
        builder.kind = kind;
        builder.purpose = purpose;
        builder.step = step;
        builder.tool = tool;
        builder.turn = turn;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Rendered by the server from the typed arguments, for example <code>
     * search_logs("timed out", 1h)</code>.
     *
     * @return the value, never null
     */
    public String call() {
        return Utils.required(call, "call");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Model-written, at most 120 characters, plain text.
     *
     * @return the value, never null
     */
    public String purpose() {
        return Utils.required(purpose, "purpose");
    }

    /**
     * The {@code step} property.
     *
     * @return the value, never null
     */
    public Integer step() {
        return Utils.required(step, "step");
    }

    /**
     * The {@code tool} property.
     *
     * @return the value, never null
     */
    public ToolName tool() {
        return Utils.required(tool, "tool");
    }

    /**
     * The {@code turn} property.
     *
     * @return the value, never null
     */
    public Integer turn() {
        return Utils.required(turn, "turn");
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
        LogInvestigationEventStepStartedVariant that = (LogInvestigationEventStepStartedVariant) o;
        return Objects.equals(call, that.call)
                && Objects.equals(kind, that.kind)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(step, that.step)
                && Objects.equals(tool, that.tool)
                && Objects.equals(turn, that.turn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(call, kind, purpose, step, tool, turn, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationEventStepStartedVariant{"
                + "call="
                + call
                + ", kind="
                + kind
                + ", purpose="
                + purpose
                + ", step="
                + step
                + ", tool="
                + tool
                + ", turn="
                + turn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationEventStepStartedVariant}. */
    public static final class Builder {
        private String call;
        private String kind = "step_started";
        private String purpose;
        private Integer step;
        private ToolName tool;
        private Integer turn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Rendered by the server from the typed arguments, for example <code>
         * search_logs("timed out", 1h)</code>.
         *
         * @param call the value
         * @return this builder
         */
        public Builder call(String call) {
            this.call = call;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Model-written, at most 120 characters, plain text.
         *
         * @param purpose the value
         * @return this builder
         */
        public Builder purpose(String purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * The {@code step} property.
         *
         * @param step the value
         * @return this builder
         */
        public Builder step(Integer step) {
            this.step = step;
            return this;
        }

        /**
         * The {@code tool} property.
         *
         * @param tool the value
         * @return this builder
         */
        public Builder tool(ToolName tool) {
            this.tool = tool;
            return this;
        }

        /**
         * The {@code turn} property.
         *
         * @param turn the value
         * @return this builder
         */
        public Builder turn(Integer turn) {
            this.turn = turn;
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
         * The {@code LogInvestigationEventStepStartedVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationEventStepStartedVariant build() {
            Utils.checkRequired(call, "call");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(purpose, "purpose");
            Utils.checkRequired(step, "step");
            Utils.checkRequired(tool, "tool");
            Utils.checkRequired(turn, "turn");
            return new LogInvestigationEventStepStartedVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationEventStepStartedVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationEventStepStartedVariant fromJson(String json) {
        return Utils.parse(json, LogInvestigationEventStepStartedVariant.class);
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
