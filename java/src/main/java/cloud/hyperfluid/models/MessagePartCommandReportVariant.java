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
 * How a background command ended.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessagePartCommandReportVariant {
    @JsonProperty("command")
    private String command;

    @JsonProperty("command_id")
    private String commandId;

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("exit_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> exitCode = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "command_report";

    @JsonProperty("output")
    private String output;

    @JsonProperty("status")
    private String status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessagePartCommandReportVariant() {}

    private MessagePartCommandReportVariant(Builder builder) {
        this.command = builder.command;
        this.commandId = builder.commandId;
        this.durationMs = builder.durationMs;
        this.exitCode = builder.exitCode;
        this.id = builder.id;
        this.kind = builder.kind;
        this.output = builder.output;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessagePartCommandReportVariant}.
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
        builder.command = command;
        builder.commandId = commandId;
        builder.durationMs = durationMs;
        builder.exitCode = exitCode;
        builder.id = id;
        builder.kind = kind;
        builder.output = output;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code command} property.
     *
     * @return the value, never null
     */
    public String command() {
        return Utils.required(command, "command");
    }

    /**
     * The <code>command_id</code> of the call that started it.
     *
     * @return the value, never null
     */
    public String commandId() {
        return Utils.required(commandId, "command_id");
    }

    /**
     * How long it ran, in milliseconds.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * Its exit code; absent when it did not end by itself.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> exitCode() {
        return exitCode.asOptional();
    }

    /**
     * Id of the engine's message.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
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
     * What it printed, truncated like a tool's output.
     *
     * @return the value, never null
     */
    public String output() {
        return Utils.required(output, "output");
    }

    /**
     * completed | error | cancelled
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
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
        MessagePartCommandReportVariant that = (MessagePartCommandReportVariant) o;
        return Objects.equals(command, that.command)
                && Objects.equals(commandId, that.commandId)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(exitCode, that.exitCode)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(output, that.output)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                command,
                commandId,
                durationMs,
                exitCode,
                id,
                kind,
                output,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MessagePartCommandReportVariant{"
                + "command="
                + command
                + ", commandId="
                + commandId
                + ", durationMs="
                + durationMs
                + ", exitCode="
                + exitCode
                + ", id="
                + id
                + ", kind="
                + kind
                + ", output="
                + output
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessagePartCommandReportVariant}. */
    public static final class Builder {
        private String command;
        private String commandId;
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<Long> exitCode = JsonField.missing();
        private JsonField<String> id = JsonField.missing();
        private String kind = "command_report";
        private String output;
        private String status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code command} property.
         *
         * @param command the value
         * @return this builder
         */
        public Builder command(String command) {
            this.command = command;
            return this;
        }

        /**
         * The <code>command_id</code> of the call that started it.
         *
         * @param commandId the value
         * @return this builder
         */
        public Builder commandId(String commandId) {
            this.commandId = commandId;
            return this;
        }

        /**
         * How long it ran, in milliseconds.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * Its exit code; absent when it did not end by itself.
         *
         * @param exitCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exitCode(Long exitCode) {
            this.exitCode = JsonField.ofNullable(exitCode);
            return this;
        }

        /**
         * Id of the engine's message.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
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
         * What it printed, truncated like a tool's output.
         *
         * @param output the value
         * @return this builder
         */
        public Builder output(String output) {
            this.output = output;
            return this;
        }

        /**
         * completed | error | cancelled
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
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
         * The {@code MessagePartCommandReportVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessagePartCommandReportVariant build() {
            Utils.checkRequired(command, "command");
            Utils.checkRequired(commandId, "command_id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(output, "output");
            Utils.checkRequired(status, "status");
            return new MessagePartCommandReportVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessagePartCommandReportVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessagePartCommandReportVariant fromJson(String json) {
        return Utils.parse(json, MessagePartCommandReportVariant.class);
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
