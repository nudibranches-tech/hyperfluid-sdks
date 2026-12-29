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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuotaProfileResponse {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("is_default")
    private Boolean isDefault;

    @JsonProperty("llm_default_class")
    private String llmDefaultClass;

    @JsonProperty("llm_offpeak_eligible")
    private Boolean llmOffpeakEligible;

    @JsonProperty("max_api_calls_daily")
    private Long maxApiCallsDaily;

    @JsonProperty("max_api_keys")
    private Integer maxApiKeys;

    @JsonProperty("max_data_docks")
    private Integer maxDataDocks;

    @JsonProperty("max_flink_deployments")
    private Integer maxFlinkDeployments;

    @JsonProperty("max_gpus")
    private Integer maxGpus;

    @JsonProperty("max_harbors")
    private Integer maxHarbors;

    @JsonProperty("max_kafka_clients")
    private Integer maxKafkaClients;

    @JsonProperty("max_kafka_gateway_ports")
    private Integer maxKafkaGatewayPorts;

    @JsonProperty("max_kafka_replications")
    private Integer maxKafkaReplications;

    @JsonProperty("max_kafka_services")
    private Integer maxKafkaServices;

    @JsonProperty("max_llm_rpm")
    private Integer maxLlmRpm;

    @JsonProperty("max_llm_tokens_monthly")
    private Long maxLlmTokensMonthly;

    @JsonProperty("max_llm_tokens_per_slot")
    private Long maxLlmTokensPerSlot;

    @JsonProperty("max_llm_tpm")
    private Long maxLlmTpm;

    @JsonProperty("max_model_servings")
    private Integer maxModelServings;

    @JsonProperty("max_nextflow_environments")
    private Integer maxNextflowEnvironments;

    @JsonProperty("max_pipeline_runs_monthly")
    private Integer maxPipelineRunsMonthly;

    @JsonProperty("max_pipelines")
    private Integer maxPipelines;

    @JsonProperty("max_ram_gb")
    private Integer maxRamGb;

    @JsonProperty("max_red_team_runs_monthly")
    private Integer maxRedTeamRunsMonthly;

    @JsonProperty("max_service_accounts")
    private Integer maxServiceAccounts;

    @JsonProperty("max_storage_gb")
    private Integer maxStorageGb;

    @JsonProperty("max_stream_connectors")
    private Integer maxStreamConnectors;

    @JsonProperty("max_users")
    private Integer maxUsers;

    @JsonProperty("max_vcpu")
    private Integer maxVcpu;

    @JsonProperty("max_virtual_machines")
    private Integer maxVirtualMachines;

    @JsonProperty("name")
    private String name;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("storage_limits")
    private StorageLimits storageLimits;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuotaProfileResponse() {}

    private QuotaProfileResponse(Builder builder) {
        this.description = builder.description;
        this.id = builder.id;
        this.isDefault = builder.isDefault;
        this.llmDefaultClass = builder.llmDefaultClass;
        this.llmOffpeakEligible = builder.llmOffpeakEligible;
        this.maxApiCallsDaily = builder.maxApiCallsDaily;
        this.maxApiKeys = builder.maxApiKeys;
        this.maxDataDocks = builder.maxDataDocks;
        this.maxFlinkDeployments = builder.maxFlinkDeployments;
        this.maxGpus = builder.maxGpus;
        this.maxHarbors = builder.maxHarbors;
        this.maxKafkaClients = builder.maxKafkaClients;
        this.maxKafkaGatewayPorts = builder.maxKafkaGatewayPorts;
        this.maxKafkaReplications = builder.maxKafkaReplications;
        this.maxKafkaServices = builder.maxKafkaServices;
        this.maxLlmRpm = builder.maxLlmRpm;
        this.maxLlmTokensMonthly = builder.maxLlmTokensMonthly;
        this.maxLlmTokensPerSlot = builder.maxLlmTokensPerSlot;
        this.maxLlmTpm = builder.maxLlmTpm;
        this.maxModelServings = builder.maxModelServings;
        this.maxNextflowEnvironments = builder.maxNextflowEnvironments;
        this.maxPipelineRunsMonthly = builder.maxPipelineRunsMonthly;
        this.maxPipelines = builder.maxPipelines;
        this.maxRamGb = builder.maxRamGb;
        this.maxRedTeamRunsMonthly = builder.maxRedTeamRunsMonthly;
        this.maxServiceAccounts = builder.maxServiceAccounts;
        this.maxStorageGb = builder.maxStorageGb;
        this.maxStreamConnectors = builder.maxStreamConnectors;
        this.maxUsers = builder.maxUsers;
        this.maxVcpu = builder.maxVcpu;
        this.maxVirtualMachines = builder.maxVirtualMachines;
        this.name = builder.name;
        this.slug = builder.slug;
        this.storageLimits = builder.storageLimits;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuotaProfileResponse}.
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
        builder.description = description;
        builder.id = id;
        builder.isDefault = isDefault;
        builder.llmDefaultClass = llmDefaultClass;
        builder.llmOffpeakEligible = llmOffpeakEligible;
        builder.maxApiCallsDaily = maxApiCallsDaily;
        builder.maxApiKeys = maxApiKeys;
        builder.maxDataDocks = maxDataDocks;
        builder.maxFlinkDeployments = maxFlinkDeployments;
        builder.maxGpus = maxGpus;
        builder.maxHarbors = maxHarbors;
        builder.maxKafkaClients = maxKafkaClients;
        builder.maxKafkaGatewayPorts = maxKafkaGatewayPorts;
        builder.maxKafkaReplications = maxKafkaReplications;
        builder.maxKafkaServices = maxKafkaServices;
        builder.maxLlmRpm = maxLlmRpm;
        builder.maxLlmTokensMonthly = maxLlmTokensMonthly;
        builder.maxLlmTokensPerSlot = maxLlmTokensPerSlot;
        builder.maxLlmTpm = maxLlmTpm;
        builder.maxModelServings = maxModelServings;
        builder.maxNextflowEnvironments = maxNextflowEnvironments;
        builder.maxPipelineRunsMonthly = maxPipelineRunsMonthly;
        builder.maxPipelines = maxPipelines;
        builder.maxRamGb = maxRamGb;
        builder.maxRedTeamRunsMonthly = maxRedTeamRunsMonthly;
        builder.maxServiceAccounts = maxServiceAccounts;
        builder.maxStorageGb = maxStorageGb;
        builder.maxStreamConnectors = maxStreamConnectors;
        builder.maxUsers = maxUsers;
        builder.maxVcpu = maxVcpu;
        builder.maxVirtualMachines = maxVirtualMachines;
        builder.name = name;
        builder.slug = slug;
        builder.storageLimits = storageLimits;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The plan organizations created without one are placed on.
     *
     * @return the value, never null
     */
    public Boolean isDefault() {
        return Utils.required(isDefault, "is_default");
    }

    /**
     * Service class given to an org a model's policy does not list (<code>reserved</code> | <code>
     * high</code> | <code>standard</code> | <code>best_effort</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> llmDefaultClass() {
        return Optional.ofNullable(llmDefaultClass);
    }

    /**
     * Whether the org may use off-peak-only keys and earn the discount.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> llmOffpeakEligible() {
        return Optional.ofNullable(llmOffpeakEligible);
    }

    /**
     * The {@code max_api_calls_daily} property.
     *
     * @return the value, never null
     */
    public Long maxApiCallsDaily() {
        return Utils.required(maxApiCallsDaily, "max_api_calls_daily");
    }

    /**
     * The {@code max_api_keys} property.
     *
     * @return the value, never null
     */
    public Integer maxApiKeys() {
        return Utils.required(maxApiKeys, "max_api_keys");
    }

    /**
     * The {@code max_data_docks} property.
     *
     * @return the value, never null
     */
    public Integer maxDataDocks() {
        return Utils.required(maxDataDocks, "max_data_docks");
    }

    /**
     * The {@code max_flink_deployments} property.
     *
     * @return the value, never null
     */
    public Integer maxFlinkDeployments() {
        return Utils.required(maxFlinkDeployments, "max_flink_deployments");
    }

    /**
     * GPUs the org may hold at once, across every workload kind.
     *
     * @return the value, never null
     */
    public Integer maxGpus() {
        return Utils.required(maxGpus, "max_gpus");
    }

    /**
     * The {@code max_harbors} property.
     *
     * @return the value, never null
     */
    public Integer maxHarbors() {
        return Utils.required(maxHarbors, "max_harbors");
    }

    /**
     * The {@code max_kafka_clients} property.
     *
     * @return the value, never null
     */
    public Integer maxKafkaClients() {
        return Utils.required(maxKafkaClients, "max_kafka_clients");
    }

    /**
     * The {@code max_kafka_gateway_ports} property.
     *
     * @return the value, never null
     */
    public Integer maxKafkaGatewayPorts() {
        return Utils.required(maxKafkaGatewayPorts, "max_kafka_gateway_ports");
    }

    /**
     * The {@code max_kafka_replications} property.
     *
     * @return the value, never null
     */
    public Integer maxKafkaReplications() {
        return Utils.required(maxKafkaReplications, "max_kafka_replications");
    }

    /**
     * The {@code max_kafka_services} property.
     *
     * @return the value, never null
     */
    public Integer maxKafkaServices() {
        return Utils.required(maxKafkaServices, "max_kafka_services");
    }

    /**
     * Inference requests per minute allowed through the LLM gateway. <code>-1</code> = unlimited,
     * in which case the platform's <code>InferencePolicy</code> defaults apply instead.
     *
     * @return the value, never null
     */
    public Integer maxLlmRpm() {
        return Utils.required(maxLlmRpm, "max_llm_rpm");
    }

    /**
     * The {@code max_llm_tokens_monthly} property.
     *
     * @return the value, never null
     */
    public Long maxLlmTokensMonthly() {
        return Utils.required(maxLlmTokensMonthly, "max_llm_tokens_monthly");
    }

    /**
     * Counted tokens per 2h slot. <code>-1</code> = unlimited. Optional in the schema so a client
     * generated from this spec still reads a console that predates the field.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> maxLlmTokensPerSlot() {
        return Optional.ofNullable(maxLlmTokensPerSlot);
    }

    /**
     * Inference tokens per minute, same contract as <code>max_llm_rpm</code>.
     *
     * @return the value, never null
     */
    public Long maxLlmTpm() {
        return Utils.required(maxLlmTpm, "max_llm_tpm");
    }

    /**
     * The {@code max_model_servings} property.
     *
     * @return the value, never null
     */
    public Integer maxModelServings() {
        return Utils.required(maxModelServings, "max_model_servings");
    }

    /**
     * The {@code max_nextflow_environments} property.
     *
     * @return the value, never null
     */
    public Integer maxNextflowEnvironments() {
        return Utils.required(maxNextflowEnvironments, "max_nextflow_environments");
    }

    /**
     * The {@code max_pipeline_runs_monthly} property.
     *
     * @return the value, never null
     */
    public Integer maxPipelineRunsMonthly() {
        return Utils.required(maxPipelineRunsMonthly, "max_pipeline_runs_monthly");
    }

    /**
     * The {@code max_pipelines} property.
     *
     * @return the value, never null
     */
    public Integer maxPipelines() {
        return Utils.required(maxPipelines, "max_pipelines");
    }

    /**
     * The {@code max_ram_gb} property.
     *
     * @return the value, never null
     */
    public Integer maxRamGb() {
        return Utils.required(maxRamGb, "max_ram_gb");
    }

    /**
     * The {@code max_red_team_runs_monthly} property.
     *
     * @return the value, never null
     */
    public Integer maxRedTeamRunsMonthly() {
        return Utils.required(maxRedTeamRunsMonthly, "max_red_team_runs_monthly");
    }

    /**
     * The {@code max_service_accounts} property.
     *
     * @return the value, never null
     */
    public Integer maxServiceAccounts() {
        return Utils.required(maxServiceAccounts, "max_service_accounts");
    }

    /**
     * The {@code max_storage_gb} property.
     *
     * @return the value, never null
     */
    public Integer maxStorageGb() {
        return Utils.required(maxStorageGb, "max_storage_gb");
    }

    /**
     * The {@code max_stream_connectors} property.
     *
     * @return the value, never null
     */
    public Integer maxStreamConnectors() {
        return Utils.required(maxStreamConnectors, "max_stream_connectors");
    }

    /**
     * The {@code max_users} property.
     *
     * @return the value, never null
     */
    public Integer maxUsers() {
        return Utils.required(maxUsers, "max_users");
    }

    /**
     * The {@code max_vcpu} property.
     *
     * @return the value, never null
     */
    public Integer maxVcpu() {
        return Utils.required(maxVcpu, "max_vcpu");
    }

    /**
     * The {@code max_virtual_machines} property.
     *
     * @return the value, never null
     */
    public Integer maxVirtualMachines() {
        return Utils.required(maxVirtualMachines, "max_virtual_machines");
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
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code storage_limits} property.
     *
     * @return the value, empty when unset
     */
    public Optional<StorageLimits> storageLimits() {
        return Optional.ofNullable(storageLimits);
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
        QuotaProfileResponse that = (QuotaProfileResponse) o;
        return Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(isDefault, that.isDefault)
                && Objects.equals(llmDefaultClass, that.llmDefaultClass)
                && Objects.equals(llmOffpeakEligible, that.llmOffpeakEligible)
                && Objects.equals(maxApiCallsDaily, that.maxApiCallsDaily)
                && Objects.equals(maxApiKeys, that.maxApiKeys)
                && Objects.equals(maxDataDocks, that.maxDataDocks)
                && Objects.equals(maxFlinkDeployments, that.maxFlinkDeployments)
                && Objects.equals(maxGpus, that.maxGpus)
                && Objects.equals(maxHarbors, that.maxHarbors)
                && Objects.equals(maxKafkaClients, that.maxKafkaClients)
                && Objects.equals(maxKafkaGatewayPorts, that.maxKafkaGatewayPorts)
                && Objects.equals(maxKafkaReplications, that.maxKafkaReplications)
                && Objects.equals(maxKafkaServices, that.maxKafkaServices)
                && Objects.equals(maxLlmRpm, that.maxLlmRpm)
                && Objects.equals(maxLlmTokensMonthly, that.maxLlmTokensMonthly)
                && Objects.equals(maxLlmTokensPerSlot, that.maxLlmTokensPerSlot)
                && Objects.equals(maxLlmTpm, that.maxLlmTpm)
                && Objects.equals(maxModelServings, that.maxModelServings)
                && Objects.equals(maxNextflowEnvironments, that.maxNextflowEnvironments)
                && Objects.equals(maxPipelineRunsMonthly, that.maxPipelineRunsMonthly)
                && Objects.equals(maxPipelines, that.maxPipelines)
                && Objects.equals(maxRamGb, that.maxRamGb)
                && Objects.equals(maxRedTeamRunsMonthly, that.maxRedTeamRunsMonthly)
                && Objects.equals(maxServiceAccounts, that.maxServiceAccounts)
                && Objects.equals(maxStorageGb, that.maxStorageGb)
                && Objects.equals(maxStreamConnectors, that.maxStreamConnectors)
                && Objects.equals(maxUsers, that.maxUsers)
                && Objects.equals(maxVcpu, that.maxVcpu)
                && Objects.equals(maxVirtualMachines, that.maxVirtualMachines)
                && Objects.equals(name, that.name)
                && Objects.equals(slug, that.slug)
                && Objects.equals(storageLimits, that.storageLimits)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                id,
                isDefault,
                llmDefaultClass,
                llmOffpeakEligible,
                maxApiCallsDaily,
                maxApiKeys,
                maxDataDocks,
                maxFlinkDeployments,
                maxGpus,
                maxHarbors,
                maxKafkaClients,
                maxKafkaGatewayPorts,
                maxKafkaReplications,
                maxKafkaServices,
                maxLlmRpm,
                maxLlmTokensMonthly,
                maxLlmTokensPerSlot,
                maxLlmTpm,
                maxModelServings,
                maxNextflowEnvironments,
                maxPipelineRunsMonthly,
                maxPipelines,
                maxRamGb,
                maxRedTeamRunsMonthly,
                maxServiceAccounts,
                maxStorageGb,
                maxStreamConnectors,
                maxUsers,
                maxVcpu,
                maxVirtualMachines,
                name,
                slug,
                storageLimits,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "QuotaProfileResponse{"
                + "description="
                + description
                + ", id="
                + id
                + ", isDefault="
                + isDefault
                + ", llmDefaultClass="
                + llmDefaultClass
                + ", llmOffpeakEligible="
                + llmOffpeakEligible
                + ", maxApiCallsDaily="
                + maxApiCallsDaily
                + ", maxApiKeys="
                + maxApiKeys
                + ", maxDataDocks="
                + maxDataDocks
                + ", maxFlinkDeployments="
                + maxFlinkDeployments
                + ", maxGpus="
                + maxGpus
                + ", maxHarbors="
                + maxHarbors
                + ", maxKafkaClients="
                + maxKafkaClients
                + ", maxKafkaGatewayPorts="
                + maxKafkaGatewayPorts
                + ", maxKafkaReplications="
                + maxKafkaReplications
                + ", maxKafkaServices="
                + maxKafkaServices
                + ", maxLlmRpm="
                + maxLlmRpm
                + ", maxLlmTokensMonthly="
                + maxLlmTokensMonthly
                + ", maxLlmTokensPerSlot="
                + maxLlmTokensPerSlot
                + ", maxLlmTpm="
                + maxLlmTpm
                + ", maxModelServings="
                + maxModelServings
                + ", maxNextflowEnvironments="
                + maxNextflowEnvironments
                + ", maxPipelineRunsMonthly="
                + maxPipelineRunsMonthly
                + ", maxPipelines="
                + maxPipelines
                + ", maxRamGb="
                + maxRamGb
                + ", maxRedTeamRunsMonthly="
                + maxRedTeamRunsMonthly
                + ", maxServiceAccounts="
                + maxServiceAccounts
                + ", maxStorageGb="
                + maxStorageGb
                + ", maxStreamConnectors="
                + maxStreamConnectors
                + ", maxUsers="
                + maxUsers
                + ", maxVcpu="
                + maxVcpu
                + ", maxVirtualMachines="
                + maxVirtualMachines
                + ", name="
                + name
                + ", slug="
                + slug
                + ", storageLimits="
                + storageLimits
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuotaProfileResponse}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private UUID id;
        private Boolean isDefault;
        private String llmDefaultClass;
        private Boolean llmOffpeakEligible;
        private Long maxApiCallsDaily;
        private Integer maxApiKeys;
        private Integer maxDataDocks;
        private Integer maxFlinkDeployments;
        private Integer maxGpus;
        private Integer maxHarbors;
        private Integer maxKafkaClients;
        private Integer maxKafkaGatewayPorts;
        private Integer maxKafkaReplications;
        private Integer maxKafkaServices;
        private Integer maxLlmRpm;
        private Long maxLlmTokensMonthly;
        private Long maxLlmTokensPerSlot;
        private Long maxLlmTpm;
        private Integer maxModelServings;
        private Integer maxNextflowEnvironments;
        private Integer maxPipelineRunsMonthly;
        private Integer maxPipelines;
        private Integer maxRamGb;
        private Integer maxRedTeamRunsMonthly;
        private Integer maxServiceAccounts;
        private Integer maxStorageGb;
        private Integer maxStreamConnectors;
        private Integer maxUsers;
        private Integer maxVcpu;
        private Integer maxVirtualMachines;
        private String name;
        private String slug;
        private StorageLimits storageLimits;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The plan organizations created without one are placed on.
         *
         * @param isDefault the value
         * @return this builder
         */
        public Builder isDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }

        /**
         * Service class given to an org a model's policy does not list (<code>reserved</code> |
         * <code>high</code> | <code>standard</code> | <code>best_effort</code>).
         *
         * @param llmDefaultClass the value
         * @return this builder
         */
        public Builder llmDefaultClass(String llmDefaultClass) {
            this.llmDefaultClass = llmDefaultClass;
            return this;
        }

        /**
         * Whether the org may use off-peak-only keys and earn the discount.
         *
         * @param llmOffpeakEligible the value
         * @return this builder
         */
        public Builder llmOffpeakEligible(Boolean llmOffpeakEligible) {
            this.llmOffpeakEligible = llmOffpeakEligible;
            return this;
        }

        /**
         * The {@code max_api_calls_daily} property.
         *
         * @param maxApiCallsDaily the value
         * @return this builder
         */
        public Builder maxApiCallsDaily(Long maxApiCallsDaily) {
            this.maxApiCallsDaily = maxApiCallsDaily;
            return this;
        }

        /**
         * The {@code max_api_keys} property.
         *
         * @param maxApiKeys the value
         * @return this builder
         */
        public Builder maxApiKeys(Integer maxApiKeys) {
            this.maxApiKeys = maxApiKeys;
            return this;
        }

        /**
         * The {@code max_data_docks} property.
         *
         * @param maxDataDocks the value
         * @return this builder
         */
        public Builder maxDataDocks(Integer maxDataDocks) {
            this.maxDataDocks = maxDataDocks;
            return this;
        }

        /**
         * The {@code max_flink_deployments} property.
         *
         * @param maxFlinkDeployments the value
         * @return this builder
         */
        public Builder maxFlinkDeployments(Integer maxFlinkDeployments) {
            this.maxFlinkDeployments = maxFlinkDeployments;
            return this;
        }

        /**
         * GPUs the org may hold at once, across every workload kind.
         *
         * @param maxGpus the value
         * @return this builder
         */
        public Builder maxGpus(Integer maxGpus) {
            this.maxGpus = maxGpus;
            return this;
        }

        /**
         * The {@code max_harbors} property.
         *
         * @param maxHarbors the value
         * @return this builder
         */
        public Builder maxHarbors(Integer maxHarbors) {
            this.maxHarbors = maxHarbors;
            return this;
        }

        /**
         * The {@code max_kafka_clients} property.
         *
         * @param maxKafkaClients the value
         * @return this builder
         */
        public Builder maxKafkaClients(Integer maxKafkaClients) {
            this.maxKafkaClients = maxKafkaClients;
            return this;
        }

        /**
         * The {@code max_kafka_gateway_ports} property.
         *
         * @param maxKafkaGatewayPorts the value
         * @return this builder
         */
        public Builder maxKafkaGatewayPorts(Integer maxKafkaGatewayPorts) {
            this.maxKafkaGatewayPorts = maxKafkaGatewayPorts;
            return this;
        }

        /**
         * The {@code max_kafka_replications} property.
         *
         * @param maxKafkaReplications the value
         * @return this builder
         */
        public Builder maxKafkaReplications(Integer maxKafkaReplications) {
            this.maxKafkaReplications = maxKafkaReplications;
            return this;
        }

        /**
         * The {@code max_kafka_services} property.
         *
         * @param maxKafkaServices the value
         * @return this builder
         */
        public Builder maxKafkaServices(Integer maxKafkaServices) {
            this.maxKafkaServices = maxKafkaServices;
            return this;
        }

        /**
         * Inference requests per minute allowed through the LLM gateway. <code>-1</code> =
         * unlimited, in which case the platform's <code>InferencePolicy</code> defaults apply
         * instead.
         *
         * @param maxLlmRpm the value
         * @return this builder
         */
        public Builder maxLlmRpm(Integer maxLlmRpm) {
            this.maxLlmRpm = maxLlmRpm;
            return this;
        }

        /**
         * The {@code max_llm_tokens_monthly} property.
         *
         * @param maxLlmTokensMonthly the value
         * @return this builder
         */
        public Builder maxLlmTokensMonthly(Long maxLlmTokensMonthly) {
            this.maxLlmTokensMonthly = maxLlmTokensMonthly;
            return this;
        }

        /**
         * Counted tokens per 2h slot. <code>-1</code> = unlimited. Optional in the schema so a
         * client generated from this spec still reads a console that predates the field.
         *
         * @param maxLlmTokensPerSlot the value
         * @return this builder
         */
        public Builder maxLlmTokensPerSlot(Long maxLlmTokensPerSlot) {
            this.maxLlmTokensPerSlot = maxLlmTokensPerSlot;
            return this;
        }

        /**
         * Inference tokens per minute, same contract as <code>max_llm_rpm</code>.
         *
         * @param maxLlmTpm the value
         * @return this builder
         */
        public Builder maxLlmTpm(Long maxLlmTpm) {
            this.maxLlmTpm = maxLlmTpm;
            return this;
        }

        /**
         * The {@code max_model_servings} property.
         *
         * @param maxModelServings the value
         * @return this builder
         */
        public Builder maxModelServings(Integer maxModelServings) {
            this.maxModelServings = maxModelServings;
            return this;
        }

        /**
         * The {@code max_nextflow_environments} property.
         *
         * @param maxNextflowEnvironments the value
         * @return this builder
         */
        public Builder maxNextflowEnvironments(Integer maxNextflowEnvironments) {
            this.maxNextflowEnvironments = maxNextflowEnvironments;
            return this;
        }

        /**
         * The {@code max_pipeline_runs_monthly} property.
         *
         * @param maxPipelineRunsMonthly the value
         * @return this builder
         */
        public Builder maxPipelineRunsMonthly(Integer maxPipelineRunsMonthly) {
            this.maxPipelineRunsMonthly = maxPipelineRunsMonthly;
            return this;
        }

        /**
         * The {@code max_pipelines} property.
         *
         * @param maxPipelines the value
         * @return this builder
         */
        public Builder maxPipelines(Integer maxPipelines) {
            this.maxPipelines = maxPipelines;
            return this;
        }

        /**
         * The {@code max_ram_gb} property.
         *
         * @param maxRamGb the value
         * @return this builder
         */
        public Builder maxRamGb(Integer maxRamGb) {
            this.maxRamGb = maxRamGb;
            return this;
        }

        /**
         * The {@code max_red_team_runs_monthly} property.
         *
         * @param maxRedTeamRunsMonthly the value
         * @return this builder
         */
        public Builder maxRedTeamRunsMonthly(Integer maxRedTeamRunsMonthly) {
            this.maxRedTeamRunsMonthly = maxRedTeamRunsMonthly;
            return this;
        }

        /**
         * The {@code max_service_accounts} property.
         *
         * @param maxServiceAccounts the value
         * @return this builder
         */
        public Builder maxServiceAccounts(Integer maxServiceAccounts) {
            this.maxServiceAccounts = maxServiceAccounts;
            return this;
        }

        /**
         * The {@code max_storage_gb} property.
         *
         * @param maxStorageGb the value
         * @return this builder
         */
        public Builder maxStorageGb(Integer maxStorageGb) {
            this.maxStorageGb = maxStorageGb;
            return this;
        }

        /**
         * The {@code max_stream_connectors} property.
         *
         * @param maxStreamConnectors the value
         * @return this builder
         */
        public Builder maxStreamConnectors(Integer maxStreamConnectors) {
            this.maxStreamConnectors = maxStreamConnectors;
            return this;
        }

        /**
         * The {@code max_users} property.
         *
         * @param maxUsers the value
         * @return this builder
         */
        public Builder maxUsers(Integer maxUsers) {
            this.maxUsers = maxUsers;
            return this;
        }

        /**
         * The {@code max_vcpu} property.
         *
         * @param maxVcpu the value
         * @return this builder
         */
        public Builder maxVcpu(Integer maxVcpu) {
            this.maxVcpu = maxVcpu;
            return this;
        }

        /**
         * The {@code max_virtual_machines} property.
         *
         * @param maxVirtualMachines the value
         * @return this builder
         */
        public Builder maxVirtualMachines(Integer maxVirtualMachines) {
            this.maxVirtualMachines = maxVirtualMachines;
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
         * The {@code storage_limits} property.
         *
         * @param storageLimits the value
         * @return this builder
         */
        public Builder storageLimits(StorageLimits storageLimits) {
            this.storageLimits = storageLimits;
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
         * The {@code QuotaProfileResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuotaProfileResponse build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(isDefault, "is_default");
            Utils.checkRequired(maxApiCallsDaily, "max_api_calls_daily");
            Utils.checkRequired(maxApiKeys, "max_api_keys");
            Utils.checkRequired(maxDataDocks, "max_data_docks");
            Utils.checkRequired(maxFlinkDeployments, "max_flink_deployments");
            Utils.checkRequired(maxGpus, "max_gpus");
            Utils.checkRequired(maxHarbors, "max_harbors");
            Utils.checkRequired(maxKafkaClients, "max_kafka_clients");
            Utils.checkRequired(maxKafkaGatewayPorts, "max_kafka_gateway_ports");
            Utils.checkRequired(maxKafkaReplications, "max_kafka_replications");
            Utils.checkRequired(maxKafkaServices, "max_kafka_services");
            Utils.checkRequired(maxLlmRpm, "max_llm_rpm");
            Utils.checkRequired(maxLlmTokensMonthly, "max_llm_tokens_monthly");
            Utils.checkRequired(maxLlmTpm, "max_llm_tpm");
            Utils.checkRequired(maxModelServings, "max_model_servings");
            Utils.checkRequired(maxNextflowEnvironments, "max_nextflow_environments");
            Utils.checkRequired(maxPipelineRunsMonthly, "max_pipeline_runs_monthly");
            Utils.checkRequired(maxPipelines, "max_pipelines");
            Utils.checkRequired(maxRamGb, "max_ram_gb");
            Utils.checkRequired(maxRedTeamRunsMonthly, "max_red_team_runs_monthly");
            Utils.checkRequired(maxServiceAccounts, "max_service_accounts");
            Utils.checkRequired(maxStorageGb, "max_storage_gb");
            Utils.checkRequired(maxStreamConnectors, "max_stream_connectors");
            Utils.checkRequired(maxUsers, "max_users");
            Utils.checkRequired(maxVcpu, "max_vcpu");
            Utils.checkRequired(maxVirtualMachines, "max_virtual_machines");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(slug, "slug");
            return new QuotaProfileResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuotaProfileResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static QuotaProfileResponse fromJson(String json) {
        return Utils.parse(json, QuotaProfileResponse.class);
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
