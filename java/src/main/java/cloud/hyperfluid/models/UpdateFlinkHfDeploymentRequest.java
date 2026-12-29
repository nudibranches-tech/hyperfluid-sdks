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

/**
 * A change to a deployment. Every field that is present replaces the stored one, and an explicit
 * <code>null</code> on <code>autoscaler</code> or <code>savepoints</code> removes it; <code>mode
 * </code>, the Flink version and the image cannot change (a new version goes through the <code>
 * upgrade_version</code> action, H32).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateFlinkHfDeploymentRequest {
    @JsonProperty("autoscaler")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkAutoscalerDto> autoscaler = JsonField.missing();

    @JsonProperty("iceberg_catalogs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<FlinkIcebergCatalogDto>> icebergCatalogs = JsonField.missing();

    @JsonProperty("job")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkJobDto> job = JsonField.missing();

    @JsonProperty("job_manager")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkResourcesDto> jobManager = JsonField.missing();

    @JsonProperty("kafka_clients")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<FlinkKafkaClientDto>> kafkaClients = JsonField.missing();

    @JsonProperty("postgres")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<FlinkPostgresDto>> postgres = JsonField.missing();

    @JsonProperty("savepoints")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkSavepointPolicyDto> savepoints = JsonField.missing();

    @JsonProperty("task_manager")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkTaskManagerDto> taskManager = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateFlinkHfDeploymentRequest() {}

    private UpdateFlinkHfDeploymentRequest(Builder builder) {
        this.autoscaler = builder.autoscaler;
        this.icebergCatalogs = builder.icebergCatalogs.map(Utils::copyList);
        this.job = builder.job;
        this.jobManager = builder.jobManager;
        this.kafkaClients = builder.kafkaClients.map(Utils::copyList);
        this.postgres = builder.postgres.map(Utils::copyList);
        this.savepoints = builder.savepoints;
        this.taskManager = builder.taskManager;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateFlinkHfDeploymentRequest}.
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
        builder.autoscaler = autoscaler;
        builder.icebergCatalogs = icebergCatalogs.map(Utils::mutableList);
        builder.job = job;
        builder.jobManager = jobManager;
        builder.kafkaClients = kafkaClients.map(Utils::mutableList);
        builder.postgres = postgres.map(Utils::mutableList);
        builder.savepoints = savepoints;
        builder.taskManager = taskManager;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code autoscaler} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkAutoscalerDto> autoscaler() {
        return autoscaler.asOptional();
    }

    /**
     * The {@code iceberg_catalogs} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<FlinkIcebergCatalogDto>> icebergCatalogs() {
        return icebergCatalogs.asOptional();
    }

    /**
     * The {@code job} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkJobDto> job() {
        return job.asOptional();
    }

    /**
     * The {@code job_manager} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkResourcesDto> jobManager() {
        return jobManager.asOptional();
    }

    /**
     * The {@code kafka_clients} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<FlinkKafkaClientDto>> kafkaClients() {
        return kafkaClients.asOptional();
    }

    /**
     * The {@code postgres} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<FlinkPostgresDto>> postgres() {
        return postgres.asOptional();
    }

    /**
     * The {@code savepoints} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkSavepointPolicyDto> savepoints() {
        return savepoints.asOptional();
    }

    /**
     * The {@code task_manager} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkTaskManagerDto> taskManager() {
        return taskManager.asOptional();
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
        UpdateFlinkHfDeploymentRequest that = (UpdateFlinkHfDeploymentRequest) o;
        return Objects.equals(autoscaler, that.autoscaler)
                && Objects.equals(icebergCatalogs, that.icebergCatalogs)
                && Objects.equals(job, that.job)
                && Objects.equals(jobManager, that.jobManager)
                && Objects.equals(kafkaClients, that.kafkaClients)
                && Objects.equals(postgres, that.postgres)
                && Objects.equals(savepoints, that.savepoints)
                && Objects.equals(taskManager, that.taskManager)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoscaler,
                icebergCatalogs,
                job,
                jobManager,
                kafkaClients,
                postgres,
                savepoints,
                taskManager,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateFlinkHfDeploymentRequest{"
                + "autoscaler="
                + autoscaler
                + ", icebergCatalogs="
                + icebergCatalogs
                + ", job="
                + job
                + ", jobManager="
                + jobManager
                + ", kafkaClients="
                + kafkaClients
                + ", postgres="
                + postgres
                + ", savepoints="
                + savepoints
                + ", taskManager="
                + taskManager
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateFlinkHfDeploymentRequest}. */
    public static final class Builder {
        private JsonField<FlinkAutoscalerDto> autoscaler = JsonField.missing();
        private JsonField<List<FlinkIcebergCatalogDto>> icebergCatalogs = JsonField.missing();
        private JsonField<FlinkJobDto> job = JsonField.missing();
        private JsonField<FlinkResourcesDto> jobManager = JsonField.missing();
        private JsonField<List<FlinkKafkaClientDto>> kafkaClients = JsonField.missing();
        private JsonField<List<FlinkPostgresDto>> postgres = JsonField.missing();
        private JsonField<FlinkSavepointPolicyDto> savepoints = JsonField.missing();
        private JsonField<FlinkTaskManagerDto> taskManager = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code autoscaler} property.
         *
         * @param autoscaler the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoscaler(FlinkAutoscalerDto autoscaler) {
            this.autoscaler = JsonField.ofNullable(autoscaler);
            return this;
        }

        /**
         * The {@code iceberg_catalogs} property.
         *
         * @param icebergCatalogs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder icebergCatalogs(List<FlinkIcebergCatalogDto> icebergCatalogs) {
            this.icebergCatalogs = JsonField.ofNullable(Utils.mutableList(icebergCatalogs));
            return this;
        }

        /**
         * Adds an item to {@code iceberg_catalogs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIcebergCatalogsItem(FlinkIcebergCatalogDto item) {
            List<FlinkIcebergCatalogDto> items = this.icebergCatalogs.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.icebergCatalogs = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code job} property.
         *
         * @param job the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder job(FlinkJobDto job) {
            this.job = JsonField.ofNullable(job);
            return this;
        }

        /**
         * The {@code job_manager} property.
         *
         * @param jobManager the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder jobManager(FlinkResourcesDto jobManager) {
            this.jobManager = JsonField.ofNullable(jobManager);
            return this;
        }

        /**
         * The {@code kafka_clients} property.
         *
         * @param kafkaClients the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kafkaClients(List<FlinkKafkaClientDto> kafkaClients) {
            this.kafkaClients = JsonField.ofNullable(Utils.mutableList(kafkaClients));
            return this;
        }

        /**
         * Adds an item to {@code kafka_clients}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKafkaClientsItem(FlinkKafkaClientDto item) {
            List<FlinkKafkaClientDto> items = this.kafkaClients.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.kafkaClients = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code postgres} property.
         *
         * @param postgres the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder postgres(List<FlinkPostgresDto> postgres) {
            this.postgres = JsonField.ofNullable(Utils.mutableList(postgres));
            return this;
        }

        /**
         * Adds an item to {@code postgres}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPostgresItem(FlinkPostgresDto item) {
            List<FlinkPostgresDto> items = this.postgres.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.postgres = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code savepoints} property.
         *
         * @param savepoints the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder savepoints(FlinkSavepointPolicyDto savepoints) {
            this.savepoints = JsonField.ofNullable(savepoints);
            return this;
        }

        /**
         * The {@code task_manager} property.
         *
         * @param taskManager the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskManager(FlinkTaskManagerDto taskManager) {
            this.taskManager = JsonField.ofNullable(taskManager);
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
         * The {@code UpdateFlinkHfDeploymentRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateFlinkHfDeploymentRequest build() {
            return new UpdateFlinkHfDeploymentRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateFlinkHfDeploymentRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateFlinkHfDeploymentRequest fromJson(String json) {
        return Utils.parse(json, UpdateFlinkHfDeploymentRequest.class);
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
