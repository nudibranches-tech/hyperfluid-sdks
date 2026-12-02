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
import java.util.UUID;

/**
 * The organization admin created, changed or removed the Argo CD connection. <code>resource_id
 * </code> is the organization id.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdConnectionChangedLog {
    @JsonProperty("abandoned_records")
    private Integer abandonedRecords;

    @JsonProperty("action")
    private ArgocdConnectionAction action;

    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("project")
    private String project;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("token_rotated")
    private Boolean tokenRotated;

    @JsonProperty("url_host")
    private String urlHost;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdConnectionChangedLog() {}

    private ArgocdConnectionChangedLog(Builder builder) {
        this.abandonedRecords = builder.abandonedRecords;
        this.action = builder.action;
        this.actor = builder.actor;
        this.organizationId = builder.organizationId;
        this.project = builder.project;
        this.resourceId = builder.resourceId;
        this.tokenRotated = builder.tokenRotated;
        this.urlHost = builder.urlHost;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdConnectionChangedLog}.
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
        builder.abandonedRecords = abandonedRecords;
        builder.action = action;
        builder.actor = actor;
        builder.organizationId = organizationId;
        builder.project = project;
        builder.resourceId = resourceId;
        builder.tokenRotated = tokenRotated;
        builder.urlHost = urlHost;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Open pause and revision records the request closed as <code>abandoned</code>.
     *
     * @return the value, never null
     */
    public Integer abandonedRecords() {
        return Utils.required(abandonedRecords, "abandoned_records");
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public ArgocdConnectionAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The caller's validated Keycloak subject.
     *
     * @return the value, never null
     */
    public UUID actor() {
        return Utils.required(actor, "actor");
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
     * The {@code project} property.
     *
     * @return the value, never null
     */
    public String project() {
        return Utils.required(project, "project");
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * Whether the request carried a new token (never the token itself).
     *
     * @return the value, never null
     */
    public Boolean tokenRotated() {
        return Utils.required(tokenRotated, "token_rotated");
    }

    /**
     * Host (and port) of the Argo CD URL, nothing else of it.
     *
     * @return the value, never null
     */
    public String urlHost() {
        return Utils.required(urlHost, "url_host");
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
        ArgocdConnectionChangedLog that = (ArgocdConnectionChangedLog) o;
        return Objects.equals(abandonedRecords, that.abandonedRecords)
                && Objects.equals(action, that.action)
                && Objects.equals(actor, that.actor)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(project, that.project)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(tokenRotated, that.tokenRotated)
                && Objects.equals(urlHost, that.urlHost)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                abandonedRecords,
                action,
                actor,
                organizationId,
                project,
                resourceId,
                tokenRotated,
                urlHost,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdConnectionChangedLog{"
                + "abandonedRecords="
                + abandonedRecords
                + ", action="
                + action
                + ", actor="
                + actor
                + ", organizationId="
                + organizationId
                + ", project="
                + project
                + ", resourceId="
                + resourceId
                + ", tokenRotated="
                + tokenRotated
                + ", urlHost="
                + urlHost
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdConnectionChangedLog}. */
    public static final class Builder {
        private Integer abandonedRecords;
        private ArgocdConnectionAction action;
        private UUID actor;
        private UUID organizationId;
        private String project;
        private String resourceId;
        private Boolean tokenRotated;
        private String urlHost;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Open pause and revision records the request closed as <code>abandoned</code>.
         *
         * @param abandonedRecords the value
         * @return this builder
         */
        public Builder abandonedRecords(Integer abandonedRecords) {
            this.abandonedRecords = abandonedRecords;
            return this;
        }

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(ArgocdConnectionAction action) {
            this.action = action;
            return this;
        }

        /**
         * The caller's validated Keycloak subject.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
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
         * The {@code project} property.
         *
         * @param project the value
         * @return this builder
         */
        public Builder project(String project) {
            this.project = project;
            return this;
        }

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * Whether the request carried a new token (never the token itself).
         *
         * @param tokenRotated the value
         * @return this builder
         */
        public Builder tokenRotated(Boolean tokenRotated) {
            this.tokenRotated = tokenRotated;
            return this;
        }

        /**
         * Host (and port) of the Argo CD URL, nothing else of it.
         *
         * @param urlHost the value
         * @return this builder
         */
        public Builder urlHost(String urlHost) {
            this.urlHost = urlHost;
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
         * The {@code ArgocdConnectionChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdConnectionChangedLog build() {
            Utils.checkRequired(abandonedRecords, "abandoned_records");
            Utils.checkRequired(action, "action");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(project, "project");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(tokenRotated, "token_rotated");
            Utils.checkRequired(urlHost, "url_host");
            return new ArgocdConnectionChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdConnectionChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdConnectionChangedLog fromJson(String json) {
        return Utils.parse(json, ArgocdConnectionChangedLog.class);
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
