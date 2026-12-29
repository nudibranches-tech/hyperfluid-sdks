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
 * What a deployment asks for. Stored verbatim as the row's <code>spec</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkDeploymentSpecDto {
    @JsonProperty("autoscaler")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkAutoscalerDto> autoscaler = JsonField.missing();

    @JsonProperty("flink_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> flinkVersion = JsonField.missing();

    @JsonProperty("iceberg_catalogs")
    private List<FlinkIcebergCatalogDto> icebergCatalogs;

    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> image = JsonField.missing();

    @JsonProperty("job")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkJobDto> job = JsonField.missing();

    @JsonProperty("job_manager")
    private FlinkResourcesDto jobManager;

    @JsonProperty("kafka_clients")
    private List<FlinkKafkaClientDto> kafkaClients;

    @JsonProperty("mode")
    private FlinkDeploymentModeDto mode;

    @JsonProperty("postgres")
    private List<FlinkPostgresDto> postgres;

    @JsonProperty("savepoints")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkSavepointPolicyDto> savepoints = JsonField.missing();

    @JsonProperty("sql_gateway")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> sqlGateway = JsonField.missing();

    @JsonProperty("task_manager")
    private FlinkTaskManagerDto taskManager;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkDeploymentSpecDto() {}

    private FlinkDeploymentSpecDto(Builder builder) {
        this.autoscaler = builder.autoscaler;
        this.flinkVersion = builder.flinkVersion;
        this.icebergCatalogs = Utils.copyList(builder.icebergCatalogs);
        this.image = builder.image;
        this.job = builder.job;
        this.jobManager = builder.jobManager;
        this.kafkaClients = Utils.copyList(builder.kafkaClients);
        this.mode = builder.mode;
        this.postgres = Utils.copyList(builder.postgres);
        this.savepoints = builder.savepoints;
        this.sqlGateway = builder.sqlGateway;
        this.taskManager = builder.taskManager;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkDeploymentSpecDto}.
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
        builder.flinkVersion = flinkVersion;
        builder.icebergCatalogs = Utils.mutableList(icebergCatalogs);
        builder.image = image;
        builder.job = job;
        builder.jobManager = jobManager;
        builder.kafkaClients = Utils.mutableList(kafkaClients);
        builder.mode = mode;
        builder.postgres = Utils.mutableList(postgres);
        builder.savepoints = savepoints;
        builder.sqlGateway = sqlGateway;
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
     * A Flink version (<code>v2_2</code>). Absent: the platform's, resolved by the platform and
     * then kept for the life of the deployment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> flinkVersion() {
        return flinkVersion.asOptional();
    }

    /**
     * The {@code iceberg_catalogs} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<FlinkIcebergCatalogDto>> icebergCatalogs() {
        return Optional.ofNullable(icebergCatalogs);
    }

    /**
     * Needs <code>flink_version</code>. Absent: the platform's image of the version.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> image() {
        return image.asOptional();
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
     * @return the value, never null
     */
    public FlinkResourcesDto jobManager() {
        return Utils.required(jobManager, "job_manager");
    }

    /**
     * The {@code kafka_clients} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<FlinkKafkaClientDto>> kafkaClients() {
        return Optional.ofNullable(kafkaClients);
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public FlinkDeploymentModeDto mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The {@code postgres} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<FlinkPostgresDto>> postgres() {
        return Optional.ofNullable(postgres);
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
     * A <code>session</code> deployment only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> sqlGateway() {
        return sqlGateway.asOptional();
    }

    /**
     * The {@code task_manager} property.
     *
     * @return the value, never null
     */
    public FlinkTaskManagerDto taskManager() {
        return Utils.required(taskManager, "task_manager");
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
        FlinkDeploymentSpecDto that = (FlinkDeploymentSpecDto) o;
        return Objects.equals(autoscaler, that.autoscaler)
                && Objects.equals(flinkVersion, that.flinkVersion)
                && Objects.equals(icebergCatalogs, that.icebergCatalogs)
                && Objects.equals(image, that.image)
                && Objects.equals(job, that.job)
                && Objects.equals(jobManager, that.jobManager)
                && Objects.equals(kafkaClients, that.kafkaClients)
                && Objects.equals(mode, that.mode)
                && Objects.equals(postgres, that.postgres)
                && Objects.equals(savepoints, that.savepoints)
                && Objects.equals(sqlGateway, that.sqlGateway)
                && Objects.equals(taskManager, that.taskManager)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoscaler,
                flinkVersion,
                icebergCatalogs,
                image,
                job,
                jobManager,
                kafkaClients,
                mode,
                postgres,
                savepoints,
                sqlGateway,
                taskManager,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkDeploymentSpecDto{"
                + "autoscaler="
                + autoscaler
                + ", flinkVersion="
                + flinkVersion
                + ", icebergCatalogs="
                + icebergCatalogs
                + ", image="
                + image
                + ", job="
                + job
                + ", jobManager="
                + jobManager
                + ", kafkaClients="
                + kafkaClients
                + ", mode="
                + mode
                + ", postgres="
                + postgres
                + ", savepoints="
                + savepoints
                + ", sqlGateway="
                + sqlGateway
                + ", taskManager="
                + taskManager
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkDeploymentSpecDto}. */
    public static final class Builder {
        private JsonField<FlinkAutoscalerDto> autoscaler = JsonField.missing();
        private JsonField<String> flinkVersion = JsonField.missing();
        private List<FlinkIcebergCatalogDto> icebergCatalogs;
        private JsonField<String> image = JsonField.missing();
        private JsonField<FlinkJobDto> job = JsonField.missing();
        private FlinkResourcesDto jobManager;
        private List<FlinkKafkaClientDto> kafkaClients;
        private FlinkDeploymentModeDto mode;
        private List<FlinkPostgresDto> postgres;
        private JsonField<FlinkSavepointPolicyDto> savepoints = JsonField.missing();
        private JsonField<Boolean> sqlGateway = JsonField.missing();
        private FlinkTaskManagerDto taskManager;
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
         * A Flink version (<code>v2_2</code>). Absent: the platform's, resolved by the platform and
         * then kept for the life of the deployment.
         *
         * @param flinkVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder flinkVersion(String flinkVersion) {
            this.flinkVersion = JsonField.ofNullable(flinkVersion);
            return this;
        }

        /**
         * The {@code iceberg_catalogs} property.
         *
         * @param icebergCatalogs the value
         * @return this builder
         */
        public Builder icebergCatalogs(List<FlinkIcebergCatalogDto> icebergCatalogs) {
            this.icebergCatalogs = Utils.mutableList(icebergCatalogs);
            return this;
        }

        /**
         * Adds an item to {@code iceberg_catalogs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIcebergCatalogsItem(FlinkIcebergCatalogDto item) {
            if (this.icebergCatalogs == null) {
                this.icebergCatalogs = new ArrayList<>();
            }
            this.icebergCatalogs.add(item);
            return this;
        }

        /**
         * Needs <code>flink_version</code>. Absent: the platform's image of the version.
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(String image) {
            this.image = JsonField.ofNullable(image);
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
         * @param jobManager the value
         * @return this builder
         */
        public Builder jobManager(FlinkResourcesDto jobManager) {
            this.jobManager = jobManager;
            return this;
        }

        /**
         * The {@code kafka_clients} property.
         *
         * @param kafkaClients the value
         * @return this builder
         */
        public Builder kafkaClients(List<FlinkKafkaClientDto> kafkaClients) {
            this.kafkaClients = Utils.mutableList(kafkaClients);
            return this;
        }

        /**
         * Adds an item to {@code kafka_clients}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKafkaClientsItem(FlinkKafkaClientDto item) {
            if (this.kafkaClients == null) {
                this.kafkaClients = new ArrayList<>();
            }
            this.kafkaClients.add(item);
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(FlinkDeploymentModeDto mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The {@code postgres} property.
         *
         * @param postgres the value
         * @return this builder
         */
        public Builder postgres(List<FlinkPostgresDto> postgres) {
            this.postgres = Utils.mutableList(postgres);
            return this;
        }

        /**
         * Adds an item to {@code postgres}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPostgresItem(FlinkPostgresDto item) {
            if (this.postgres == null) {
                this.postgres = new ArrayList<>();
            }
            this.postgres.add(item);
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
         * A <code>session</code> deployment only.
         *
         * @param sqlGateway the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sqlGateway(Boolean sqlGateway) {
            this.sqlGateway = JsonField.ofNullable(sqlGateway);
            return this;
        }

        /**
         * The {@code task_manager} property.
         *
         * @param taskManager the value
         * @return this builder
         */
        public Builder taskManager(FlinkTaskManagerDto taskManager) {
            this.taskManager = taskManager;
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
         * The {@code FlinkDeploymentSpecDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkDeploymentSpecDto build() {
            Utils.checkRequired(jobManager, "job_manager");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(taskManager, "task_manager");
            return new FlinkDeploymentSpecDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkDeploymentSpecDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkDeploymentSpecDto fromJson(String json) {
        return Utils.parse(json, FlinkDeploymentSpecDto.class);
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
