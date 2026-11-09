// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Optional RabbitMQ plugins a user can opt into. The management, Prometheus and Kubernetes
 * peer-discovery plugins are always on and are not listed here. This is an allowlist: anything else
 * could break the cluster or escape the tenant.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RabbitMqPlugin implements ToQueryParam {
    /** The value {@code "stream"}. */
    public static final RabbitMqPlugin STREAM = new RabbitMqPlugin("stream", Value.STREAM);

    /** The value {@code "shovel"}. */
    public static final RabbitMqPlugin SHOVEL = new RabbitMqPlugin("shovel", Value.SHOVEL);

    /** The value {@code "federation"}. */
    public static final RabbitMqPlugin FEDERATION =
            new RabbitMqPlugin("federation", Value.FEDERATION);

    /** The value {@code "mqtt"}. */
    public static final RabbitMqPlugin MQTT = new RabbitMqPlugin("mqtt", Value.MQTT);

    private static final Map<String, RabbitMqPlugin> constants =
            Map.ofEntries(
                    Map.entry("stream", STREAM),
                    Map.entry("shovel", SHOVEL),
                    Map.entry("federation", FEDERATION),
                    Map.entry("mqtt", MQTT));

    private final String value;
    private final Value variant;

    private RabbitMqPlugin(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RabbitMqPlugin holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RabbitMqPlugin of(String value) {
        RabbitMqPlugin constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RabbitMqPlugin(value, Value._UNKNOWN);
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
                    "unknown RabbitMqPlugin: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RabbitMqPlugin && Objects.equals(value, ((RabbitMqPlugin) o).value);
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
        /** The {@code STREAM} constant. */
        STREAM,
        /** The {@code SHOVEL} constant. */
        SHOVEL,
        /** The {@code FEDERATION} constant. */
        FEDERATION,
        /** The {@code MQTT} constant. */
        MQTT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code STREAM} constant. */
        STREAM,
        /** The {@code SHOVEL} constant. */
        SHOVEL,
        /** The {@code FEDERATION} constant. */
        FEDERATION,
        /** The {@code MQTT} constant. */
        MQTT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
