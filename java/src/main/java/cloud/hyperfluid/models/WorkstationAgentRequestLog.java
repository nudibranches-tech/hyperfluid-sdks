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
 * Audit payload for a request made of the agent inside a dev workstation.
 *
 * <p>The prompt is stored verbatim. Unlike terminal input there is no echo to correlate and no
 * password prompt to protect against: this text was typed into a chat box and sent to a third-party
 * model, so recording it discloses nothing to the organization that the model provider was not
 * already given.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationAgentRequestLog {
    @JsonProperty("agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> agent = JsonField.missing();

    @JsonProperty("attachment_count")
    private Integer attachmentCount;

    @JsonProperty("content")
    private String content;

    @JsonProperty("content_truncated")
    private Boolean contentTruncated;

    @JsonProperty("kind")
    private AgentRequestKind kind;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("session_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sessionId = JsonField.missing();

    @JsonProperty("workstation_id")
    private UUID workstationId;

    @JsonProperty("workstation_name")
    private String workstationName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationAgentRequestLog() {}

    private WorkstationAgentRequestLog(Builder builder) {
        this.agent = builder.agent;
        this.attachmentCount = builder.attachmentCount;
        this.content = builder.content;
        this.contentTruncated = builder.contentTruncated;
        this.kind = builder.kind;
        this.model = builder.model;
        this.resourceId = builder.resourceId;
        this.sessionId = builder.sessionId;
        this.workstationId = builder.workstationId;
        this.workstationName = builder.workstationName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationAgentRequestLog}.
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
        builder.agent = agent;
        builder.attachmentCount = attachmentCount;
        builder.content = content;
        builder.contentTruncated = contentTruncated;
        builder.kind = kind;
        builder.model = model;
        builder.resourceId = resourceId;
        builder.sessionId = sessionId;
        builder.workstationId = workstationId;
        builder.workstationName = workstationName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * opencode agent/mode the turn ran under (<code>build</code>, <code>plan</code>…).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> agent() {
        return agent.asOptional();
    }

    /**
     * Images attached to the turn. The count is audit signal; the bytes are never recorded, since a
     * screenshot store is not what was asked for and would dwarf everything else in the table.
     *
     * @return the value, never null
     */
    public Integer attachmentCount() {
        return Utils.required(attachmentCount, "attachment_count");
    }

    /**
     * What the user asked, truncated to [<code>MAX_RECORDED_PROMPT_CHARS</code>].
     *
     * @return the value, never null
     */
    public String content() {
        return Utils.required(content, "content");
    }

    /**
     * The {@code content_truncated} property.
     *
     * @return the value, never null
     */
    public Boolean contentTruncated() {
        return Utils.required(contentTruncated, "content_truncated");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public AgentRequestKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * <code>providerID/modelID</code> the turn was sent to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * Also <code>resource_id</code>, so the audit-log API's existing <code>
     * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches these rows.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * opencode session the turn belongs to. <code>None</code> for a request that is not
     * session-scoped.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sessionId() {
        return sessionId.asOptional();
    }

    /**
     * The {@code workstation_id} property.
     *
     * @return the value, never null
     */
    public UUID workstationId() {
        return Utils.required(workstationId, "workstation_id");
    }

    /**
     * The {@code workstation_name} property.
     *
     * @return the value, never null
     */
    public String workstationName() {
        return Utils.required(workstationName, "workstation_name");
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
        WorkstationAgentRequestLog that = (WorkstationAgentRequestLog) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(attachmentCount, that.attachmentCount)
                && Objects.equals(content, that.content)
                && Objects.equals(contentTruncated, that.contentTruncated)
                && Objects.equals(kind, that.kind)
                && Objects.equals(model, that.model)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(workstationId, that.workstationId)
                && Objects.equals(workstationName, that.workstationName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agent,
                attachmentCount,
                content,
                contentTruncated,
                kind,
                model,
                resourceId,
                sessionId,
                workstationId,
                workstationName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationAgentRequestLog{"
                + "agent="
                + agent
                + ", attachmentCount="
                + attachmentCount
                + ", content="
                + content
                + ", contentTruncated="
                + contentTruncated
                + ", kind="
                + kind
                + ", model="
                + model
                + ", resourceId="
                + resourceId
                + ", sessionId="
                + sessionId
                + ", workstationId="
                + workstationId
                + ", workstationName="
                + workstationName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationAgentRequestLog}. */
    public static final class Builder {
        private JsonField<String> agent = JsonField.missing();
        private Integer attachmentCount;
        private String content;
        private Boolean contentTruncated;
        private AgentRequestKind kind;
        private JsonField<String> model = JsonField.missing();
        private String resourceId;
        private JsonField<String> sessionId = JsonField.missing();
        private UUID workstationId;
        private String workstationName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * opencode agent/mode the turn ran under (<code>build</code>, <code>plan</code>…).
         *
         * @param agent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agent(String agent) {
            this.agent = JsonField.ofNullable(agent);
            return this;
        }

        /**
         * Images attached to the turn. The count is audit signal; the bytes are never recorded,
         * since a screenshot store is not what was asked for and would dwarf everything else in the
         * table.
         *
         * @param attachmentCount the value
         * @return this builder
         */
        public Builder attachmentCount(Integer attachmentCount) {
            this.attachmentCount = attachmentCount;
            return this;
        }

        /**
         * What the user asked, truncated to [<code>MAX_RECORDED_PROMPT_CHARS</code>].
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * The {@code content_truncated} property.
         *
         * @param contentTruncated the value
         * @return this builder
         */
        public Builder contentTruncated(Boolean contentTruncated) {
            this.contentTruncated = contentTruncated;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(AgentRequestKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <code>providerID/modelID</code> the turn was sent to.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * Also <code>resource_id</code>, so the audit-log API's existing <code>
         * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches these rows.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * opencode session the turn belongs to. <code>None</code> for a request that is not
         * session-scoped.
         *
         * @param sessionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = JsonField.ofNullable(sessionId);
            return this;
        }

        /**
         * The {@code workstation_id} property.
         *
         * @param workstationId the value
         * @return this builder
         */
        public Builder workstationId(UUID workstationId) {
            this.workstationId = workstationId;
            return this;
        }

        /**
         * The {@code workstation_name} property.
         *
         * @param workstationName the value
         * @return this builder
         */
        public Builder workstationName(String workstationName) {
            this.workstationName = workstationName;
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
         * The {@code WorkstationAgentRequestLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationAgentRequestLog build() {
            Utils.checkRequired(attachmentCount, "attachment_count");
            Utils.checkRequired(content, "content");
            Utils.checkRequired(contentTruncated, "content_truncated");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(workstationId, "workstation_id");
            Utils.checkRequired(workstationName, "workstation_name");
            return new WorkstationAgentRequestLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationAgentRequestLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationAgentRequestLog fromJson(String json) {
        return Utils.parse(json, WorkstationAgentRequestLog.class);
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
