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
public final class KafkaTopicDrift implements ToQueryParam {
    /** The value {@code "in_sync"}. */
    public static final KafkaTopicDrift IN_SYNC = new KafkaTopicDrift("in_sync", Value.IN_SYNC);

    /** The value {@code "unmanaged"}. */
    public static final KafkaTopicDrift UNMANAGED =
            new KafkaTopicDrift("unmanaged", Value.UNMANAGED);

    /** The value {@code "missing_on_broker"}. */
    public static final KafkaTopicDrift MISSING_ON_BROKER =
            new KafkaTopicDrift("missing_on_broker", Value.MISSING_ON_BROKER);

    /** The value {@code "unknown"}. */
    public static final KafkaTopicDrift UNKNOWN = new KafkaTopicDrift("unknown", Value.UNKNOWN);

    private static final Map<String, KafkaTopicDrift> constants =
            Map.ofEntries(
                    Map.entry("in_sync", IN_SYNC),
                    Map.entry("unmanaged", UNMANAGED),
                    Map.entry("missing_on_broker", MISSING_ON_BROKER),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private KafkaTopicDrift(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaTopicDrift holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaTopicDrift of(String value) {
        KafkaTopicDrift constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaTopicDrift(value, Value._UNKNOWN);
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
                    "unknown KafkaTopicDrift: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaTopicDrift && Objects.equals(value, ((KafkaTopicDrift) o).value);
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
        /** The {@code IN_SYNC} constant. */
        IN_SYNC,
        /** The {@code UNMANAGED} constant. */
        UNMANAGED,
        /** The {@code MISSING_ON_BROKER} constant. */
        MISSING_ON_BROKER,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code IN_SYNC} constant. */
        IN_SYNC,
        /** The {@code UNMANAGED} constant. */
        UNMANAGED,
        /** The {@code MISSING_ON_BROKER} constant. */
        MISSING_ON_BROKER,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
