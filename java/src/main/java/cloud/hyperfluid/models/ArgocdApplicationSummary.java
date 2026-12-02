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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdApplicationSummary {
    @JsonProperty("app_namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> appNamespace = JsonField.missing();

    @JsonProperty("auto_sync")
    private ArgocdAutoSync autoSync;

    @JsonProperty("container_apps")
    private List<ArgocdDeployedContainerApp> containerApps;

    @JsonProperty("health")
    private ArgocdHealthStatus health;

    @JsonProperty("instance")
    private String instance;

    @JsonProperty("name")
    private String name;

    @JsonProperty("operation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdOperationInfo> operation = JsonField.missing();

    @JsonProperty("origin")
    private ArgocdOrigin origin;

    @JsonProperty("read_only_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdReadOnlyReason> readOnlyReason = JsonField.missing();

    @JsonProperty("revision_locked_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdRevisionLockedReason> revisionLockedReason = JsonField.missing();

    @JsonProperty("source")
    private ArgocdSourceInfo source;

    @JsonProperty("sync")
    private ArgocdSyncStatus sync;

    @JsonProperty("ui_url")
    private String uiUrl;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdApplicationSummary() {}

    private ArgocdApplicationSummary(Builder builder) {
        this.appNamespace = builder.appNamespace;
        this.autoSync = builder.autoSync;
        this.containerApps = Utils.copyList(builder.containerApps);
        this.health = builder.health;
        this.instance = builder.instance;
        this.name = builder.name;
        this.operation = builder.operation;
        this.origin = builder.origin;
        this.readOnlyReason = builder.readOnlyReason;
        this.revisionLockedReason = builder.revisionLockedReason;
        this.source = builder.source;
        this.sync = builder.sync;
        this.uiUrl = builder.uiUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdApplicationSummary}.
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
        builder.appNamespace = appNamespace;
        builder.autoSync = autoSync;
        builder.containerApps = Utils.mutableList(containerApps);
        builder.health = health;
        builder.instance = instance;
        builder.name = name;
        builder.operation = operation;
        builder.origin = origin;
        builder.readOnlyReason = readOnlyReason;
        builder.revisionLockedReason = revisionLockedReason;
        builder.source = source;
        builder.sync = sync;
        builder.uiUrl = uiUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code app_namespace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> appNamespace() {
        return appNamespace.asOptional();
    }

    /**
     * The {@code auto_sync} property.
     *
     * @return the value, never null
     */
    public ArgocdAutoSync autoSync() {
        return Utils.required(autoSync, "auto_sync");
    }

    /**
     * The {@code container_apps} property.
     *
     * @return the value, never null
     */
    public List<ArgocdDeployedContainerApp> containerApps() {
        return Utils.required(containerApps, "container_apps");
    }

    /**
     * The {@code health} property.
     *
     * @return the value, never null
     */
    public ArgocdHealthStatus health() {
        return Utils.required(health, "health");
    }

    /**
     * Argo CD's instance name: <code>name</code>, or <code>&lt;namespace&gt;_&lt;name&gt;</code>.
     *
     * @return the value, never null
     */
    public String instance() {
        return Utils.required(instance, "instance");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code operation} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdOperationInfo> operation() {
        return operation.asOptional();
    }

    /**
     * The {@code origin} property.
     *
     * @return the value, never null
     */
    public ArgocdOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * The {@code read_only_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdReadOnlyReason> readOnlyReason() {
        return readOnlyReason.asOptional();
    }

    /**
     * The {@code revision_locked_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdRevisionLockedReason> revisionLockedReason() {
        return revisionLockedReason.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public ArgocdSourceInfo source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code sync} property.
     *
     * @return the value, never null
     */
    public ArgocdSyncStatus sync() {
        return Utils.required(sync, "sync");
    }

    /**
     * Link to the application in the Argo CD UI.
     *
     * @return the value, never null
     */
    public String uiUrl() {
        return Utils.required(uiUrl, "ui_url");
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
        ArgocdApplicationSummary that = (ArgocdApplicationSummary) o;
        return Objects.equals(appNamespace, that.appNamespace)
                && Objects.equals(autoSync, that.autoSync)
                && Objects.equals(containerApps, that.containerApps)
                && Objects.equals(health, that.health)
                && Objects.equals(instance, that.instance)
                && Objects.equals(name, that.name)
                && Objects.equals(operation, that.operation)
                && Objects.equals(origin, that.origin)
                && Objects.equals(readOnlyReason, that.readOnlyReason)
                && Objects.equals(revisionLockedReason, that.revisionLockedReason)
                && Objects.equals(source, that.source)
                && Objects.equals(sync, that.sync)
                && Objects.equals(uiUrl, that.uiUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appNamespace,
                autoSync,
                containerApps,
                health,
                instance,
                name,
                operation,
                origin,
                readOnlyReason,
                revisionLockedReason,
                source,
                sync,
                uiUrl,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdApplicationSummary{"
                + "appNamespace="
                + appNamespace
                + ", autoSync="
                + autoSync
                + ", containerApps="
                + containerApps
                + ", health="
                + health
                + ", instance="
                + instance
                + ", name="
                + name
                + ", operation="
                + operation
                + ", origin="
                + origin
                + ", readOnlyReason="
                + readOnlyReason
                + ", revisionLockedReason="
                + revisionLockedReason
                + ", source="
                + source
                + ", sync="
                + sync
                + ", uiUrl="
                + uiUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdApplicationSummary}. */
    public static final class Builder {
        private JsonField<String> appNamespace = JsonField.missing();
        private ArgocdAutoSync autoSync;
        private List<ArgocdDeployedContainerApp> containerApps;
        private ArgocdHealthStatus health;
        private String instance;
        private String name;
        private JsonField<ArgocdOperationInfo> operation = JsonField.missing();
        private ArgocdOrigin origin;
        private JsonField<ArgocdReadOnlyReason> readOnlyReason = JsonField.missing();
        private JsonField<ArgocdRevisionLockedReason> revisionLockedReason = JsonField.missing();
        private ArgocdSourceInfo source;
        private ArgocdSyncStatus sync;
        private String uiUrl;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code app_namespace} property.
         *
         * @param appNamespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appNamespace(String appNamespace) {
            this.appNamespace = JsonField.ofNullable(appNamespace);
            return this;
        }

        /**
         * The {@code auto_sync} property.
         *
         * @param autoSync the value
         * @return this builder
         */
        public Builder autoSync(ArgocdAutoSync autoSync) {
            this.autoSync = autoSync;
            return this;
        }

        /**
         * The {@code container_apps} property.
         *
         * @param containerApps the value
         * @return this builder
         */
        public Builder containerApps(List<ArgocdDeployedContainerApp> containerApps) {
            this.containerApps = Utils.mutableList(containerApps);
            return this;
        }

        /**
         * Adds an item to {@code container_apps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContainerAppsItem(ArgocdDeployedContainerApp item) {
            if (this.containerApps == null) {
                this.containerApps = new ArrayList<>();
            }
            this.containerApps.add(item);
            return this;
        }

        /**
         * The {@code health} property.
         *
         * @param health the value
         * @return this builder
         */
        public Builder health(ArgocdHealthStatus health) {
            this.health = health;
            return this;
        }

        /**
         * Argo CD's instance name: <code>name</code>, or <code>&lt;namespace&gt;_&lt;name&gt;
         * </code>.
         *
         * @param instance the value
         * @return this builder
         */
        public Builder instance(String instance) {
            this.instance = instance;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code operation} property.
         *
         * @param operation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder operation(ArgocdOperationInfo operation) {
            this.operation = JsonField.ofNullable(operation);
            return this;
        }

        /**
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(ArgocdOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The {@code read_only_reason} property.
         *
         * @param readOnlyReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readOnlyReason(ArgocdReadOnlyReason readOnlyReason) {
            this.readOnlyReason = JsonField.ofNullable(readOnlyReason);
            return this;
        }

        /**
         * The {@code revision_locked_reason} property.
         *
         * @param revisionLockedReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revisionLockedReason(ArgocdRevisionLockedReason revisionLockedReason) {
            this.revisionLockedReason = JsonField.ofNullable(revisionLockedReason);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(ArgocdSourceInfo source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code sync} property.
         *
         * @param sync the value
         * @return this builder
         */
        public Builder sync(ArgocdSyncStatus sync) {
            this.sync = sync;
            return this;
        }

        /**
         * Link to the application in the Argo CD UI.
         *
         * @param uiUrl the value
         * @return this builder
         */
        public Builder uiUrl(String uiUrl) {
            this.uiUrl = uiUrl;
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
         * The {@code ArgocdApplicationSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdApplicationSummary build() {
            Utils.checkRequired(autoSync, "auto_sync");
            Utils.checkRequired(containerApps, "container_apps");
            Utils.checkRequired(health, "health");
            Utils.checkRequired(instance, "instance");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(origin, "origin");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(sync, "sync");
            Utils.checkRequired(uiUrl, "ui_url");
            return new ArgocdApplicationSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdApplicationSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdApplicationSummary fromJson(String json) {
        return Utils.parse(json, ArgocdApplicationSummary.class);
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
