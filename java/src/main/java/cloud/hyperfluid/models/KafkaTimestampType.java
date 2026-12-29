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
public final class KafkaTimestampType implements ToQueryParam {
    /** The value {@code "create_time"}. */
    public static final KafkaTimestampType CREATE_TIME =
            new KafkaTimestampType("create_time", Value.CREATE_TIME);

    /** The value {@code "log_append_time"}. */
    public static final KafkaTimestampType LOG_APPEND_TIME =
            new KafkaTimestampType("log_append_time", Value.LOG_APPEND_TIME);

    private static final Map<String, KafkaTimestampType> constants =
            Map.ofEntries(
                    Map.entry("create_time", CREATE_TIME),
                    Map.entry("log_append_time", LOG_APPEND_TIME));

    private final String value;
    private final Value variant;

    private KafkaTimestampType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaTimestampType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaTimestampType of(String value) {
        KafkaTimestampType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaTimestampType(value, Value._UNKNOWN);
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
                    "unknown KafkaTimestampType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaTimestampType
                && Objects.equals(value, ((KafkaTimestampType) o).value);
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
        /** The {@code CREATE_TIME} constant. */
        CREATE_TIME,
        /** The {@code LOG_APPEND_TIME} constant. */
        LOG_APPEND_TIME
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATE_TIME} constant. */
        CREATE_TIME,
        /** The {@code LOG_APPEND_TIME} constant. */
        LOG_APPEND_TIME,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
