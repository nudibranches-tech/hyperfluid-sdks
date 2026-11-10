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
import java.util.Collections;
import java.util.LinkedHashMap;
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
    @JsonProperty("bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bootstrapServers = JsonField.missing();

    @JsonProperty("broker_replicas")
    private Integer brokerReplicas;

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("effective_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();

    @JsonProperty("external_bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalBootstrapServers = JsonField.missing();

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

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("status")
    private String status;

    @JsonProperty("storage_size_gb")
    private Integer storageSizeGb;

    @JsonProperty("token_issuer_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tokenIssuerEndpoint = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaHfServiceResponse() {}

    private KafkaHfServiceResponse(Builder builder) {
        this.bootstrapServers = builder.bootstrapServers;
        this.brokerReplicas = builder.brokerReplicas;
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.effectiveVolumeBackend = builder.effectiveVolumeBackend;
        this.externalBootstrapServers = builder.externalBootstrapServers;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.internalBootstrapServers = builder.internalBootstrapServers;
        this.keycloakClientId = builder.keycloakClientId;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequest = builder.memoryRequest;
        this.minInsyncReplicas = builder.minInsyncReplicas;
        this.name = builder.name;
        this.opaUri = builder.opaUri;
        this.refreshedAt = builder.refreshedAt;
        this.replicationFactor = builder.replicationFactor;
        this.schemaRegistryEnabled = builder.schemaRegistryEnabled;
        this.schemaRegistryUrl = builder.schemaRegistryUrl;
        this.slug = builder.slug;
        this.status = builder.status;
        this.storageSizeGb = builder.storageSizeGb;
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
        builder.bootstrapServers = bootstrapServers;
        builder.brokerReplicas = brokerReplicas;
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.effectiveVolumeBackend = effectiveVolumeBackend;
        builder.externalBootstrapServers = externalBootstrapServers;
        builder.harborId = harborId;
        builder.id = id;
        builder.internalBootstrapServers = internalBootstrapServers;
        builder.keycloakClientId = keycloakClientId;
        builder.memoryLimit = memoryLimit;
        builder.memoryRequest = memoryRequest;
        builder.minInsyncReplicas = minInsyncReplicas;
        builder.name = name;
        builder.opaUri = opaUri;
        builder.refreshedAt = refreshedAt;
        builder.replicationFactor = replicationFactor;
        builder.schemaRegistryEnabled = schemaRegistryEnabled;
        builder.schemaRegistryUrl = schemaRegistryUrl;
        builder.slug = slug;
        builder.status = status;
        builder.storageSizeGb = storageSizeGb;
        builder.tokenIssuerEndpoint = tokenIssuerEndpoint;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code broker_replicas} property.
     *
     * @return the value, never null
     */
    public Integer brokerReplicas() {
        return Utils.required(brokerReplicas, "broker_replicas");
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
     * The {@code external_bootstrap_servers} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalBootstrapServers() {
        return externalBootstrapServers.asOptional();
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
     * The {@code min_insync_replicas} property.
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
     * The {@code replication_factor} property.
     *
     * @return the value, never null
     */
    public Integer replicationFactor() {
        return Utils.required(replicationFactor, "replication_factor");
    }

    /**
     * The {@code schema_registry_enabled} property.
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
     * The {@code storage_size_gb} property.
     *
     * @return the value, never null
     */
    public Integer storageSizeGb() {
        return Utils.required(storageSizeGb, "storage_size_gb");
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
        return Objects.equals(bootstrapServers, that.bootstrapServers)
                && Objects.equals(brokerReplicas, that.brokerReplicas)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(effectiveVolumeBackend, that.effectiveVolumeBackend)
                && Objects.equals(externalBootstrapServers, that.externalBootstrapServers)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(internalBootstrapServers, that.internalBootstrapServers)
                && Objects.equals(keycloakClientId, that.keycloakClientId)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(minInsyncReplicas, that.minInsyncReplicas)
                && Objects.equals(name, that.name)
                && Objects.equals(opaUri, that.opaUri)
                && Objects.equals(refreshedAt, that.refreshedAt)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(schemaRegistryEnabled, that.schemaRegistryEnabled)
                && Objects.equals(schemaRegistryUrl, that.schemaRegistryUrl)
                && Objects.equals(slug, that.slug)
                && Objects.equals(status, that.status)
                && Objects.equals(storageSizeGb, that.storageSizeGb)
                && Objects.equals(tokenIssuerEndpoint, that.tokenIssuerEndpoint)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bootstrapServers,
                brokerReplicas,
                cpuLimit,
                cpuRequest,
                createdAt,
                description,
                effectiveVolumeBackend,
                externalBootstrapServers,
                harborId,
                id,
                internalBootstrapServers,
                keycloakClientId,
                memoryLimit,
                memoryRequest,
                minInsyncReplicas,
                name,
                opaUri,
                refreshedAt,
                replicationFactor,
                schemaRegistryEnabled,
                schemaRegistryUrl,
                slug,
                status,
                storageSizeGb,
                tokenIssuerEndpoint,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaHfServiceResponse{"
                + "bootstrapServers="
                + bootstrapServers
                + ", brokerReplicas="
                + brokerReplicas
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", effectiveVolumeBackend="
                + effectiveVolumeBackend
                + ", externalBootstrapServers="
                + externalBootstrapServers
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
                + ", slug="
                + slug
                + ", status="
                + status
                + ", storageSizeGb="
                + storageSizeGb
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
        private JsonField<String> bootstrapServers = JsonField.missing();
        private Integer brokerReplicas;
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private OffsetDateTime createdAt;
        private String description;
        private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();
        private JsonField<String> externalBootstrapServers = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private JsonField<String> internalBootstrapServers = JsonField.missing();
        private JsonField<String> keycloakClientId = JsonField.missing();
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private Integer minInsyncReplicas;
        private String name;
        private JsonField<String> opaUri = JsonField.missing();
        private JsonField<OffsetDateTime> refreshedAt = JsonField.missing();
        private Integer replicationFactor;
        private Boolean schemaRegistryEnabled;
        private JsonField<String> schemaRegistryUrl = JsonField.missing();
        private String slug;
        private String status;
        private Integer storageSizeGb;
        private JsonField<String> tokenIssuerEndpoint = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code broker_replicas} property.
         *
         * @param brokerReplicas the value
         * @return this builder
         */
        public Builder brokerReplicas(Integer brokerReplicas) {
            this.brokerReplicas = brokerReplicas;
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
         * The {@code min_insync_replicas} property.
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
         * The {@code replication_factor} property.
         *
         * @param replicationFactor the value
         * @return this builder
         */
        public Builder replicationFactor(Integer replicationFactor) {
            this.replicationFactor = replicationFactor;
            return this;
        }

        /**
         * The {@code schema_registry_enabled} property.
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
         * The {@code storage_size_gb} property.
         *
         * @param storageSizeGb the value
         * @return this builder
         */
        public Builder storageSizeGb(Integer storageSizeGb) {
            this.storageSizeGb = storageSizeGb;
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
