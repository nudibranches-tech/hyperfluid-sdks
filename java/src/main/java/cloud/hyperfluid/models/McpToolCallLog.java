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
import java.util.UUID;

/**
 * An agent called a tool on the organization's MCP server.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpToolCallLog {
    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("arguments")
    private Map<String, Object> arguments;

    @JsonProperty("client")
    private String client;

    @JsonProperty("detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> detail = JsonField.missing();

    @JsonProperty("duration_ms")
    private Long durationMs;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("outcome")
    private McpToolCallOutcome outcome;

    @JsonProperty("request_id")
    private String requestId;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> status = JsonField.missing();

    @JsonProperty("tool")
    private String tool;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpToolCallLog() {}

    private McpToolCallLog(Builder builder) {
        this.actor = builder.actor;
        this.arguments = Utils.copyMap(builder.arguments);
        this.client = builder.client;
        this.detail = builder.detail;
        this.durationMs = builder.durationMs;
        this.organizationId = builder.organizationId;
        this.outcome = builder.outcome;
        this.requestId = builder.requestId;
        this.resourceId = builder.resourceId;
        this.status = builder.status;
        this.tool = builder.tool;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpToolCallLog}.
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
        builder.actor = actor;
        builder.arguments = Utils.mutableMap(arguments);
        builder.client = client;
        builder.detail = detail;
        builder.durationMs = durationMs;
        builder.organizationId = organizationId;
        builder.outcome = outcome;
        builder.requestId = requestId;
        builder.resourceId = resourceId;
        builder.status = status;
        builder.tool = tool;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The signed-in user's Keycloak subject.
     *
     * @return the value, never null
     */
    public UUID actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The tool's arguments, redacted.
     *
     * @return the value, never null
     */
    public Map<String, Object> arguments() {
        return Utils.required(arguments, "arguments");
    }

    /**
     * The agent's OAuth client (<code>hf-mcp</code>, <code>hf-mcp-hosted</code>).
     *
     * @return the value, never null
     */
    public String client() {
        return Utils.required(client, "client");
    }

    /**
     * A short reason when the outcome is not <code>succeeded</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> detail() {
        return detail.asOptional();
    }

    /**
     * The {@code duration_ms} property.
     *
     * @return the value, never null
     */
    public Long durationMs() {
        return Utils.required(durationMs, "duration_ms");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public McpToolCallOutcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The {@code request_id} property.
     *
     * @return the value, never null
     */
    public String requestId() {
        return Utils.required(requestId, "request_id");
    }

    /**
     * <code>&lt;organization id&gt;/&lt;tool&gt;</code>.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The HTTP status the operation answered with, when it was reached.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> status() {
        return status.asOptional();
    }

    /**
     * The {@code tool} property.
     *
     * @return the value, never null
     */
    public String tool() {
        return Utils.required(tool, "tool");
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
        McpToolCallLog that = (McpToolCallLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(arguments, that.arguments)
                && Objects.equals(client, that.client)
                && Objects.equals(detail, that.detail)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(status, that.status)
                && Objects.equals(tool, that.tool)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                arguments,
                client,
                detail,
                durationMs,
                organizationId,
                outcome,
                requestId,
                resourceId,
                status,
                tool,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpToolCallLog{"
                + "actor="
                + actor
                + ", arguments="
                + arguments
                + ", client="
                + client
                + ", detail="
                + detail
                + ", durationMs="
                + durationMs
                + ", organizationId="
                + organizationId
                + ", outcome="
                + outcome
                + ", requestId="
                + requestId
                + ", resourceId="
                + resourceId
                + ", status="
                + status
                + ", tool="
                + tool
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpToolCallLog}. */
    public static final class Builder {
        private UUID actor;
        private Map<String, Object> arguments;
        private String client;
        private JsonField<String> detail = JsonField.missing();
        private Long durationMs;
        private UUID organizationId;
        private McpToolCallOutcome outcome;
        private String requestId;
        private String resourceId;
        private JsonField<Integer> status = JsonField.missing();
        private String tool;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The signed-in user's Keycloak subject.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The tool's arguments, redacted.
         *
         * @param arguments the value
         * @return this builder
         */
        public Builder arguments(Map<String, Object> arguments) {
            this.arguments = Utils.mutableMap(arguments);
            return this;
        }

        /**
         * Puts an entry in {@code arguments}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putArgumentsItem(String key, Object item) {
            if (this.arguments == null) {
                this.arguments = new LinkedHashMap<>();
            }
            this.arguments.put(key, item);
            return this;
        }

        /**
         * The agent's OAuth client (<code>hf-mcp</code>, <code>hf-mcp-hosted</code>).
         *
         * @param client the value
         * @return this builder
         */
        public Builder client(String client) {
            this.client = client;
            return this;
        }

        /**
         * A short reason when the outcome is not <code>succeeded</code>.
         *
         * @param detail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = JsonField.ofNullable(detail);
            return this;
        }

        /**
         * The {@code duration_ms} property.
         *
         * @param durationMs the value
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(McpToolCallOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code request_id} property.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <code>&lt;organization id&gt;/&lt;tool&gt;</code>.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The HTTP status the operation answered with, when it was reached.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(Integer status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * The {@code tool} property.
         *
         * @param tool the value
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = tool;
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
         * The {@code McpToolCallLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpToolCallLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(arguments, "arguments");
            Utils.checkRequired(client, "client");
            Utils.checkRequired(durationMs, "duration_ms");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(tool, "tool");
            return new McpToolCallLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpToolCallLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpToolCallLog fromJson(String json) {
        return Utils.parse(json, McpToolCallLog.class);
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
