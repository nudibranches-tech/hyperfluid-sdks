// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class CustomLimitField implements ToQueryParam {
    /** The value {@code "max_harbors"}. */
    public static final CustomLimitField MAX_HARBORS =
            new CustomLimitField("max_harbors", Value.MAX_HARBORS);

    /** The value {@code "max_data_docks"}. */
    public static final CustomLimitField MAX_DATA_DOCKS =
            new CustomLimitField("max_data_docks", Value.MAX_DATA_DOCKS);

    /** The value {@code "max_pipelines"}. */
    public static final CustomLimitField MAX_PIPELINES =
            new CustomLimitField("max_pipelines", Value.MAX_PIPELINES);

    /** The value {@code "max_model_servings"}. */
    public static final CustomLimitField MAX_MODEL_SERVINGS =
            new CustomLimitField("max_model_servings", Value.MAX_MODEL_SERVINGS);

    /** The value {@code "max_users"}. */
    public static final CustomLimitField MAX_USERS =
            new CustomLimitField("max_users", Value.MAX_USERS);

    /** The value {@code "max_api_keys"}. */
    public static final CustomLimitField MAX_API_KEYS =
            new CustomLimitField("max_api_keys", Value.MAX_API_KEYS);

    /** The value {@code "max_service_accounts"}. */
    public static final CustomLimitField MAX_SERVICE_ACCOUNTS =
            new CustomLimitField("max_service_accounts", Value.MAX_SERVICE_ACCOUNTS);

    /** The value {@code "max_kafka_services"}. */
    public static final CustomLimitField MAX_KAFKA_SERVICES =
            new CustomLimitField("max_kafka_services", Value.MAX_KAFKA_SERVICES);

    /** The value {@code "max_kafka_clients"}. */
    public static final CustomLimitField MAX_KAFKA_CLIENTS =
            new CustomLimitField("max_kafka_clients", Value.MAX_KAFKA_CLIENTS);

    /** The value {@code "max_stream_connectors"}. */
    public static final CustomLimitField MAX_STREAM_CONNECTORS =
            new CustomLimitField("max_stream_connectors", Value.MAX_STREAM_CONNECTORS);

    /** The value {@code "max_kafka_replications"}. */
    public static final CustomLimitField MAX_KAFKA_REPLICATIONS =
            new CustomLimitField("max_kafka_replications", Value.MAX_KAFKA_REPLICATIONS);

    /** The value {@code "max_flink_deployments"}. */
    public static final CustomLimitField MAX_FLINK_DEPLOYMENTS =
            new CustomLimitField("max_flink_deployments", Value.MAX_FLINK_DEPLOYMENTS);

    /** The value {@code "max_kafka_gateway_ports"}. */
    public static final CustomLimitField MAX_KAFKA_GATEWAY_PORTS =
            new CustomLimitField("max_kafka_gateway_ports", Value.MAX_KAFKA_GATEWAY_PORTS);

    /** The value {@code "max_nextflow_environments"}. */
    public static final CustomLimitField MAX_NEXTFLOW_ENVIRONMENTS =
            new CustomLimitField("max_nextflow_environments", Value.MAX_NEXTFLOW_ENVIRONMENTS);

    /** The value {@code "max_storage_gb"}. */
    public static final CustomLimitField MAX_STORAGE_GB =
            new CustomLimitField("max_storage_gb", Value.MAX_STORAGE_GB);

    /** The value {@code "max_vcpu"}. */
    public static final CustomLimitField MAX_VCPU =
            new CustomLimitField("max_vcpu", Value.MAX_VCPU);

    /** The value {@code "max_ram_gb"}. */
    public static final CustomLimitField MAX_RAM_GB =
            new CustomLimitField("max_ram_gb", Value.MAX_RAM_GB);

    /** The value {@code "max_gpus"}. */
    public static final CustomLimitField MAX_GPUS =
            new CustomLimitField("max_gpus", Value.MAX_GPUS);

    /** The value {@code "max_pipeline_runs_monthly"}. */
    public static final CustomLimitField MAX_PIPELINE_RUNS_MONTHLY =
            new CustomLimitField("max_pipeline_runs_monthly", Value.MAX_PIPELINE_RUNS_MONTHLY);

    /** The value {@code "max_llm_tokens_monthly"}. */
    public static final CustomLimitField MAX_LLM_TOKENS_MONTHLY =
            new CustomLimitField("max_llm_tokens_monthly", Value.MAX_LLM_TOKENS_MONTHLY);

    /** The value {@code "max_llm_tokens_per_slot"}. */
    public static final CustomLimitField MAX_LLM_TOKENS_PER_SLOT =
            new CustomLimitField("max_llm_tokens_per_slot", Value.MAX_LLM_TOKENS_PER_SLOT);

    /** The value {@code "max_llm_rpm"}. */
    public static final CustomLimitField MAX_LLM_RPM =
            new CustomLimitField("max_llm_rpm", Value.MAX_LLM_RPM);

    /** The value {@code "max_llm_tpm"}. */
    public static final CustomLimitField MAX_LLM_TPM =
            new CustomLimitField("max_llm_tpm", Value.MAX_LLM_TPM);

    /** The value {@code "max_api_calls_daily"}. */
    public static final CustomLimitField MAX_API_CALLS_DAILY =
            new CustomLimitField("max_api_calls_daily", Value.MAX_API_CALLS_DAILY);

    /** The value {@code "max_red_team_runs_monthly"}. */
    public static final CustomLimitField MAX_RED_TEAM_RUNS_MONTHLY =
            new CustomLimitField("max_red_team_runs_monthly", Value.MAX_RED_TEAM_RUNS_MONTHLY);

    private static final Map<String, CustomLimitField> constants =
            Map.ofEntries(
                    Map.entry("max_harbors", MAX_HARBORS),
                    Map.entry("max_data_docks", MAX_DATA_DOCKS),
                    Map.entry("max_pipelines", MAX_PIPELINES),
                    Map.entry("max_model_servings", MAX_MODEL_SERVINGS),
                    Map.entry("max_users", MAX_USERS),
                    Map.entry("max_api_keys", MAX_API_KEYS),
                    Map.entry("max_service_accounts", MAX_SERVICE_ACCOUNTS),
                    Map.entry("max_kafka_services", MAX_KAFKA_SERVICES),
                    Map.entry("max_kafka_clients", MAX_KAFKA_CLIENTS),
                    Map.entry("max_stream_connectors", MAX_STREAM_CONNECTORS),
                    Map.entry("max_kafka_replications", MAX_KAFKA_REPLICATIONS),
                    Map.entry("max_flink_deployments", MAX_FLINK_DEPLOYMENTS),
                    Map.entry("max_kafka_gateway_ports", MAX_KAFKA_GATEWAY_PORTS),
                    Map.entry("max_nextflow_environments", MAX_NEXTFLOW_ENVIRONMENTS),
                    Map.entry("max_storage_gb", MAX_STORAGE_GB),
                    Map.entry("max_vcpu", MAX_VCPU),
                    Map.entry("max_ram_gb", MAX_RAM_GB),
                    Map.entry("max_gpus", MAX_GPUS),
                    Map.entry("max_pipeline_runs_monthly", MAX_PIPELINE_RUNS_MONTHLY),
                    Map.entry("max_llm_tokens_monthly", MAX_LLM_TOKENS_MONTHLY),
                    Map.entry("max_llm_tokens_per_slot", MAX_LLM_TOKENS_PER_SLOT),
                    Map.entry("max_llm_rpm", MAX_LLM_RPM),
                    Map.entry("max_llm_tpm", MAX_LLM_TPM),
                    Map.entry("max_api_calls_daily", MAX_API_CALLS_DAILY),
                    Map.entry("max_red_team_runs_monthly", MAX_RED_TEAM_RUNS_MONTHLY));

    private final String value;
    private final Value variant;

    private CustomLimitField(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CustomLimitField holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CustomLimitField of(String value) {
        CustomLimitField constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CustomLimitField(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown CustomLimitField: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CustomLimitField && Objects.equals(value, ((CustomLimitField) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code MAX_HARBORS} constant. */
        MAX_HARBORS,
        /** The {@code MAX_DATA_DOCKS} constant. */
        MAX_DATA_DOCKS,
        /** The {@code MAX_PIPELINES} constant. */
        MAX_PIPELINES,
        /** The {@code MAX_MODEL_SERVINGS} constant. */
        MAX_MODEL_SERVINGS,
        /** The {@code MAX_USERS} constant. */
        MAX_USERS,
        /** The {@code MAX_API_KEYS} constant. */
        MAX_API_KEYS,
        /** The {@code MAX_SERVICE_ACCOUNTS} constant. */
        MAX_SERVICE_ACCOUNTS,
        /** The {@code MAX_KAFKA_SERVICES} constant. */
        MAX_KAFKA_SERVICES,
        /** The {@code MAX_KAFKA_CLIENTS} constant. */
        MAX_KAFKA_CLIENTS,
        /** The {@code MAX_STREAM_CONNECTORS} constant. */
        MAX_STREAM_CONNECTORS,
        /** The {@code MAX_KAFKA_REPLICATIONS} constant. */
        MAX_KAFKA_REPLICATIONS,
        /** The {@code MAX_FLINK_DEPLOYMENTS} constant. */
        MAX_FLINK_DEPLOYMENTS,
        /** The {@code MAX_KAFKA_GATEWAY_PORTS} constant. */
        MAX_KAFKA_GATEWAY_PORTS,
        /** The {@code MAX_NEXTFLOW_ENVIRONMENTS} constant. */
        MAX_NEXTFLOW_ENVIRONMENTS,
        /** The {@code MAX_STORAGE_GB} constant. */
        MAX_STORAGE_GB,
        /** The {@code MAX_VCPU} constant. */
        MAX_VCPU,
        /** The {@code MAX_RAM_GB} constant. */
        MAX_RAM_GB,
        /** The {@code MAX_GPUS} constant. */
        MAX_GPUS,
        /** The {@code MAX_PIPELINE_RUNS_MONTHLY} constant. */
        MAX_PIPELINE_RUNS_MONTHLY,
        /** The {@code MAX_LLM_TOKENS_MONTHLY} constant. */
        MAX_LLM_TOKENS_MONTHLY,
        /** The {@code MAX_LLM_TOKENS_PER_SLOT} constant. */
        MAX_LLM_TOKENS_PER_SLOT,
        /** The {@code MAX_LLM_RPM} constant. */
        MAX_LLM_RPM,
        /** The {@code MAX_LLM_TPM} constant. */
        MAX_LLM_TPM,
        /** The {@code MAX_API_CALLS_DAILY} constant. */
        MAX_API_CALLS_DAILY,
        /** The {@code MAX_RED_TEAM_RUNS_MONTHLY} constant. */
        MAX_RED_TEAM_RUNS_MONTHLY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MAX_HARBORS} constant. */
        MAX_HARBORS,
        /** The {@code MAX_DATA_DOCKS} constant. */
        MAX_DATA_DOCKS,
        /** The {@code MAX_PIPELINES} constant. */
        MAX_PIPELINES,
        /** The {@code MAX_MODEL_SERVINGS} constant. */
        MAX_MODEL_SERVINGS,
        /** The {@code MAX_USERS} constant. */
        MAX_USERS,
        /** The {@code MAX_API_KEYS} constant. */
        MAX_API_KEYS,
        /** The {@code MAX_SERVICE_ACCOUNTS} constant. */
        MAX_SERVICE_ACCOUNTS,
        /** The {@code MAX_KAFKA_SERVICES} constant. */
        MAX_KAFKA_SERVICES,
        /** The {@code MAX_KAFKA_CLIENTS} constant. */
        MAX_KAFKA_CLIENTS,
        /** The {@code MAX_STREAM_CONNECTORS} constant. */
        MAX_STREAM_CONNECTORS,
        /** The {@code MAX_KAFKA_REPLICATIONS} constant. */
        MAX_KAFKA_REPLICATIONS,
        /** The {@code MAX_FLINK_DEPLOYMENTS} constant. */
        MAX_FLINK_DEPLOYMENTS,
        /** The {@code MAX_KAFKA_GATEWAY_PORTS} constant. */
        MAX_KAFKA_GATEWAY_PORTS,
        /** The {@code MAX_NEXTFLOW_ENVIRONMENTS} constant. */
        MAX_NEXTFLOW_ENVIRONMENTS,
        /** The {@code MAX_STORAGE_GB} constant. */
        MAX_STORAGE_GB,
        /** The {@code MAX_VCPU} constant. */
        MAX_VCPU,
        /** The {@code MAX_RAM_GB} constant. */
        MAX_RAM_GB,
        /** The {@code MAX_GPUS} constant. */
        MAX_GPUS,
        /** The {@code MAX_PIPELINE_RUNS_MONTHLY} constant. */
        MAX_PIPELINE_RUNS_MONTHLY,
        /** The {@code MAX_LLM_TOKENS_MONTHLY} constant. */
        MAX_LLM_TOKENS_MONTHLY,
        /** The {@code MAX_LLM_TOKENS_PER_SLOT} constant. */
        MAX_LLM_TOKENS_PER_SLOT,
        /** The {@code MAX_LLM_RPM} constant. */
        MAX_LLM_RPM,
        /** The {@code MAX_LLM_TPM} constant. */
        MAX_LLM_TPM,
        /** The {@code MAX_API_CALLS_DAILY} constant. */
        MAX_API_CALLS_DAILY,
        /** The {@code MAX_RED_TEAM_RUNS_MONTHLY} constant. */
        MAX_RED_TEAM_RUNS_MONTHLY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
