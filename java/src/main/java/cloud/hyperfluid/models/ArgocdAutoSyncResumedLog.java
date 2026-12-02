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
 * A member resumed an application's auto-sync.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdAutoSyncResumedLog {
    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("argo_instance")
    private String argoInstance;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("restore_original_revision")
    private Boolean restoreOriginalRevision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdAutoSyncResumedLog() {}

    private ArgocdAutoSyncResumedLog(Builder builder) {
        this.actor = builder.actor;
        this.argoInstance = builder.argoInstance;
        this.harborId = builder.harborId;
        this.organizationId = builder.organizationId;
        this.resourceId = builder.resourceId;
        this.restoreOriginalRevision = builder.restoreOriginalRevision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdAutoSyncResumedLog}.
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
        builder.argoInstance = argoInstance;
        builder.harborId = harborId;
        builder.organizationId = organizationId;
        builder.resourceId = resourceId;
        builder.restoreOriginalRevision = restoreOriginalRevision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code actor} property.
     *
     * @return the value, never null
     */
    public UUID actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code argo_instance} property.
     *
     * @return the value, never null
     */
    public String argoInstance() {
        return Utils.required(argoInstance, "argo_instance");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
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
     * The {@code resource_id} property.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code restore_original_revision} property.
     *
     * @return the value, never null
     */
    public Boolean restoreOriginalRevision() {
        return Utils.required(restoreOriginalRevision, "restore_original_revision");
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
        ArgocdAutoSyncResumedLog that = (ArgocdAutoSyncResumedLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(argoInstance, that.argoInstance)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(restoreOriginalRevision, that.restoreOriginalRevision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                argoInstance,
                harborId,
                organizationId,
                resourceId,
                restoreOriginalRevision,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdAutoSyncResumedLog{"
                + "actor="
                + actor
                + ", argoInstance="
                + argoInstance
                + ", harborId="
                + harborId
                + ", organizationId="
                + organizationId
                + ", resourceId="
                + resourceId
                + ", restoreOriginalRevision="
                + restoreOriginalRevision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdAutoSyncResumedLog}. */
    public static final class Builder {
        private UUID actor;
        private String argoInstance;
        private UUID harborId;
        private UUID organizationId;
        private String resourceId;
        private Boolean restoreOriginalRevision;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code actor} property.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code argo_instance} property.
         *
         * @param argoInstance the value
         * @return this builder
         */
        public Builder argoInstance(String argoInstance) {
            this.argoInstance = argoInstance;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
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
         * The {@code restore_original_revision} property.
         *
         * @param restoreOriginalRevision the value
         * @return this builder
         */
        public Builder restoreOriginalRevision(Boolean restoreOriginalRevision) {
            this.restoreOriginalRevision = restoreOriginalRevision;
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
         * The {@code ArgocdAutoSyncResumedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdAutoSyncResumedLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(argoInstance, "argo_instance");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(restoreOriginalRevision, "restore_original_revision");
            return new ArgocdAutoSyncResumedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdAutoSyncResumedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdAutoSyncResumedLog fromJson(String json) {
        return Utils.parse(json, ArgocdAutoSyncResumedLog.class);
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
