// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which monitoring target family a rule watches. One variant per <code>MonitoringTarget</code>,
 * because that is what decides how <code>resource_ref</code> is resolved into a live target at
 * evaluation time.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ResourceKind implements ToQueryParam {
    /** The value {@code "postgres"}. */
    public static final ResourceKind POSTGRES = new ResourceKind("postgres", Value.POSTGRES);

    /** The value {@code "model"}. */
    public static final ResourceKind MODEL = new ResourceKind("model", Value.MODEL);

    /** The value {@code "container_app"}. */
    public static final ResourceKind CONTAINER_APP =
            new ResourceKind("container_app", Value.CONTAINER_APP);

    /** The value {@code "trino"}. */
    public static final ResourceKind TRINO = new ResourceKind("trino", Value.TRINO);

    /** The value {@code "kafka"}. */
    public static final ResourceKind KAFKA = new ResourceKind("kafka", Value.KAFKA);

    /** The value {@code "hf_key_value_cache"}. */
    public static final ResourceKind HF_KEY_VALUE_CACHE =
            new ResourceKind("hf_key_value_cache", Value.HF_KEY_VALUE_CACHE);

    /** The value {@code "hf_rabbitmq"}. */
    public static final ResourceKind HF_RABBITMQ =
            new ResourceKind("hf_rabbitmq", Value.HF_RABBITMQ);

    /** The value {@code "dev_workstation"}. */
    public static final ResourceKind DEV_WORKSTATION =
            new ResourceKind("dev_workstation", Value.DEV_WORKSTATION);

    /** The value {@code "github_runner_pool"}. */
    public static final ResourceKind GITHUB_RUNNER_POOL =
            new ResourceKind("github_runner_pool", Value.GITHUB_RUNNER_POOL);

    /** The value {@code "scheduled_query"}. */
    public static final ResourceKind SCHEDULED_QUERY =
            new ResourceKind("scheduled_query", Value.SCHEDULED_QUERY);

    /** The value {@code "stream_connector"}. */
    public static final ResourceKind STREAM_CONNECTOR =
            new ResourceKind("stream_connector", Value.STREAM_CONNECTOR);

    /** The value {@code "flink_deployment"}. */
    public static final ResourceKind FLINK_DEPLOYMENT =
            new ResourceKind("flink_deployment", Value.FLINK_DEPLOYMENT);

    /** The value {@code "kafka_replication"}. */
    public static final ResourceKind KAFKA_REPLICATION =
            new ResourceKind("kafka_replication", Value.KAFKA_REPLICATION);

    private static final Map<String, ResourceKind> constants =
            Map.ofEntries(
                    Map.entry("postgres", POSTGRES),
                    Map.entry("model", MODEL),
                    Map.entry("container_app", CONTAINER_APP),
                    Map.entry("trino", TRINO),
                    Map.entry("kafka", KAFKA),
                    Map.entry("hf_key_value_cache", HF_KEY_VALUE_CACHE),
                    Map.entry("hf_rabbitmq", HF_RABBITMQ),
                    Map.entry("dev_workstation", DEV_WORKSTATION),
                    Map.entry("github_runner_pool", GITHUB_RUNNER_POOL),
                    Map.entry("scheduled_query", SCHEDULED_QUERY),
                    Map.entry("stream_connector", STREAM_CONNECTOR),
                    Map.entry("flink_deployment", FLINK_DEPLOYMENT),
                    Map.entry("kafka_replication", KAFKA_REPLICATION));

    private final String value;
    private final Value variant;

    private ResourceKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ResourceKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ResourceKind of(String value) {
        ResourceKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ResourceKind(value, Value._UNKNOWN);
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
                    "unknown ResourceKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ResourceKind && Objects.equals(value, ((ResourceKind) o).value);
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
        /** The {@code POSTGRES} constant. */
        POSTGRES,
        /** The {@code MODEL} constant. */
        MODEL,
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code HF_KEY_VALUE_CACHE} constant. */
        HF_KEY_VALUE_CACHE,
        /** The {@code HF_RABBITMQ} constant. */
        HF_RABBITMQ,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code GITHUB_RUNNER_POOL} constant. */
        GITHUB_RUNNER_POOL,
        /** The {@code SCHEDULED_QUERY} constant. */
        SCHEDULED_QUERY,
        /** The {@code STREAM_CONNECTOR} constant. */
        STREAM_CONNECTOR,
        /** The {@code FLINK_DEPLOYMENT} constant. */
        FLINK_DEPLOYMENT,
        /** The {@code KAFKA_REPLICATION} constant. */
        KAFKA_REPLICATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code POSTGRES} constant. */
        POSTGRES,
        /** The {@code MODEL} constant. */
        MODEL,
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code HF_KEY_VALUE_CACHE} constant. */
        HF_KEY_VALUE_CACHE,
        /** The {@code HF_RABBITMQ} constant. */
        HF_RABBITMQ,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code GITHUB_RUNNER_POOL} constant. */
        GITHUB_RUNNER_POOL,
        /** The {@code SCHEDULED_QUERY} constant. */
        SCHEDULED_QUERY,
        /** The {@code STREAM_CONNECTOR} constant. */
        STREAM_CONNECTOR,
        /** The {@code FLINK_DEPLOYMENT} constant. */
        FLINK_DEPLOYMENT,
        /** The {@code KAFKA_REPLICATION} constant. */
        KAFKA_REPLICATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
