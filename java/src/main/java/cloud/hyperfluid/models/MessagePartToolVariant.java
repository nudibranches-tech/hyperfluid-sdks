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
 * A tool invocation: read / edit / write / bash / grep / glob / list / ...
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessagePartToolVariant {
    @JsonProperty("call_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> callId = JsonField.missing();

    @JsonProperty("command_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commandId = JsonField.missing();

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("exit_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> exitCode = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("input")
    private Map<String, Object> input;

    @JsonProperty("kind")
    private String kind = "tool";

    @JsonProperty("output")
    private String output;

    @JsonProperty("shell_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> shellId = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> startedAt = JsonField.missing();

    @JsonProperty("status")
    private String status;

    @JsonProperty("subagent_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subagentId = JsonField.missing();

    @JsonProperty("summary")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> summary = JsonField.missing();

    @JsonProperty("title")
    private String title;

    @JsonProperty("tool")
    private String tool;

    @JsonProperty("tool_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> toolKind = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessagePartToolVariant() {}

    private MessagePartToolVariant(Builder builder) {
        this.callId = builder.callId;
        this.commandId = builder.commandId;
        this.durationMs = builder.durationMs;
        this.exitCode = builder.exitCode;
        this.id = builder.id;
        this.input = Utils.copyMap(builder.input);
        this.kind = builder.kind;
        this.output = builder.output;
        this.shellId = builder.shellId;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.subagentId = builder.subagentId;
        this.summary = builder.summary;
        this.title = builder.title;
        this.tool = builder.tool;
        this.toolKind = builder.toolKind;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessagePartToolVariant}.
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
        builder.callId = callId;
        builder.commandId = commandId;
        builder.durationMs = durationMs;
        builder.exitCode = exitCode;
        builder.id = id;
        builder.input = Utils.mutableMap(input);
        builder.kind = kind;
        builder.output = output;
        builder.shellId = shellId;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.subagentId = subagentId;
        builder.summary = summary;
        builder.title = title;
        builder.tool = tool;
        builder.toolKind = toolKind;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * opencode tool-call id (<code>call_...</code>, <code>part.callID</code>). Lets a pending
     * interactive request (e.g. the <code>question</code> tool) be matched back to the message part
     * it came from, so the UI can render the prompt inline in the thread.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> callId() {
        return callId.asOptional();
    }

    /**
     * The background command a shell call started, or was moved to while the agent waited for it.
     * Such a call runs until the command ends.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commandId() {
        return commandId.asOptional();
    }

    /**
     * How long it took, in milliseconds; absent while it runs and on engines that do not say.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * The exit code of a shell command, once it ended.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> exitCode() {
        return exitCode.asOptional();
    }

    /**
     * Id of the part (<code>prt_...</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * Tool input args, verbatim (e.g. <code>{ "filePath": "src/main.ts" }</code>).
     *
     * @return the value, never null
     */
    public Map<String, Object> input() {
        return Utils.required(input, "input");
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
     * Tool output text, truncated to keep payloads sane.
     *
     * @return the value, never null
     */
    public String output() {
        return Utils.required(output, "output");
    }

    /**
     * The command the agent waits for, on a shell call that runs in the foreground: what it has
     * printed so far is read by that id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> shellId() {
        return shellId.asOptional();
    }

    /**
     * When a sub-agent or a background command was launched (RFC 3339); absent on other calls.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> startedAt() {
        return startedAt.asOptional();
    }

    /**
     * pending | running | completed | error, or <code>cancelled</code> for a sub-agent or a
     * background command stopped before it ended.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * The agent session a sub-agent works in: its own conversation is read by that id. Such a call
     * runs until the sub-agent reports back.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subagentId() {
        return subagentId.asOptional();
    }

    /**
     * One line saying what the call does (the command, the file, the pattern), for a row's label.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> summary() {
        return summary.asOptional();
    }

    /**
     * Human title opencode renders (e.g. "Read README.md").
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * Tool name (e.g. "read", "edit", "bash").
     *
     * @return the value, never null
     */
    public String tool() {
        return Utils.required(tool, "tool");
    }

    /**
     * What the tool does, whatever the engine names it: <code>shell</code>, <code>read</code>,
     * <code>edit</code>, <code>write</code>, <code>grep</code>, <code>glob</code>, <code>fetch
     * </code>, <code>search</code>, <code>subagent</code>, <code>question</code>, <code>skill
     * </code>, <code>execute</code> or <code>other</code>. Absent on engines that do not say; the
     * UI then reads <code>tool</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> toolKind() {
        return toolKind.asOptional();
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
        MessagePartToolVariant that = (MessagePartToolVariant) o;
        return Objects.equals(callId, that.callId)
                && Objects.equals(commandId, that.commandId)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(exitCode, that.exitCode)
                && Objects.equals(id, that.id)
                && Objects.equals(input, that.input)
                && Objects.equals(kind, that.kind)
                && Objects.equals(output, that.output)
                && Objects.equals(shellId, that.shellId)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(subagentId, that.subagentId)
                && Objects.equals(summary, that.summary)
                && Objects.equals(title, that.title)
                && Objects.equals(tool, that.tool)
                && Objects.equals(toolKind, that.toolKind)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                callId,
                commandId,
                durationMs,
                exitCode,
                id,
                input,
                kind,
                output,
                shellId,
                startedAt,
                status,
                subagentId,
                summary,
                title,
                tool,
                toolKind,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MessagePartToolVariant{"
                + "callId="
                + callId
                + ", commandId="
                + commandId
                + ", durationMs="
                + durationMs
                + ", exitCode="
                + exitCode
                + ", id="
                + id
                + ", input="
                + input
                + ", kind="
                + kind
                + ", output="
                + output
                + ", shellId="
                + shellId
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", subagentId="
                + subagentId
                + ", summary="
                + summary
                + ", title="
                + title
                + ", tool="
                + tool
                + ", toolKind="
                + toolKind
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessagePartToolVariant}. */
    public static final class Builder {
        private JsonField<String> callId = JsonField.missing();
        private JsonField<String> commandId = JsonField.missing();
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<Long> exitCode = JsonField.missing();
        private JsonField<String> id = JsonField.missing();
        private Map<String, Object> input;
        private String kind = "tool";
        private String output;
        private JsonField<String> shellId = JsonField.missing();
        private JsonField<String> startedAt = JsonField.missing();
        private String status;
        private JsonField<String> subagentId = JsonField.missing();
        private JsonField<String> summary = JsonField.missing();
        private String title;
        private String tool;
        private JsonField<String> toolKind = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * opencode tool-call id (<code>call_...</code>, <code>part.callID</code>). Lets a pending
         * interactive request (e.g. the <code>question</code> tool) be matched back to the message
         * part it came from, so the UI can render the prompt inline in the thread.
         *
         * @param callId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder callId(String callId) {
            this.callId = JsonField.ofNullable(callId);
            return this;
        }

        /**
         * The background command a shell call started, or was moved to while the agent waited for
         * it. Such a call runs until the command ends.
         *
         * @param commandId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commandId(String commandId) {
            this.commandId = JsonField.ofNullable(commandId);
            return this;
        }

        /**
         * How long it took, in milliseconds; absent while it runs and on engines that do not say.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * The exit code of a shell command, once it ended.
         *
         * @param exitCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exitCode(Long exitCode) {
            this.exitCode = JsonField.ofNullable(exitCode);
            return this;
        }

        /**
         * Id of the part (<code>prt_...</code>).
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * Tool input args, verbatim (e.g. <code>{ "filePath": "src/main.ts" }</code>).
         *
         * @param input the value
         * @return this builder
         */
        public Builder input(Map<String, Object> input) {
            this.input = Utils.mutableMap(input);
            return this;
        }

        /**
         * Puts an entry in {@code input}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putInputItem(String key, Object item) {
            if (this.input == null) {
                this.input = new LinkedHashMap<>();
            }
            this.input.put(key, item);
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
         * Tool output text, truncated to keep payloads sane.
         *
         * @param output the value
         * @return this builder
         */
        public Builder output(String output) {
            this.output = output;
            return this;
        }

        /**
         * The command the agent waits for, on a shell call that runs in the foreground: what it has
         * printed so far is read by that id.
         *
         * @param shellId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder shellId(String shellId) {
            this.shellId = JsonField.ofNullable(shellId);
            return this;
        }

        /**
         * When a sub-agent or a background command was launched (RFC 3339); absent on other calls.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
            return this;
        }

        /**
         * pending | running | completed | error, or <code>cancelled</code> for a sub-agent or a
         * background command stopped before it ended.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * The agent session a sub-agent works in: its own conversation is read by that id. Such a
         * call runs until the sub-agent reports back.
         *
         * @param subagentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subagentId(String subagentId) {
            this.subagentId = JsonField.ofNullable(subagentId);
            return this;
        }

        /**
         * One line saying what the call does (the command, the file, the pattern), for a row's
         * label.
         *
         * @param summary the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = JsonField.ofNullable(summary);
            return this;
        }

        /**
         * Human title opencode renders (e.g. "Read README.md").
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * Tool name (e.g. "read", "edit", "bash").
         *
         * @param tool the value
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = tool;
            return this;
        }

        /**
         * What the tool does, whatever the engine names it: <code>shell</code>, <code>read</code>,
         * <code>edit</code>, <code>write</code>, <code>grep</code>, <code>glob</code>, <code>fetch
         * </code>, <code>search</code>, <code>subagent</code>, <code>question</code>, <code>skill
         * </code>, <code>execute</code> or <code>other</code>. Absent on engines that do not say;
         * the UI then reads <code>tool</code>.
         *
         * @param toolKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder toolKind(String toolKind) {
            this.toolKind = JsonField.ofNullable(toolKind);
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
         * The {@code MessagePartToolVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessagePartToolVariant build() {
            Utils.checkRequired(input, "input");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(output, "output");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(tool, "tool");
            return new MessagePartToolVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessagePartToolVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessagePartToolVariant fromJson(String json) {
        return Utils.parse(json, MessagePartToolVariant.class);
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
