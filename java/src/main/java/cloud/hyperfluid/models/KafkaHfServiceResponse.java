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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class KafkaHfServiceResponse {
    @JsonProperty("authorization")
    private KafkaAuthorizationModeDto authorization;

    @JsonProperty("bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bootstrapServers = JsonField.missing();

    @JsonProperty("broker_replicas")
    private Integer brokerReplicas;

    @JsonProperty("bundle_stale")
    private Boolean bundleStale;

    @JsonProperty("cluster_ca_available")
    private Boolean clusterCaAvailable;

    @JsonProperty("consumer_lag_metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> consumerLagMetrics = JsonField.missing();

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("cruise_control")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> cruiseControl = JsonField.missing();

    @JsonProperty("description")
    private String description;

    @JsonProperty("effective_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("egress_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();

    @JsonProperty("explicit_sizing")
    private List<String> explicitSizing;

    @JsonProperty("external_access_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaExternalAccessModeDto> externalAccessMode = JsonField.missing();

    @JsonProperty("external_bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalBootstrapServers = JsonField.missing();

    @JsonProperty("external_listener")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaExternalListenerDto> externalListener = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("internal_bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> internalBootstrapServers = JsonField.missing();

    @JsonProperty("keycloak_client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> keycloakClientId = JsonField.missing();

    @JsonProperty("memory_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryLimit = JsonField.missing();

    @JsonProperty("memory_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryRequest = JsonField.missing();

    @JsonProperty("min_insync_replicas")
    private Integer minInsyncReplicas;

    @JsonProperty("name")
    private String name;

    @JsonProperty("node_pool_legacy")
    private Boolean nodePoolLegacy;

    @JsonProperty("node_pool_migration")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaNodePoolMigrationResponse> nodePoolMigration = JsonField.missing();

    @JsonProperty("opa_uri")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> opaUri = JsonField.missing();

    @JsonProperty("refreshed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> refreshedAt = JsonField.missing();

    @JsonProperty("replication_factor")
    private Integer replicationFactor;

    @JsonProperty("schema_registry_enabled")
    private Boolean schemaRegistryEnabled;

    @JsonProperty("schema_registry_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schemaRegistryUrl = JsonField.missing();

    @JsonProperty("size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaSizePresetDto> size = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("status")
    private String status;

    @JsonProperty("storage_size_gb")
    private Integer storageSizeGb;

    @JsonProperty("tiered_storage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> tieredStorage = JsonField.missing();

    @JsonProperty("token_issuer_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tokenIssuerEndpoint = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaHfServiceResponse() {}

    private KafkaHfServiceResponse(Builder builder) {
        this.authorization = builder.authorization;
        this.bootstrapServers = builder.bootstrapServers;
        this.brokerReplicas = builder.brokerReplicas;
        this.bundleStale = builder.bundleStale;
        this.clusterCaAvailable = builder.clusterCaAvailable;
        this.consumerLagMetrics = builder.consumerLagMetrics;
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.createdAt = builder.createdAt;
        this.cruiseControl = builder.cruiseControl;
        this.description = builder.description;
        this.effectiveVolumeBackend = builder.effectiveVolumeBackend;
        this.egress = builder.egress;
        this.egressStatus = builder.egressStatus;
        this.explicitSizing = Utils.copyList(builder.explicitSizing);
        this.externalAccessMode = builder.externalAccessMode;
        this.externalBootstrapServers = builder.externalBootstrapServers;
        this.externalListener = builder.externalListener;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.internalBootstrapServers = builder.internalBootstrapServers;
        this.keycloakClientId = builder.keycloakClientId;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequest = builder.memoryRequest;
        this.minInsyncReplicas = builder.minInsyncReplicas;
        this.name = builder.name;
        this.nodePoolLegacy = builder.nodePoolLegacy;
        this.nodePoolMigration = builder.nodePoolMigration;
        this.opaUri = builder.opaUri;
        this.refreshedAt = builder.refreshedAt;
        this.replicationFactor = builder.replicationFactor;
        this.schemaRegistryEnabled = builder.schemaRegistryEnabled;
        this.schemaRegistryUrl = builder.schemaRegistryUrl;
        this.size = builder.size;
        this.slug = builder.slug;
        this.status = builder.status;
        this.storageSizeGb = builder.storageSizeGb;
        this.tieredStorage = builder.tieredStorage;
        this.tokenIssuerEndpoint = builder.tokenIssuerEndpoint;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaHfServiceResponse}.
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
        builder.authorization = authorization;
        builder.bootstrapServers = bootstrapServers;
        builder.brokerReplicas = brokerReplicas;
        builder.bundleStale = bundleStale;
        builder.clusterCaAvailable = clusterCaAvailable;
        builder.consumerLagMetrics = consumerLagMetrics;
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.createdAt = createdAt;
        builder.cruiseControl = cruiseControl;
        builder.description = description;
        builder.effectiveVolumeBackend = effectiveVolumeBackend;
        builder.egress = egress;
        builder.egressStatus = egressStatus;
        builder.explicitSizing = Utils.mutableList(explicitSizing);
        builder.externalAccessMode = externalAccessMode;
        builder.externalBootstrapServers = externalBootstrapServers;
        builder.externalListener = externalListener;
        builder.harborId = harborId;
        builder.id = id;
        builder.internalBootstrapServers = internalBootstrapServers;
        builder.keycloakClientId = keycloakClientId;
        builder.memoryLimit = memoryLimit;
        builder.memoryRequest = memoryRequest;
        builder.minInsyncReplicas = minInsyncReplicas;
        builder.name = name;
        builder.nodePoolLegacy = nodePoolLegacy;
        builder.nodePoolMigration = nodePoolMigration;
        builder.opaUri = opaUri;
        builder.refreshedAt = refreshedAt;
        builder.replicationFactor = replicationFactor;
        builder.schemaRegistryEnabled = schemaRegistryEnabled;
        builder.schemaRegistryUrl = schemaRegistryUrl;
        builder.size = size;
        builder.slug = slug;
        builder.status = status;
        builder.storageSizeGb = storageSizeGb;
        builder.tieredStorage = tieredStorage;
        builder.tokenIssuerEndpoint = tokenIssuerEndpoint;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code authorization} property.
     *
     * @return the value, never null
     */
    public KafkaAuthorizationModeDto authorization() {
        return Utils.required(authorization, "authorization");
    }

    /**
     * The {@code bootstrap_servers} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bootstrapServers() {
        return bootstrapServers.asOptional();
    }

    /**
     * The broker count the platform resolves for the cluster (the request's value, else the <code>
     * size</code> preset's, else the legacy one).
     *
     * @return the value, never null
     */
    public Integer brokerReplicas() {
        return Utils.required(brokerReplicas, "broker_replicas");
    }

    /**
     * The cluster has not refreshed its access rules for over 2 minutes; past 15 minutes it denies
     * everything. Filled on the detail <code>GET</code> only; <code>false</code> on lists.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> bundleStale() {
        return Optional.ofNullable(bundleStale);
    }

    /**
     * Whether the cluster CA certificate is published (<code>GET .../cluster-ca</code> answers
     * 200). Filled on the detail <code>GET</code> only; <code>false</code> on lists.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> clusterCaAvailable() {
        return Optional.ofNullable(clusterCaAvailable);
    }

    /**
     * The {@code consumer_lag_metrics} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> consumerLagMetrics() {
        return consumerLagMetrics.asOptional();
    }

    /**
     * The {@code cpu_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuLimit() {
        return cpuLimit.asOptional();
    }

    /**
     * The {@code cpu_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuRequest() {
        return cpuRequest.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code cruise_control} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> cruiseControl() {
        return cruiseControl.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code effective_volume_backend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EffectiveVolumeBackend> effectiveVolumeBackend() {
        return effectiveVolumeBackend.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code egress_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgressStatus> egressStatus() {
        return egressStatus.asOptional();
    }

    /**
     * The sizing fields the cluster sets explicitly, on top of <code>size</code> (or without one):
     * any of <code>broker_replicas</code>, <code>storage_size_gb</code>, <code>replication_factor
     * </code>, <code>min_insync_replicas</code>, <code>cpu_request</code>, <code>cpu_limit</code>,
     * <code>memory_request</code>, <code>memory_limit</code>. An override wins over the preset, so
     * a cluster with <code>size</code> and a non-empty list is not the preset's size: the console
     * shows it as custom. Choosing a preset clears them.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> explicitSizing() {
        return Optional.ofNullable(explicitSizing);
    }

    /**
     * The {@code external_access_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaExternalAccessModeDto> externalAccessMode() {
        return externalAccessMode.asOptional();
    }

    /**
     * The {@code external_bootstrap_servers} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalBootstrapServers() {
        return externalBootstrapServers.asOptional();
    }

    /**
     * The {@code external_listener} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaExternalListenerDto> externalListener() {
        return externalListener.asOptional();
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code internal_bootstrap_servers} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> internalBootstrapServers() {
        return internalBootstrapServers.asOptional();
    }

    /**
     * The {@code keycloak_client_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> keycloakClientId() {
        return keycloakClientId.asOptional();
    }

    /**
     * The {@code memory_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryLimit() {
        return memoryLimit.asOptional();
    }

    /**
     * The {@code memory_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryRequest() {
        return memoryRequest.asOptional();
    }

    /**
     * Resolved like <code>broker_replicas</code>.
     *
     * @return the value, never null
     */
    public Integer minInsyncReplicas() {
        return Utils.required(minInsyncReplicas, "min_insync_replicas");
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
     * Whether the brokers still run on the legacy <code>brokers</code> node pool. Filled on the
     * detail <code>GET</code> only; <code>false</code> on lists.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> nodePoolLegacy() {
        return Optional.ofNullable(nodePoolLegacy);
    }

    /**
     * The {@code node_pool_migration} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaNodePoolMigrationResponse> nodePoolMigration() {
        return nodePoolMigration.asOptional();
    }

    /**
     * The {@code opa_uri} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> opaUri() {
        return opaUri.asOptional();
    }

    /**
     * The {@code refreshed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> refreshedAt() {
        return refreshedAt.asOptional();
    }

    /**
     * Resolved like <code>broker_replicas</code>.
     *
     * @return the value, never null
     */
    public Integer replicationFactor() {
        return Utils.required(replicationFactor, "replication_factor");
    }

    /**
     * Resolved like <code>broker_replicas</code> (absent: on).
     *
     * @return the value, never null
     */
    public Boolean schemaRegistryEnabled() {
        return Utils.required(schemaRegistryEnabled, "schema_registry_enabled");
    }

    /**
     * The {@code schema_registry_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schemaRegistryUrl() {
        return schemaRegistryUrl.asOptional();
    }

    /**
     * The {@code size} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaSizePresetDto> size() {
        return size.asOptional();
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * Resolved like <code>broker_replicas</code>.
     *
     * @return the value, never null
     */
    public Integer storageSizeGb() {
        return Utils.required(storageSizeGb, "storage_size_gb");
    }

    /**
     * The {@code tiered_storage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> tieredStorage() {
        return tieredStorage.asOptional();
    }

    /**
     * The {@code token_issuer_endpoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tokenIssuerEndpoint() {
        return tokenIssuerEndpoint.asOptional();
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        KafkaHfServiceResponse that = (KafkaHfServiceResponse) o;
        return Objects.equals(authorization, that.authorization)
                && Objects.equals(bootstrapServers, that.bootstrapServers)
                && Objects.equals(brokerReplicas, that.brokerReplicas)
                && Objects.equals(bundleStale, that.bundleStale)
                && Objects.equals(clusterCaAvailable, that.clusterCaAvailable)
                && Objects.equals(consumerLagMetrics, that.consumerLagMetrics)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(cruiseControl, that.cruiseControl)
                && Objects.equals(description, that.description)
                && Objects.equals(effectiveVolumeBackend, that.effectiveVolumeBackend)
                && Objects.equals(egress, that.egress)
                && Objects.equals(egressStatus, that.egressStatus)
                && Objects.equals(explicitSizing, that.explicitSizing)
                && Objects.equals(externalAccessMode, that.externalAccessMode)
                && Objects.equals(externalBootstrapServers, that.externalBootstrapServers)
                && Objects.equals(externalListener, that.externalListener)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(internalBootstrapServers, that.internalBootstrapServers)
                && Objects.equals(keycloakClientId, that.keycloakClientId)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(minInsyncReplicas, that.minInsyncReplicas)
                && Objects.equals(name, that.name)
                && Objects.equals(nodePoolLegacy, that.nodePoolLegacy)
                && Objects.equals(nodePoolMigration, that.nodePoolMigration)
                && Objects.equals(opaUri, that.opaUri)
                && Objects.equals(refreshedAt, that.refreshedAt)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(schemaRegistryEnabled, that.schemaRegistryEnabled)
                && Objects.equals(schemaRegistryUrl, that.schemaRegistryUrl)
                && Objects.equals(size, that.size)
                && Objects.equals(slug, that.slug)
                && Objects.equals(status, that.status)
                && Objects.equals(storageSizeGb, that.storageSizeGb)
                && Objects.equals(tieredStorage, that.tieredStorage)
                && Objects.equals(tokenIssuerEndpoint, that.tokenIssuerEndpoint)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                authorization,
                bootstrapServers,
                brokerReplicas,
                bundleStale,
                clusterCaAvailable,
                consumerLagMetrics,
                cpuLimit,
                cpuRequest,
                createdAt,
                cruiseControl,
                description,
                effectiveVolumeBackend,
                egress,
                egressStatus,
                explicitSizing,
                externalAccessMode,
                externalBootstrapServers,
                externalListener,
                harborId,
                id,
                internalBootstrapServers,
                keycloakClientId,
                memoryLimit,
                memoryRequest,
                minInsyncReplicas,
                name,
                nodePoolLegacy,
                nodePoolMigration,
                opaUri,
                refreshedAt,
                replicationFactor,
                schemaRegistryEnabled,
                schemaRegistryUrl,
                size,
                slug,
                status,
                storageSizeGb,
                tieredStorage,
                tokenIssuerEndpoint,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaHfServiceResponse{"
                + "authorization="
                + authorization
                + ", bootstrapServers="
                + bootstrapServers
                + ", brokerReplicas="
                + brokerReplicas
                + ", bundleStale="
                + bundleStale
                + ", clusterCaAvailable="
                + clusterCaAvailable
                + ", consumerLagMetrics="
                + consumerLagMetrics
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", createdAt="
                + createdAt
                + ", cruiseControl="
                + cruiseControl
                + ", description="
                + description
                + ", effectiveVolumeBackend="
                + effectiveVolumeBackend
                + ", egress="
                + egress
                + ", egressStatus="
                + egressStatus
                + ", explicitSizing="
                + explicitSizing
                + ", externalAccessMode="
                + externalAccessMode
                + ", externalBootstrapServers="
                + externalBootstrapServers
                + ", externalListener="
                + externalListener
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", internalBootstrapServers="
                + internalBootstrapServers
                + ", keycloakClientId="
                + keycloakClientId
                + ", memoryLimit="
                + memoryLimit
                + ", memoryRequest="
                + memoryRequest
                + ", minInsyncReplicas="
                + minInsyncReplicas
                + ", name="
                + name
                + ", nodePoolLegacy="
                + nodePoolLegacy
                + ", nodePoolMigration="
                + nodePoolMigration
                + ", opaUri="
                + opaUri
                + ", refreshedAt="
                + refreshedAt
                + ", replicationFactor="
                + replicationFactor
                + ", schemaRegistryEnabled="
                + schemaRegistryEnabled
                + ", schemaRegistryUrl="
                + schemaRegistryUrl
                + ", size="
                + size
                + ", slug="
                + slug
                + ", status="
                + status
                + ", storageSizeGb="
                + storageSizeGb
                + ", tieredStorage="
                + tieredStorage
                + ", tokenIssuerEndpoint="
                + tokenIssuerEndpoint
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaHfServiceResponse}. */
    public static final class Builder {
        private KafkaAuthorizationModeDto authorization;
        private JsonField<String> bootstrapServers = JsonField.missing();
        private Integer brokerReplicas;
        private Boolean bundleStale;
        private Boolean clusterCaAvailable;
        private JsonField<Boolean> consumerLagMetrics = JsonField.missing();
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<Boolean> cruiseControl = JsonField.missing();
        private String description;
        private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();
        private List<String> explicitSizing;
        private JsonField<KafkaExternalAccessModeDto> externalAccessMode = JsonField.missing();
        private JsonField<String> externalBootstrapServers = JsonField.missing();
        private JsonField<KafkaExternalListenerDto> externalListener = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private JsonField<String> internalBootstrapServers = JsonField.missing();
        private JsonField<String> keycloakClientId = JsonField.missing();
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private Integer minInsyncReplicas;
        private String name;
        private Boolean nodePoolLegacy;
        private JsonField<KafkaNodePoolMigrationResponse> nodePoolMigration = JsonField.missing();
        private JsonField<String> opaUri = JsonField.missing();
        private JsonField<OffsetDateTime> refreshedAt = JsonField.missing();
        private Integer replicationFactor;
        private Boolean schemaRegistryEnabled;
        private JsonField<String> schemaRegistryUrl = JsonField.missing();
        private JsonField<KafkaSizePresetDto> size = JsonField.missing();
        private String slug;
        private String status;
        private Integer storageSizeGb;
        private JsonField<Boolean> tieredStorage = JsonField.missing();
        private JsonField<String> tokenIssuerEndpoint = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code authorization} property.
         *
         * @param authorization the value
         * @return this builder
         */
        public Builder authorization(KafkaAuthorizationModeDto authorization) {
            this.authorization = authorization;
            return this;
        }

        /**
         * The {@code bootstrap_servers} property.
         *
         * @param bootstrapServers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bootstrapServers(String bootstrapServers) {
            this.bootstrapServers = JsonField.ofNullable(bootstrapServers);
            return this;
        }

        /**
         * The broker count the platform resolves for the cluster (the request's value, else the
         * <code>size</code> preset's, else the legacy one).
         *
         * @param brokerReplicas the value
         * @return this builder
         */
        public Builder brokerReplicas(Integer brokerReplicas) {
            this.brokerReplicas = brokerReplicas;
            return this;
        }

        /**
         * The cluster has not refreshed its access rules for over 2 minutes; past 15 minutes it
         * denies everything. Filled on the detail <code>GET</code> only; <code>false</code> on
         * lists.
         *
         * @param bundleStale the value
         * @return this builder
         */
        public Builder bundleStale(Boolean bundleStale) {
            this.bundleStale = bundleStale;
            return this;
        }

        /**
         * Whether the cluster CA certificate is published (<code>GET .../cluster-ca</code> answers
         * 200). Filled on the detail <code>GET</code> only; <code>false</code> on lists.
         *
         * @param clusterCaAvailable the value
         * @return this builder
         */
        public Builder clusterCaAvailable(Boolean clusterCaAvailable) {
            this.clusterCaAvailable = clusterCaAvailable;
            return this;
        }

        /**
         * The {@code consumer_lag_metrics} property.
         *
         * @param consumerLagMetrics the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder consumerLagMetrics(Boolean consumerLagMetrics) {
            this.consumerLagMetrics = JsonField.ofNullable(consumerLagMetrics);
            return this;
        }

        /**
         * The {@code cpu_limit} property.
         *
         * @param cpuLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuLimit(String cpuLimit) {
            this.cpuLimit = JsonField.ofNullable(cpuLimit);
            return this;
        }

        /**
         * The {@code cpu_request} property.
         *
         * @param cpuRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuRequest(String cpuRequest) {
            this.cpuRequest = JsonField.ofNullable(cpuRequest);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code cruise_control} property.
         *
         * @param cruiseControl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cruiseControl(Boolean cruiseControl) {
            this.cruiseControl = JsonField.ofNullable(cruiseControl);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code effective_volume_backend} property.
         *
         * @param effectiveVolumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveVolumeBackend(EffectiveVolumeBackend effectiveVolumeBackend) {
            this.effectiveVolumeBackend = JsonField.ofNullable(effectiveVolumeBackend);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code egress_status} property.
         *
         * @param egressStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressStatus(WorkloadEgressStatus egressStatus) {
            this.egressStatus = JsonField.ofNullable(egressStatus);
            return this;
        }

        /**
         * The sizing fields the cluster sets explicitly, on top of <code>size</code> (or without
         * one): any of <code>broker_replicas</code>, <code>storage_size_gb</code>, <code>
         * replication_factor</code>, <code>min_insync_replicas</code>, <code>cpu_request</code>,
         * <code>cpu_limit</code>, <code>memory_request</code>, <code>memory_limit</code>. An
         * override wins over the preset, so a cluster with <code>size</code> and a non-empty list
         * is not the preset's size: the console shows it as custom. Choosing a preset clears them.
         *
         * @param explicitSizing the value
         * @return this builder
         */
        public Builder explicitSizing(List<String> explicitSizing) {
            this.explicitSizing = Utils.mutableList(explicitSizing);
            return this;
        }

        /**
         * Adds an item to {@code explicit_sizing}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExplicitSizingItem(String item) {
            if (this.explicitSizing == null) {
                this.explicitSizing = new ArrayList<>();
            }
            this.explicitSizing.add(item);
            return this;
        }

        /**
         * The {@code external_access_mode} property.
         *
         * @param externalAccessMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalAccessMode(KafkaExternalAccessModeDto externalAccessMode) {
            this.externalAccessMode = JsonField.ofNullable(externalAccessMode);
            return this;
        }

        /**
         * The {@code external_bootstrap_servers} property.
         *
         * @param externalBootstrapServers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalBootstrapServers(String externalBootstrapServers) {
            this.externalBootstrapServers = JsonField.ofNullable(externalBootstrapServers);
            return this;
        }

        /**
         * The {@code external_listener} property.
         *
         * @param externalListener the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalListener(KafkaExternalListenerDto externalListener) {
            this.externalListener = JsonField.ofNullable(externalListener);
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code internal_bootstrap_servers} property.
         *
         * @param internalBootstrapServers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder internalBootstrapServers(String internalBootstrapServers) {
            this.internalBootstrapServers = JsonField.ofNullable(internalBootstrapServers);
            return this;
        }

        /**
         * The {@code keycloak_client_id} property.
         *
         * @param keycloakClientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keycloakClientId(String keycloakClientId) {
            this.keycloakClientId = JsonField.ofNullable(keycloakClientId);
            return this;
        }

        /**
         * The {@code memory_limit} property.
         *
         * @param memoryLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryLimit(String memoryLimit) {
            this.memoryLimit = JsonField.ofNullable(memoryLimit);
            return this;
        }

        /**
         * The {@code memory_request} property.
         *
         * @param memoryRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryRequest(String memoryRequest) {
            this.memoryRequest = JsonField.ofNullable(memoryRequest);
            return this;
        }

        /**
         * Resolved like <code>broker_replicas</code>.
         *
         * @param minInsyncReplicas the value
         * @return this builder
         */
        public Builder minInsyncReplicas(Integer minInsyncReplicas) {
            this.minInsyncReplicas = minInsyncReplicas;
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
         * Whether the brokers still run on the legacy <code>brokers</code> node pool. Filled on the
         * detail <code>GET</code> only; <code>false</code> on lists.
         *
         * @param nodePoolLegacy the value
         * @return this builder
         */
        public Builder nodePoolLegacy(Boolean nodePoolLegacy) {
            this.nodePoolLegacy = nodePoolLegacy;
            return this;
        }

        /**
         * The {@code node_pool_migration} property.
         *
         * @param nodePoolMigration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nodePoolMigration(KafkaNodePoolMigrationResponse nodePoolMigration) {
            this.nodePoolMigration = JsonField.ofNullable(nodePoolMigration);
            return this;
        }

        /**
         * The {@code opa_uri} property.
         *
         * @param opaUri the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder opaUri(String opaUri) {
            this.opaUri = JsonField.ofNullable(opaUri);
            return this;
        }

        /**
         * The {@code refreshed_at} property.
         *
         * @param refreshedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refreshedAt(OffsetDateTime refreshedAt) {
            this.refreshedAt = JsonField.ofNullable(refreshedAt);
            return this;
        }

        /**
         * Resolved like <code>broker_replicas</code>.
         *
         * @param replicationFactor the value
         * @return this builder
         */
        public Builder replicationFactor(Integer replicationFactor) {
            this.replicationFactor = replicationFactor;
            return this;
        }

        /**
         * Resolved like <code>broker_replicas</code> (absent: on).
         *
         * @param schemaRegistryEnabled the value
         * @return this builder
         */
        public Builder schemaRegistryEnabled(Boolean schemaRegistryEnabled) {
            this.schemaRegistryEnabled = schemaRegistryEnabled;
            return this;
        }

        /**
         * The {@code schema_registry_url} property.
         *
         * @param schemaRegistryUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schemaRegistryUrl(String schemaRegistryUrl) {
            this.schemaRegistryUrl = JsonField.ofNullable(schemaRegistryUrl);
            return this;
        }

        /**
         * The {@code size} property.
         *
         * @param size the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder size(KafkaSizePresetDto size) {
            this.size = JsonField.ofNullable(size);
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Resolved like <code>broker_replicas</code>.
         *
         * @param storageSizeGb the value
         * @return this builder
         */
        public Builder storageSizeGb(Integer storageSizeGb) {
            this.storageSizeGb = storageSizeGb;
            return this;
        }

        /**
         * The {@code tiered_storage} property.
         *
         * @param tieredStorage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tieredStorage(Boolean tieredStorage) {
            this.tieredStorage = JsonField.ofNullable(tieredStorage);
            return this;
        }

        /**
         * The {@code token_issuer_endpoint} property.
         *
         * @param tokenIssuerEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenIssuerEndpoint(String tokenIssuerEndpoint) {
            this.tokenIssuerEndpoint = JsonField.ofNullable(tokenIssuerEndpoint);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code KafkaHfServiceResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaHfServiceResponse build() {
            Utils.checkRequired(authorization, "authorization");
            Utils.checkRequired(brokerReplicas, "broker_replicas");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(minInsyncReplicas, "min_insync_replicas");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(replicationFactor, "replication_factor");
            Utils.checkRequired(schemaRegistryEnabled, "schema_registry_enabled");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(storageSizeGb, "storage_size_gb");
            Utils.checkRequired(updatedAt, "updated_at");
            return new KafkaHfServiceResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaHfServiceResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaHfServiceResponse fromJson(String json) {
        return Utils.parse(json, KafkaHfServiceResponse.class);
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
