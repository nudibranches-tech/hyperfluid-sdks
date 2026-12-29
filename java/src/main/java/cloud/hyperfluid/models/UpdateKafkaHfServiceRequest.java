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
 * A field left out is left alone; a JSON <code>null</code> on a resource field clears its override.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateKafkaHfServiceRequest {
    @JsonProperty("authorization")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaAuthorizationModeDto> authorization = JsonField.missing();

    @JsonProperty("broker_replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> brokerReplicas = JsonField.missing();

    @JsonProperty("consumer_lag_metrics")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> consumerLagMetrics = JsonField.missing();

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("cruise_control")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> cruiseControl = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("external_access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaExternalAccessDto> externalAccess = JsonField.missing();

    @JsonProperty("force")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> force = JsonField.missing();

    @JsonProperty("memory_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryLimit = JsonField.missing();

    @JsonProperty("memory_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryRequest = JsonField.missing();

    @JsonProperty("min_insync_replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> minInsyncReplicas = JsonField.missing();

    @JsonProperty("replication_factor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicationFactor = JsonField.missing();

    @JsonProperty("schema_registry_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> schemaRegistryEnabled = JsonField.missing();

    @JsonProperty("size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaSizePresetDto> size = JsonField.missing();

    @JsonProperty("sleep_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> sleepMode = JsonField.missing();

    @JsonProperty("storage_size_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> storageSizeGb = JsonField.missing();

    @JsonProperty("tiered_storage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> tieredStorage = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateKafkaHfServiceRequest() {}

    private UpdateKafkaHfServiceRequest(Builder builder) {
        this.authorization = builder.authorization;
        this.brokerReplicas = builder.brokerReplicas;
        this.consumerLagMetrics = builder.consumerLagMetrics;
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.cruiseControl = builder.cruiseControl;
        this.description = builder.description;
        this.egress = builder.egress;
        this.externalAccess = builder.externalAccess;
        this.force = builder.force;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequest = builder.memoryRequest;
        this.minInsyncReplicas = builder.minInsyncReplicas;
        this.replicationFactor = builder.replicationFactor;
        this.schemaRegistryEnabled = builder.schemaRegistryEnabled;
        this.size = builder.size;
        this.sleepMode = builder.sleepMode;
        this.storageSizeGb = builder.storageSizeGb;
        this.tieredStorage = builder.tieredStorage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateKafkaHfServiceRequest}.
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
        builder.brokerReplicas = brokerReplicas;
        builder.consumerLagMetrics = consumerLagMetrics;
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.cruiseControl = cruiseControl;
        builder.description = description;
        builder.egress = egress;
        builder.externalAccess = externalAccess;
        builder.force = force;
        builder.memoryLimit = memoryLimit;
        builder.memoryRequest = memoryRequest;
        builder.minInsyncReplicas = minInsyncReplicas;
        builder.replicationFactor = replicationFactor;
        builder.schemaRegistryEnabled = schemaRegistryEnabled;
        builder.size = size;
        builder.sleepMode = sleepMode;
        builder.storageSizeGb = storageSizeGb;
        builder.tieredStorage = tieredStorage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code authorization} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaAuthorizationModeDto> authorization() {
        return authorization.asOptional();
    }

    /**
     * The {@code broker_replicas} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> brokerReplicas() {
        return brokerReplicas.asOptional();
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
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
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
     * The {@code external_access} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaExternalAccessDto> externalAccess() {
        return externalAccess.asOptional();
    }

    /**
     * Switches to <code>grants</code> although principals other than the cluster's own service
     * accounts used it in the last 7 days (they lose access). Not stored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> force() {
        return force.asOptional();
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
     * @return the value, empty when unset or null
     */
    public Optional<Integer> minInsyncReplicas() {
        return minInsyncReplicas.asOptional();
    }

    /**
     * The {@code replication_factor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicationFactor() {
        return replicationFactor.asOptional();
    }

    /**
     * The {@code schema_registry_enabled} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> schemaRegistryEnabled() {
        return schemaRegistryEnabled.asOptional();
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
     * <code>true</code> puts the cluster to sleep (409 <code>KAFKA_SLEEP_BLOCKED_BY_CDC</code>
     * while a running postgres-cdc connector uses it, 409 <code>
     * KAFKA_NODE_POOL_MIGRATION_IN_PROGRESS</code> during a node pool migration); <code>false
     * </code> wakes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> sleepMode() {
        return sleepMode.asOptional();
    }

    /**
     * The {@code storage_size_gb} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> storageSizeGb() {
        return storageSizeGb.asOptional();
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
        UpdateKafkaHfServiceRequest that = (UpdateKafkaHfServiceRequest) o;
        return Objects.equals(authorization, that.authorization)
                && Objects.equals(brokerReplicas, that.brokerReplicas)
                && Objects.equals(consumerLagMetrics, that.consumerLagMetrics)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(cruiseControl, that.cruiseControl)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(externalAccess, that.externalAccess)
                && Objects.equals(force, that.force)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(minInsyncReplicas, that.minInsyncReplicas)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(schemaRegistryEnabled, that.schemaRegistryEnabled)
                && Objects.equals(size, that.size)
                && Objects.equals(sleepMode, that.sleepMode)
                && Objects.equals(storageSizeGb, that.storageSizeGb)
                && Objects.equals(tieredStorage, that.tieredStorage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                authorization,
                brokerReplicas,
                consumerLagMetrics,
                cpuLimit,
                cpuRequest,
                cruiseControl,
                description,
                egress,
                externalAccess,
                force,
                memoryLimit,
                memoryRequest,
                minInsyncReplicas,
                replicationFactor,
                schemaRegistryEnabled,
                size,
                sleepMode,
                storageSizeGb,
                tieredStorage,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateKafkaHfServiceRequest{"
                + "authorization="
                + authorization
                + ", brokerReplicas="
                + brokerReplicas
                + ", consumerLagMetrics="
                + consumerLagMetrics
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", cruiseControl="
                + cruiseControl
                + ", description="
                + description
                + ", egress="
                + egress
                + ", externalAccess="
                + externalAccess
                + ", force="
                + force
                + ", memoryLimit="
                + memoryLimit
                + ", memoryRequest="
                + memoryRequest
                + ", minInsyncReplicas="
                + minInsyncReplicas
                + ", replicationFactor="
                + replicationFactor
                + ", schemaRegistryEnabled="
                + schemaRegistryEnabled
                + ", size="
                + size
                + ", sleepMode="
                + sleepMode
                + ", storageSizeGb="
                + storageSizeGb
                + ", tieredStorage="
                + tieredStorage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateKafkaHfServiceRequest}. */
    public static final class Builder {
        private JsonField<KafkaAuthorizationModeDto> authorization = JsonField.missing();
        private JsonField<Integer> brokerReplicas = JsonField.missing();
        private JsonField<Boolean> consumerLagMetrics = JsonField.missing();
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private JsonField<Boolean> cruiseControl = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<KafkaExternalAccessDto> externalAccess = JsonField.missing();
        private JsonField<Boolean> force = JsonField.missing();
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private JsonField<Integer> minInsyncReplicas = JsonField.missing();
        private JsonField<Integer> replicationFactor = JsonField.missing();
        private JsonField<Boolean> schemaRegistryEnabled = JsonField.missing();
        private JsonField<KafkaSizePresetDto> size = JsonField.missing();
        private JsonField<Boolean> sleepMode = JsonField.missing();
        private JsonField<Integer> storageSizeGb = JsonField.missing();
        private JsonField<Boolean> tieredStorage = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code authorization} property.
         *
         * @param authorization the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder authorization(KafkaAuthorizationModeDto authorization) {
            this.authorization = JsonField.ofNullable(authorization);
            return this;
        }

        /**
         * The {@code broker_replicas} property.
         *
         * @param brokerReplicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder brokerReplicas(Integer brokerReplicas) {
            this.brokerReplicas = JsonField.ofNullable(brokerReplicas);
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
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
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
         * The {@code external_access} property.
         *
         * @param externalAccess the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalAccess(KafkaExternalAccessDto externalAccess) {
            this.externalAccess = JsonField.ofNullable(externalAccess);
            return this;
        }

        /**
         * Switches to <code>grants</code> although principals other than the cluster's own service
         * accounts used it in the last 7 days (they lose access). Not stored.
         *
         * @param force the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder force(Boolean force) {
            this.force = JsonField.ofNullable(force);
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
         * @param minInsyncReplicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minInsyncReplicas(Integer minInsyncReplicas) {
            this.minInsyncReplicas = JsonField.ofNullable(minInsyncReplicas);
            return this;
        }

        /**
         * The {@code replication_factor} property.
         *
         * @param replicationFactor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicationFactor(Integer replicationFactor) {
            this.replicationFactor = JsonField.ofNullable(replicationFactor);
            return this;
        }

        /**
         * The {@code schema_registry_enabled} property.
         *
         * @param schemaRegistryEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schemaRegistryEnabled(Boolean schemaRegistryEnabled) {
            this.schemaRegistryEnabled = JsonField.ofNullable(schemaRegistryEnabled);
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
         * <code>true</code> puts the cluster to sleep (409 <code>KAFKA_SLEEP_BLOCKED_BY_CDC</code>
         * while a running postgres-cdc connector uses it, 409 <code>
         * KAFKA_NODE_POOL_MIGRATION_IN_PROGRESS</code> during a node pool migration); <code>false
         * </code> wakes it.
         *
         * @param sleepMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sleepMode(Boolean sleepMode) {
            this.sleepMode = JsonField.ofNullable(sleepMode);
            return this;
        }

        /**
         * The {@code storage_size_gb} property.
         *
         * @param storageSizeGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageSizeGb(Integer storageSizeGb) {
            this.storageSizeGb = JsonField.ofNullable(storageSizeGb);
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
         * The {@code UpdateKafkaHfServiceRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateKafkaHfServiceRequest build() {
            return new UpdateKafkaHfServiceRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateKafkaHfServiceRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateKafkaHfServiceRequest fromJson(String json) {
        return Utils.parse(json, UpdateKafkaHfServiceRequest.class);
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
