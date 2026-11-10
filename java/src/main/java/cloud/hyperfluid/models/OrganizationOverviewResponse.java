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

/**
 * Per-service resource overview for an organization's home page.
 *
 * <p>One indexed <code>COUNT(*)</code> (plus the distinct harbor slugs) per service in a single
 * query, plus a K8s list for model servings (no DB table), so the home page loads its
 * deployed-services grid in one request. Each card links into a harbor that actually holds the
 * resource (see [<code>ResourceOverviewResponse</code>]).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrganizationOverviewResponse {
    @JsonProperty("ai_agents")
    private ResourceOverviewResponse aiAgents;

    @JsonProperty("app_instances")
    private ResourceOverviewResponse appInstances;

    @JsonProperty("catalogs")
    private ResourceOverviewResponse catalogs;

    @JsonProperty("container_apps")
    private ResourceOverviewResponse containerApps;

    @JsonProperty("dashboards")
    private ResourceOverviewResponse dashboards;

    @JsonProperty("databases")
    private ResourceOverviewResponse databases;

    @JsonProperty("dev_workstations")
    private ResourceOverviewResponse devWorkstations;

    @JsonProperty("key_value_caches")
    private ResourceOverviewResponse keyValueCaches;

    @JsonProperty("message_queues")
    private ResourceOverviewResponse messageQueues;

    @JsonProperty("model_servings")
    private ResourceOverviewResponse modelServings;

    @JsonProperty("nextflow")
    private ResourceOverviewResponse nextflow;

    @JsonProperty("pipelines")
    private ResourceOverviewResponse pipelines;

    @JsonProperty("rabbitmqs")
    private ResourceOverviewResponse rabbitmqs;

    @JsonProperty("registry_projects")
    private ResourceOverviewResponse registryProjects;

    @JsonProperty("sql_clusters")
    private ResourceOverviewResponse sqlClusters;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationOverviewResponse() {}

    private OrganizationOverviewResponse(Builder builder) {
        this.aiAgents = builder.aiAgents;
        this.appInstances = builder.appInstances;
        this.catalogs = builder.catalogs;
        this.containerApps = builder.containerApps;
        this.dashboards = builder.dashboards;
        this.databases = builder.databases;
        this.devWorkstations = builder.devWorkstations;
        this.keyValueCaches = builder.keyValueCaches;
        this.messageQueues = builder.messageQueues;
        this.modelServings = builder.modelServings;
        this.nextflow = builder.nextflow;
        this.pipelines = builder.pipelines;
        this.rabbitmqs = builder.rabbitmqs;
        this.registryProjects = builder.registryProjects;
        this.sqlClusters = builder.sqlClusters;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationOverviewResponse}.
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
        builder.aiAgents = aiAgents;
        builder.appInstances = appInstances;
        builder.catalogs = catalogs;
        builder.containerApps = containerApps;
        builder.dashboards = dashboards;
        builder.databases = databases;
        builder.devWorkstations = devWorkstations;
        builder.keyValueCaches = keyValueCaches;
        builder.messageQueues = messageQueues;
        builder.modelServings = modelServings;
        builder.nextflow = nextflow;
        builder.pipelines = pipelines;
        builder.rabbitmqs = rabbitmqs;
        builder.registryProjects = registryProjects;
        builder.sqlClusters = sqlClusters;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ai_agents} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse aiAgents() {
        return Utils.required(aiAgents, "ai_agents");
    }

    /**
     * The {@code app_instances} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse appInstances() {
        return Utils.required(appInstances, "app_instances");
    }

    /**
     * The {@code catalogs} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse catalogs() {
        return Utils.required(catalogs, "catalogs");
    }

    /**
     * The {@code container_apps} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse containerApps() {
        return Utils.required(containerApps, "container_apps");
    }

    /**
     * The {@code dashboards} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse dashboards() {
        return Utils.required(dashboards, "dashboards");
    }

    /**
     * The {@code databases} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse databases() {
        return Utils.required(databases, "databases");
    }

    /**
     * The {@code dev_workstations} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse devWorkstations() {
        return Utils.required(devWorkstations, "dev_workstations");
    }

    /**
     * The {@code key_value_caches} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse keyValueCaches() {
        return Utils.required(keyValueCaches, "key_value_caches");
    }

    /**
     * The {@code message_queues} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse messageQueues() {
        return Utils.required(messageQueues, "message_queues");
    }

    /**
     * The {@code model_servings} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse modelServings() {
        return Utils.required(modelServings, "model_servings");
    }

    /**
     * The {@code nextflow} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse nextflow() {
        return Utils.required(nextflow, "nextflow");
    }

    /**
     * The {@code pipelines} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse pipelines() {
        return Utils.required(pipelines, "pipelines");
    }

    /**
     * The {@code rabbitmqs} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse rabbitmqs() {
        return Utils.required(rabbitmqs, "rabbitmqs");
    }

    /**
     * The {@code registry_projects} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse registryProjects() {
        return Utils.required(registryProjects, "registry_projects");
    }

    /**
     * The {@code sql_clusters} property.
     *
     * @return the value, never null
     */
    public ResourceOverviewResponse sqlClusters() {
        return Utils.required(sqlClusters, "sql_clusters");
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
        OrganizationOverviewResponse that = (OrganizationOverviewResponse) o;
        return Objects.equals(aiAgents, that.aiAgents)
                && Objects.equals(appInstances, that.appInstances)
                && Objects.equals(catalogs, that.catalogs)
                && Objects.equals(containerApps, that.containerApps)
                && Objects.equals(dashboards, that.dashboards)
                && Objects.equals(databases, that.databases)
                && Objects.equals(devWorkstations, that.devWorkstations)
                && Objects.equals(keyValueCaches, that.keyValueCaches)
                && Objects.equals(messageQueues, that.messageQueues)
                && Objects.equals(modelServings, that.modelServings)
                && Objects.equals(nextflow, that.nextflow)
                && Objects.equals(pipelines, that.pipelines)
                && Objects.equals(rabbitmqs, that.rabbitmqs)
                && Objects.equals(registryProjects, that.registryProjects)
                && Objects.equals(sqlClusters, that.sqlClusters)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                aiAgents,
                appInstances,
                catalogs,
                containerApps,
                dashboards,
                databases,
                devWorkstations,
                keyValueCaches,
                messageQueues,
                modelServings,
                nextflow,
                pipelines,
                rabbitmqs,
                registryProjects,
                sqlClusters,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationOverviewResponse{"
                + "aiAgents="
                + aiAgents
                + ", appInstances="
                + appInstances
                + ", catalogs="
                + catalogs
                + ", containerApps="
                + containerApps
                + ", dashboards="
                + dashboards
                + ", databases="
                + databases
                + ", devWorkstations="
                + devWorkstations
                + ", keyValueCaches="
                + keyValueCaches
                + ", messageQueues="
                + messageQueues
                + ", modelServings="
                + modelServings
                + ", nextflow="
                + nextflow
                + ", pipelines="
                + pipelines
                + ", rabbitmqs="
                + rabbitmqs
                + ", registryProjects="
                + registryProjects
                + ", sqlClusters="
                + sqlClusters
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationOverviewResponse}. */
    public static final class Builder {
        private ResourceOverviewResponse aiAgents;
        private ResourceOverviewResponse appInstances;
        private ResourceOverviewResponse catalogs;
        private ResourceOverviewResponse containerApps;
        private ResourceOverviewResponse dashboards;
        private ResourceOverviewResponse databases;
        private ResourceOverviewResponse devWorkstations;
        private ResourceOverviewResponse keyValueCaches;
        private ResourceOverviewResponse messageQueues;
        private ResourceOverviewResponse modelServings;
        private ResourceOverviewResponse nextflow;
        private ResourceOverviewResponse pipelines;
        private ResourceOverviewResponse rabbitmqs;
        private ResourceOverviewResponse registryProjects;
        private ResourceOverviewResponse sqlClusters;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ai_agents} property.
         *
         * @param aiAgents the value
         * @return this builder
         */
        public Builder aiAgents(ResourceOverviewResponse aiAgents) {
            this.aiAgents = aiAgents;
            return this;
        }

        /**
         * The {@code app_instances} property.
         *
         * @param appInstances the value
         * @return this builder
         */
        public Builder appInstances(ResourceOverviewResponse appInstances) {
            this.appInstances = appInstances;
            return this;
        }

        /**
         * The {@code catalogs} property.
         *
         * @param catalogs the value
         * @return this builder
         */
        public Builder catalogs(ResourceOverviewResponse catalogs) {
            this.catalogs = catalogs;
            return this;
        }

        /**
         * The {@code container_apps} property.
         *
         * @param containerApps the value
         * @return this builder
         */
        public Builder containerApps(ResourceOverviewResponse containerApps) {
            this.containerApps = containerApps;
            return this;
        }

        /**
         * The {@code dashboards} property.
         *
         * @param dashboards the value
         * @return this builder
         */
        public Builder dashboards(ResourceOverviewResponse dashboards) {
            this.dashboards = dashboards;
            return this;
        }

        /**
         * The {@code databases} property.
         *
         * @param databases the value
         * @return this builder
         */
        public Builder databases(ResourceOverviewResponse databases) {
            this.databases = databases;
            return this;
        }

        /**
         * The {@code dev_workstations} property.
         *
         * @param devWorkstations the value
         * @return this builder
         */
        public Builder devWorkstations(ResourceOverviewResponse devWorkstations) {
            this.devWorkstations = devWorkstations;
            return this;
        }

        /**
         * The {@code key_value_caches} property.
         *
         * @param keyValueCaches the value
         * @return this builder
         */
        public Builder keyValueCaches(ResourceOverviewResponse keyValueCaches) {
            this.keyValueCaches = keyValueCaches;
            return this;
        }

        /**
         * The {@code message_queues} property.
         *
         * @param messageQueues the value
         * @return this builder
         */
        public Builder messageQueues(ResourceOverviewResponse messageQueues) {
            this.messageQueues = messageQueues;
            return this;
        }

        /**
         * The {@code model_servings} property.
         *
         * @param modelServings the value
         * @return this builder
         */
        public Builder modelServings(ResourceOverviewResponse modelServings) {
            this.modelServings = modelServings;
            return this;
        }

        /**
         * The {@code nextflow} property.
         *
         * @param nextflow the value
         * @return this builder
         */
        public Builder nextflow(ResourceOverviewResponse nextflow) {
            this.nextflow = nextflow;
            return this;
        }

        /**
         * The {@code pipelines} property.
         *
         * @param pipelines the value
         * @return this builder
         */
        public Builder pipelines(ResourceOverviewResponse pipelines) {
            this.pipelines = pipelines;
            return this;
        }

        /**
         * The {@code rabbitmqs} property.
         *
         * @param rabbitmqs the value
         * @return this builder
         */
        public Builder rabbitmqs(ResourceOverviewResponse rabbitmqs) {
            this.rabbitmqs = rabbitmqs;
            return this;
        }

        /**
         * The {@code registry_projects} property.
         *
         * @param registryProjects the value
         * @return this builder
         */
        public Builder registryProjects(ResourceOverviewResponse registryProjects) {
            this.registryProjects = registryProjects;
            return this;
        }

        /**
         * The {@code sql_clusters} property.
         *
         * @param sqlClusters the value
         * @return this builder
         */
        public Builder sqlClusters(ResourceOverviewResponse sqlClusters) {
            this.sqlClusters = sqlClusters;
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
         * The {@code OrganizationOverviewResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationOverviewResponse build() {
            Utils.checkRequired(aiAgents, "ai_agents");
            Utils.checkRequired(appInstances, "app_instances");
            Utils.checkRequired(catalogs, "catalogs");
            Utils.checkRequired(containerApps, "container_apps");
            Utils.checkRequired(dashboards, "dashboards");
            Utils.checkRequired(databases, "databases");
            Utils.checkRequired(devWorkstations, "dev_workstations");
            Utils.checkRequired(keyValueCaches, "key_value_caches");
            Utils.checkRequired(messageQueues, "message_queues");
            Utils.checkRequired(modelServings, "model_servings");
            Utils.checkRequired(nextflow, "nextflow");
            Utils.checkRequired(pipelines, "pipelines");
            Utils.checkRequired(rabbitmqs, "rabbitmqs");
            Utils.checkRequired(registryProjects, "registry_projects");
            Utils.checkRequired(sqlClusters, "sql_clusters");
            return new OrganizationOverviewResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationOverviewResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationOverviewResponse fromJson(String json) {
        return Utils.parse(json, OrganizationOverviewResponse.class);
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
