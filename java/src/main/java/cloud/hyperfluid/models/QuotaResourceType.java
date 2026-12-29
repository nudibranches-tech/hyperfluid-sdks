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
public final class QuotaResourceType implements ToQueryParam {
    /** The value {@code "harbor"}. */
    public static final QuotaResourceType HARBOR = new QuotaResourceType("harbor", Value.HARBOR);

    /** The value {@code "data_dock"}. */
    public static final QuotaResourceType DATA_DOCK =
            new QuotaResourceType("data_dock", Value.DATA_DOCK);

    /** The value {@code "pipeline"}. */
    public static final QuotaResourceType PIPELINE =
            new QuotaResourceType("pipeline", Value.PIPELINE);

    /** The value {@code "model_serving"}. */
    public static final QuotaResourceType MODEL_SERVING =
            new QuotaResourceType("model_serving", Value.MODEL_SERVING);

    /** The value {@code "user"}. */
    public static final QuotaResourceType USER = new QuotaResourceType("user", Value.USER);

    /** The value {@code "api_key"}. */
    public static final QuotaResourceType API_KEY = new QuotaResourceType("api_key", Value.API_KEY);

    /** The value {@code "service_account"}. */
    public static final QuotaResourceType SERVICE_ACCOUNT =
            new QuotaResourceType("service_account", Value.SERVICE_ACCOUNT);

    /** The value {@code "kafka_service"}. */
    public static final QuotaResourceType KAFKA_SERVICE =
            new QuotaResourceType("kafka_service", Value.KAFKA_SERVICE);

    /** The value {@code "nextflow_environment"}. */
    public static final QuotaResourceType NEXTFLOW_ENVIRONMENT =
            new QuotaResourceType("nextflow_environment", Value.NEXTFLOW_ENVIRONMENT);

    /** The value {@code "virtual_machine"}. */
    public static final QuotaResourceType VIRTUAL_MACHINE =
            new QuotaResourceType("virtual_machine", Value.VIRTUAL_MACHINE);

    /** The value {@code "kafka_client"}. */
    public static final QuotaResourceType KAFKA_CLIENT =
            new QuotaResourceType("kafka_client", Value.KAFKA_CLIENT);

    /** The value {@code "stream_connector"}. */
    public static final QuotaResourceType STREAM_CONNECTOR =
            new QuotaResourceType("stream_connector", Value.STREAM_CONNECTOR);

    /** The value {@code "kafka_replication"}. */
    public static final QuotaResourceType KAFKA_REPLICATION =
            new QuotaResourceType("kafka_replication", Value.KAFKA_REPLICATION);

    /** The value {@code "flink_deployment"}. */
    public static final QuotaResourceType FLINK_DEPLOYMENT =
            new QuotaResourceType("flink_deployment", Value.FLINK_DEPLOYMENT);

    /** The value {@code "kafka_gateway_port"}. */
    public static final QuotaResourceType KAFKA_GATEWAY_PORT =
            new QuotaResourceType("kafka_gateway_port", Value.KAFKA_GATEWAY_PORT);

    private static final Map<String, QuotaResourceType> constants =
            Map.ofEntries(
                    Map.entry("harbor", HARBOR),
                    Map.entry("data_dock", DATA_DOCK),
                    Map.entry("pipeline", PIPELINE),
                    Map.entry("model_serving", MODEL_SERVING),
                    Map.entry("user", USER),
                    Map.entry("api_key", API_KEY),
                    Map.entry("service_account", SERVICE_ACCOUNT),
                    Map.entry("kafka_service", KAFKA_SERVICE),
                    Map.entry("nextflow_environment", NEXTFLOW_ENVIRONMENT),
                    Map.entry("virtual_machine", VIRTUAL_MACHINE),
                    Map.entry("kafka_client", KAFKA_CLIENT),
                    Map.entry("stream_connector", STREAM_CONNECTOR),
                    Map.entry("kafka_replication", KAFKA_REPLICATION),
                    Map.entry("flink_deployment", FLINK_DEPLOYMENT),
                    Map.entry("kafka_gateway_port", KAFKA_GATEWAY_PORT));

    private final String value;
    private final Value variant;

    private QuotaResourceType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown QuotaResourceType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static QuotaResourceType of(String value) {
        QuotaResourceType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new QuotaResourceType(value, Value._UNKNOWN);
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
                    "unknown QuotaResourceType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof QuotaResourceType
                && Objects.equals(value, ((QuotaResourceType) o).value);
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
        /** The {@code HARBOR} constant. */
        HARBOR,
        /** The {@code DATA_DOCK} constant. */
        DATA_DOCK,
        /** The {@code PIPELINE} constant. */
        PIPELINE,
        /** The {@code MODEL_SERVING} constant. */
        MODEL_SERVING,
        /** The {@code USER} constant. */
        USER,
        /** The {@code API_KEY} constant. */
        API_KEY,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** The {@code KAFKA_SERVICE} constant. */
        KAFKA_SERVICE,
        /** The {@code NEXTFLOW_ENVIRONMENT} constant. */
        NEXTFLOW_ENVIRONMENT,
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code KAFKA_CLIENT} constant. */
        KAFKA_CLIENT,
        /** The {@code STREAM_CONNECTOR} constant. */
        STREAM_CONNECTOR,
        /** The {@code KAFKA_REPLICATION} constant. */
        KAFKA_REPLICATION,
        /** The {@code FLINK_DEPLOYMENT} constant. */
        FLINK_DEPLOYMENT,
        /** The {@code KAFKA_GATEWAY_PORT} constant. */
        KAFKA_GATEWAY_PORT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HARBOR} constant. */
        HARBOR,
        /** The {@code DATA_DOCK} constant. */
        DATA_DOCK,
        /** The {@code PIPELINE} constant. */
        PIPELINE,
        /** The {@code MODEL_SERVING} constant. */
        MODEL_SERVING,
        /** The {@code USER} constant. */
        USER,
        /** The {@code API_KEY} constant. */
        API_KEY,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** The {@code KAFKA_SERVICE} constant. */
        KAFKA_SERVICE,
        /** The {@code NEXTFLOW_ENVIRONMENT} constant. */
        NEXTFLOW_ENVIRONMENT,
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code KAFKA_CLIENT} constant. */
        KAFKA_CLIENT,
        /** The {@code STREAM_CONNECTOR} constant. */
        STREAM_CONNECTOR,
        /** The {@code KAFKA_REPLICATION} constant. */
        KAFKA_REPLICATION,
        /** The {@code FLINK_DEPLOYMENT} constant. */
        FLINK_DEPLOYMENT,
        /** The {@code KAFKA_GATEWAY_PORT} constant. */
        KAFKA_GATEWAY_PORT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
