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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpServerCall {
    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("call_id")
    private UUID callId;

    @JsonProperty("caller")
    private McpCaller caller;

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<McpCallReason> reason = JsonField.missing();

    @JsonProperty("repeated")
    private Integer repeated;

    @JsonProperty("state")
    private McpCallState state;

    @JsonProperty("tool")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tool = JsonField.missing();

    @JsonProperty("upstream_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> upstreamStatus = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerCall() {}

    private McpServerCall(Builder builder) {
        this.at = builder.at;
        this.callId = builder.callId;
        this.caller = builder.caller;
        this.durationMs = builder.durationMs;
        this.reason = builder.reason;
        this.repeated = builder.repeated;
        this.state = builder.state;
        this.tool = builder.tool;
        this.upstreamStatus = builder.upstreamStatus;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerCall}.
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
        builder.at = at;
        builder.callId = callId;
        builder.caller = caller;
        builder.durationMs = durationMs;
        builder.reason = reason;
        builder.repeated = repeated;
        builder.state = state;
        builder.tool = tool;
        builder.upstreamStatus = upstreamStatus;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code call_id} property.
     *
     * @return the value, never null
     */
    public UUID callId() {
        return Utils.required(callId, "call_id");
    }

    /**
     * The {@code caller} property.
     *
     * @return the value, never null
     */
    public McpCaller caller() {
        return Utils.required(caller, "caller");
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
     * The {@code reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<McpCallReason> reason() {
        return reason.asOptional();
    }

    /**
     * Identical refusals this line stands for; 1 otherwise.
     *
     * @return the value, never null
     */
    public Integer repeated() {
        return Utils.required(repeated, "repeated");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public McpCallState state() {
        return Utils.required(state, "state");
    }

    /**
     * As the caller wrote it: on a refused call it may name no tool that exists.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tool() {
        return tool.asOptional();
    }

    /**
     * HTTP status of the server's answer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> upstreamStatus() {
        return upstreamStatus.asOptional();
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
        McpServerCall that = (McpServerCall) o;
        return Objects.equals(at, that.at)
                && Objects.equals(callId, that.callId)
                && Objects.equals(caller, that.caller)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(reason, that.reason)
                && Objects.equals(repeated, that.repeated)
                && Objects.equals(state, that.state)
                && Objects.equals(tool, that.tool)
                && Objects.equals(upstreamStatus, that.upstreamStatus)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                at,
                callId,
                caller,
                durationMs,
                reason,
                repeated,
                state,
                tool,
                upstreamStatus,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerCall{"
                + "at="
                + at
                + ", callId="
                + callId
                + ", caller="
                + caller
                + ", durationMs="
                + durationMs
                + ", reason="
                + reason
                + ", repeated="
                + repeated
                + ", state="
                + state
                + ", tool="
                + tool
                + ", upstreamStatus="
                + upstreamStatus
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerCall}. */
    public static final class Builder {
        private OffsetDateTime at;
        private UUID callId;
        private McpCaller caller;
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<McpCallReason> reason = JsonField.missing();
        private Integer repeated;
        private McpCallState state;
        private JsonField<String> tool = JsonField.missing();
        private JsonField<Integer> upstreamStatus = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code call_id} property.
         *
         * @param callId the value
         * @return this builder
         */
        public Builder callId(UUID callId) {
            this.callId = callId;
            return this;
        }

        /**
         * The {@code caller} property.
         *
         * @param caller the value
         * @return this builder
         */
        public Builder caller(McpCaller caller) {
            this.caller = caller;
            return this;
        }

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
         * The {@code reason} property.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(McpCallReason reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * Identical refusals this line stands for; 1 otherwise.
         *
         * @param repeated the value
         * @return this builder
         */
        public Builder repeated(Integer repeated) {
            this.repeated = repeated;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(McpCallState state) {
            this.state = state;
            return this;
        }

        /**
         * As the caller wrote it: on a refused call it may name no tool that exists.
         *
         * @param tool the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = JsonField.ofNullable(tool);
            return this;
        }

        /**
         * HTTP status of the server's answer.
         *
         * @param upstreamStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder upstreamStatus(Integer upstreamStatus) {
            this.upstreamStatus = JsonField.ofNullable(upstreamStatus);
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
         * The {@code McpServerCall}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerCall build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(callId, "call_id");
            Utils.checkRequired(caller, "caller");
            Utils.checkRequired(repeated, "repeated");
            Utils.checkRequired(state, "state");
            return new McpServerCall(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerCall}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerCall fromJson(String json) {
        return Utils.parse(json, McpServerCall.class);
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
