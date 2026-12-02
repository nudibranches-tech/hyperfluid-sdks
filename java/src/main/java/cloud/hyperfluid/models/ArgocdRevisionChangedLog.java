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
 * A member changed the revision an application tracks.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdRevisionChangedLog {
    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("argo_instance")
    private String argoInstance;

    @JsonProperty("from_revision")
    private String fromRevision;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("to_revision")
    private String toRevision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdRevisionChangedLog() {}

    private ArgocdRevisionChangedLog(Builder builder) {
        this.actor = builder.actor;
        this.argoInstance = builder.argoInstance;
        this.fromRevision = builder.fromRevision;
        this.harborId = builder.harborId;
        this.organizationId = builder.organizationId;
        this.resourceId = builder.resourceId;
        this.toRevision = builder.toRevision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdRevisionChangedLog}.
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
        builder.fromRevision = fromRevision;
        builder.harborId = harborId;
        builder.organizationId = organizationId;
        builder.resourceId = resourceId;
        builder.toRevision = toRevision;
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
     * The {@code from_revision} property.
     *
     * @return the value, never null
     */
    public String fromRevision() {
        return Utils.required(fromRevision, "from_revision");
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
     * The {@code to_revision} property.
     *
     * @return the value, never null
     */
    public String toRevision() {
        return Utils.required(toRevision, "to_revision");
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
        ArgocdRevisionChangedLog that = (ArgocdRevisionChangedLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(argoInstance, that.argoInstance)
                && Objects.equals(fromRevision, that.fromRevision)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(toRevision, that.toRevision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                argoInstance,
                fromRevision,
                harborId,
                organizationId,
                resourceId,
                toRevision,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdRevisionChangedLog{"
                + "actor="
                + actor
                + ", argoInstance="
                + argoInstance
                + ", fromRevision="
                + fromRevision
                + ", harborId="
                + harborId
                + ", organizationId="
                + organizationId
                + ", resourceId="
                + resourceId
                + ", toRevision="
                + toRevision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdRevisionChangedLog}. */
    public static final class Builder {
        private UUID actor;
        private String argoInstance;
        private String fromRevision;
        private UUID harborId;
        private UUID organizationId;
        private String resourceId;
        private String toRevision;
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
         * The {@code from_revision} property.
         *
         * @param fromRevision the value
         * @return this builder
         */
        public Builder fromRevision(String fromRevision) {
            this.fromRevision = fromRevision;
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
         * The {@code to_revision} property.
         *
         * @param toRevision the value
         * @return this builder
         */
        public Builder toRevision(String toRevision) {
            this.toRevision = toRevision;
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
         * The {@code ArgocdRevisionChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdRevisionChangedLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(argoInstance, "argo_instance");
            Utils.checkRequired(fromRevision, "from_revision");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(toRevision, "to_revision");
            return new ArgocdRevisionChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdRevisionChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdRevisionChangedLog fromJson(String json) {
        return Utils.parse(json, ArgocdRevisionChangedLog.class);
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
