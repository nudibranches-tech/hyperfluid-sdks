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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateKafkaHfServiceRequest {
    @JsonProperty("broker_replicas")
    private Integer brokerReplicas;

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("description")
    private String description;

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

    @JsonProperty("replication_factor")
    private Integer replicationFactor;

    @JsonProperty("schema_registry_enabled")
    private Boolean schemaRegistryEnabled;

    @JsonProperty("storage_size_gb")
    private Integer storageSizeGb;

    @JsonProperty("volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackend = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateKafkaHfServiceRequest() {}

    private CreateKafkaHfServiceRequest(Builder builder) {
        this.brokerReplicas = builder.brokerReplicas;
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.description = builder.description;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequest = builder.memoryRequest;
        this.minInsyncReplicas = builder.minInsyncReplicas;
        this.name = builder.name;
        this.replicationFactor = builder.replicationFactor;
        this.schemaRegistryEnabled = builder.schemaRegistryEnabled;
        this.storageSizeGb = builder.storageSizeGb;
        this.volumeBackend = builder.volumeBackend;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateKafkaHfServiceRequest}.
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
        builder.brokerReplicas = brokerReplicas;
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.description = description;
        builder.memoryLimit = memoryLimit;
        builder.memoryRequest = memoryRequest;
        builder.minInsyncReplicas = minInsyncReplicas;
        builder.name = name;
        builder.replicationFactor = replicationFactor;
        builder.schemaRegistryEnabled = schemaRegistryEnabled;
        builder.storageSizeGb = storageSizeGb;
        builder.volumeBackend = volumeBackend;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code broker_replicas} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> brokerReplicas() {
        return Optional.ofNullable(brokerReplicas);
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
     * The {@code description} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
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
     * @return the value, empty when unset
     */
    public Optional<Integer> minInsyncReplicas() {
        return Optional.ofNullable(minInsyncReplicas);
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
     * The {@code replication_factor} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> replicationFactor() {
        return Optional.ofNullable(replicationFactor);
    }

    /**
     * The {@code schema_registry_enabled} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> schemaRegistryEnabled() {
        return Optional.ofNullable(schemaRegistryEnabled);
    }

    /**
     * The {@code storage_size_gb} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> storageSizeGb() {
        return Optional.ofNullable(storageSizeGb);
    }

    /**
     * Volume backend (a <code>VolumeBackend</code> id, from <code>
     * GET /organizations/{id}/volume-backends?product=Kafka</code>) the brokers' volumes sit on.
     * Absent, the platform resolves the default when the cluster is reconciled and nothing is
     * stored in the KafkaHFService spec. <code>403</code> when the backend is not granted to the
     * environment, <code>422</code> when it is not ready or cannot serve a <code>ReadWriteOnce
     * </code> filesystem volume.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackend() {
        return volumeBackend.asOptional();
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
        CreateKafkaHfServiceRequest that = (CreateKafkaHfServiceRequest) o;
        return Objects.equals(brokerReplicas, that.brokerReplicas)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(description, that.description)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(minInsyncReplicas, that.minInsyncReplicas)
                && Objects.equals(name, that.name)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(schemaRegistryEnabled, that.schemaRegistryEnabled)
                && Objects.equals(storageSizeGb, that.storageSizeGb)
                && Objects.equals(volumeBackend, that.volumeBackend)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                brokerReplicas,
                cpuLimit,
                cpuRequest,
                description,
                memoryLimit,
                memoryRequest,
                minInsyncReplicas,
                name,
                replicationFactor,
                schemaRegistryEnabled,
                storageSizeGb,
                volumeBackend,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateKafkaHfServiceRequest{"
                + "brokerReplicas="
                + brokerReplicas
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", description="
                + description
                + ", memoryLimit="
                + memoryLimit
                + ", memoryRequest="
                + memoryRequest
                + ", minInsyncReplicas="
                + minInsyncReplicas
                + ", name="
                + name
                + ", replicationFactor="
                + replicationFactor
                + ", schemaRegistryEnabled="
                + schemaRegistryEnabled
                + ", storageSizeGb="
                + storageSizeGb
                + ", volumeBackend="
                + volumeBackend
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateKafkaHfServiceRequest}. */
    public static final class Builder {
        private Integer brokerReplicas;
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private String description;
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private Integer minInsyncReplicas;
        private String name;
        private Integer replicationFactor;
        private Boolean schemaRegistryEnabled;
        private Integer storageSizeGb;
        private JsonField<String> volumeBackend = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * Volume backend (a <code>VolumeBackend</code> id, from <code>
         * GET /organizations/{id}/volume-backends?product=Kafka</code>) the brokers' volumes sit
         * on. Absent, the platform resolves the default when the cluster is reconciled and nothing
         * is stored in the KafkaHFService spec. <code>403</code> when the backend is not granted to
         * the environment, <code>422</code> when it is not ready or cannot serve a <code>
         * ReadWriteOnce</code> filesystem volume.
         *
         * @param volumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackend(String volumeBackend) {
            this.volumeBackend = JsonField.ofNullable(volumeBackend);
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
         * The {@code CreateKafkaHfServiceRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateKafkaHfServiceRequest build() {
            Utils.checkRequired(name, "name");
            return new CreateKafkaHfServiceRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateKafkaHfServiceRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateKafkaHfServiceRequest fromJson(String json) {
        return Utils.parse(json, CreateKafkaHfServiceRequest.class);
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
