// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The service kinds an environment may be granted egress to — exactly the kinds the ServiceLink
 * controller's <code>pod_selector_labels</code> can resolve into a pod selector + port (<code>
 * Pipeline</code> is deliberately absent: nothing connects *to* a pipeline). Serialised PascalCase
 * like <code>ServiceLinkKind</code> so the operator maps 1:1. <code>Trino</code> is the door a
 * managed Trino connection needs. It is not the governed-SQL path from DAG code — that one goes
 * through Bifrost and is part of the task-egress baseline, which is why this kind used to be absent
 * — but a connection that hands <code>TrinoHook</code> a coordinator address needs the coordinator
 * reachable, and a connection implies its own link so the path opens with the connection and closes
 * when it is withdrawn.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AirflowLinkKind implements ToQueryParam {
    /** The value {@code "ManagedPostgreSQL"}. */
    public static final AirflowLinkKind MANAGED_POSTGRE_SQL =
            new AirflowLinkKind("ManagedPostgreSQL", Value.MANAGED_POSTGRE_SQL);

    /** The value {@code "ContainerApp"}. */
    public static final AirflowLinkKind CONTAINER_APP =
            new AirflowLinkKind("ContainerApp", Value.CONTAINER_APP);

    /** The value {@code "Kafka"}. */
    public static final AirflowLinkKind KAFKA = new AirflowLinkKind("Kafka", Value.KAFKA);

    /** The value {@code "HfKeyValueCache"}. */
    public static final AirflowLinkKind HF_KEY_VALUE_CACHE =
            new AirflowLinkKind("HfKeyValueCache", Value.HF_KEY_VALUE_CACHE);

    /** The value {@code "Trino"}. */
    public static final AirflowLinkKind TRINO = new AirflowLinkKind("Trino", Value.TRINO);

    private static final Map<String, AirflowLinkKind> constants =
            Map.ofEntries(
                    Map.entry("ManagedPostgreSQL", MANAGED_POSTGRE_SQL),
                    Map.entry("ContainerApp", CONTAINER_APP),
                    Map.entry("Kafka", KAFKA),
                    Map.entry("HfKeyValueCache", HF_KEY_VALUE_CACHE),
                    Map.entry("Trino", TRINO));

    private final String value;
    private final Value variant;

    private AirflowLinkKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AirflowLinkKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AirflowLinkKind of(String value) {
        AirflowLinkKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AirflowLinkKind(value, Value._UNKNOWN);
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
                    "unknown AirflowLinkKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AirflowLinkKind && Objects.equals(value, ((AirflowLinkKind) o).value);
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
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code HF_KEY_VALUE_CACHE} constant. */
        HF_KEY_VALUE_CACHE,
        /** The {@code TRINO} constant. */
        TRINO
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code HF_KEY_VALUE_CACHE} constant. */
        HF_KEY_VALUE_CACHE,
        /** The {@code TRINO} constant. */
        TRINO,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
