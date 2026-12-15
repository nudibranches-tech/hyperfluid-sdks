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
 * A session row for the chat session rail. <code>title</code> is whatever opencode stored at create
 * time — for our sessions that is the agent preset name (e.g. "Code Helper"), so the rail reads as
 * a list of named conversations instead of opaque ids.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SessionSummary {
    @JsonProperty("busy")
    private Boolean busy;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("directory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> directory = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("parent_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> parentId = JsonField.missing();

    @JsonProperty("title")
    private String title;

    @JsonProperty("workspace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SessionWorkspace> workspace = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SessionSummary() {}

    private SessionSummary(Builder builder) {
        this.busy = builder.busy;
        this.createdAt = builder.createdAt;
        this.directory = builder.directory;
        this.id = builder.id;
        this.parentId = builder.parentId;
        this.title = builder.title;
        this.workspace = builder.workspace;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SessionSummary}.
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
        builder.busy = busy;
        builder.createdAt = createdAt;
        builder.directory = directory;
        builder.id = id;
        builder.parentId = parentId;
        builder.title = title;
        builder.workspace = workspace;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * opencode works on the session now (<code>GET /session/status</code>): the rail keeps the list
     * fresh while one does, so a session started meanwhile outside this chat appears. Absent when
     * idle, or when opencode's status could not be read.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> busy() {
        return Optional.ofNullable(busy);
    }

    /**
     * ISO-8601 created timestamp from opencode's <code>time.created</code> (epoch ms).
     *
     * @return the value, never null
     */
    public String createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code directory} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> directory() {
        return directory.asOptional();
    }

    /**
     * Opencode session id (<code>ses_...</code>).
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Parent session id when this is a <code>task</code> sub-agent's child session (opencode's
     * <code>parentID</code>). Lets the frontend scope prompts to a session's family and keep child
     * sessions out of the rail.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> parentId() {
        return parentId.asOptional();
    }

    /**
     * Human title set at create time; empty if opencode had none.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code workspace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SessionWorkspace> workspace() {
        return workspace.asOptional();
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
        SessionSummary that = (SessionSummary) o;
        return Objects.equals(busy, that.busy)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(directory, that.directory)
                && Objects.equals(id, that.id)
                && Objects.equals(parentId, that.parentId)
                && Objects.equals(title, that.title)
                && Objects.equals(workspace, that.workspace)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                busy, createdAt, directory, id, parentId, title, workspace, additionalProperties);
    }

    @Override
    public String toString() {
        return "SessionSummary{"
                + "busy="
                + busy
                + ", createdAt="
                + createdAt
                + ", directory="
                + directory
                + ", id="
                + id
                + ", parentId="
                + parentId
                + ", title="
                + title
                + ", workspace="
                + workspace
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SessionSummary}. */
    public static final class Builder {
        private Boolean busy;
        private String createdAt;
        private JsonField<String> directory = JsonField.missing();
        private String id;
        private JsonField<String> parentId = JsonField.missing();
        private String title;
        private JsonField<SessionWorkspace> workspace = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * opencode works on the session now (<code>GET /session/status</code>): the rail keeps the
         * list fresh while one does, so a session started meanwhile outside this chat appears.
         * Absent when idle, or when opencode's status could not be read.
         *
         * @param busy the value
         * @return this builder
         */
        public Builder busy(Boolean busy) {
            this.busy = busy;
            return this;
        }

        /**
         * ISO-8601 created timestamp from opencode's <code>time.created</code> (epoch ms).
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code directory} property.
         *
         * @param directory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder directory(String directory) {
            this.directory = JsonField.ofNullable(directory);
            return this;
        }

        /**
         * Opencode session id (<code>ses_...</code>).
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Parent session id when this is a <code>task</code> sub-agent's child session (opencode's
         * <code>parentID</code>). Lets the frontend scope prompts to a session's family and keep
         * child sessions out of the rail.
         *
         * @param parentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parentId(String parentId) {
            this.parentId = JsonField.ofNullable(parentId);
            return this;
        }

        /**
         * Human title set at create time; empty if opencode had none.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code workspace} property.
         *
         * @param workspace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workspace(SessionWorkspace workspace) {
            this.workspace = JsonField.ofNullable(workspace);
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
         * The {@code SessionSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SessionSummary build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(title, "title");
            return new SessionSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code SessionSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SessionSummary fromJson(String json) {
        return Utils.parse(json, SessionSummary.class);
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
