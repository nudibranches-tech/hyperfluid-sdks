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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * One opencode permission request that is CURRENTLY pending (awaiting a user decision), normalized
 * into the same <code>{ id, sessionId, action, resources }</code> shape the frontend already
 * derives from the live <code>permission.asked</code> event stream. The list endpoint returns ALL
 * pending requests across ALL sessions of the workstation (parent + <code>task</code> sub-agents)
 * so the browser can reconcile prompts it never saw on the socket (reconnect, connection gap) and
 * so a prompt is never lost.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PendingPermission {
    @JsonProperty("action")
    private String action;

    @JsonProperty("id")
    private String id;

    @JsonProperty("resources")
    private List<String> resources;

    @JsonProperty("session_id")
    private String sessionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PendingPermission() {}

    private PendingPermission(Builder builder) {
        this.action = builder.action;
        this.id = builder.id;
        this.resources = Utils.copyList(builder.resources);
        this.sessionId = builder.sessionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PendingPermission}.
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
        builder.action = action;
        builder.id = id;
        builder.resources = Utils.mutableList(resources);
        builder.sessionId = sessionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The permission being requested (e.g. <code>bash</code>, <code>external_directory</code>).
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * Opencode permission request id (<code>per_...</code>); reply via the existing <code>
     * .../permissions/{rid}/reply</code> route.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Human-readable subjects of the request: the request's <code>patterns</code> when present,
     * else the single command / filepath from <code>metadata</code>, else empty.
     *
     * @return the value, never null
     */
    public List<String> resources() {
        return Utils.required(resources, "resources");
    }

    /**
     * Opencode session id (<code>ses_...</code>) the request belongs to — parent or a <code>task
     * </code> sub-agent's child session.
     *
     * @return the value, never null
     */
    public String sessionId() {
        return Utils.required(sessionId, "session_id");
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
        PendingPermission that = (PendingPermission) o;
        return Objects.equals(action, that.action)
                && Objects.equals(id, that.id)
                && Objects.equals(resources, that.resources)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, id, resources, sessionId, additionalProperties);
    }

    @Override
    public String toString() {
        return "PendingPermission{"
                + "action="
                + action
                + ", id="
                + id
                + ", resources="
                + resources
                + ", sessionId="
                + sessionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PendingPermission}. */
    public static final class Builder {
        private String action;
        private String id;
        private List<String> resources;
        private String sessionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The permission being requested (e.g. <code>bash</code>, <code>external_directory</code>).
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * Opencode permission request id (<code>per_...</code>); reply via the existing <code>
         * .../permissions/{rid}/reply</code> route.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Human-readable subjects of the request: the request's <code>patterns</code> when present,
         * else the single command / filepath from <code>metadata</code>, else empty.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<String> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(String item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * Opencode session id (<code>ses_...</code>) the request belongs to — parent or a <code>
         * task</code> sub-agent's child session.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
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
         * The {@code PendingPermission}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PendingPermission build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(resources, "resources");
            Utils.checkRequired(sessionId, "session_id");
            return new PendingPermission(this);
        }
    }

    /**
     * Parse {@code json} as {@code PendingPermission}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PendingPermission fromJson(String json) {
        return Utils.parse(json, PendingPermission.class);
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
