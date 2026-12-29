// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a read starts.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class KafkaReadFrom implements ToQueryParam {
    /** The value {@code "earliest"}. */
    public static final KafkaReadFrom EARLIEST = new KafkaReadFrom("earliest", Value.EARLIEST);

    /** The value {@code "latest"}. */
    public static final KafkaReadFrom LATEST = new KafkaReadFrom("latest", Value.LATEST);

    /** The value {@code "offset"}. */
    public static final KafkaReadFrom OFFSET = new KafkaReadFrom("offset", Value.OFFSET);

    /** The value {@code "timestamp"}. */
    public static final KafkaReadFrom TIMESTAMP = new KafkaReadFrom("timestamp", Value.TIMESTAMP);

    private static final Map<String, KafkaReadFrom> constants =
            Map.ofEntries(
                    Map.entry("earliest", EARLIEST),
                    Map.entry("latest", LATEST),
                    Map.entry("offset", OFFSET),
                    Map.entry("timestamp", TIMESTAMP));

    private final String value;
    private final Value variant;

    private KafkaReadFrom(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaReadFrom holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaReadFrom of(String value) {
        KafkaReadFrom constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaReadFrom(value, Value._UNKNOWN);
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
                    "unknown KafkaReadFrom: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaReadFrom && Objects.equals(value, ((KafkaReadFrom) o).value);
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
        /** The {@code EARLIEST} constant. */
        EARLIEST,
        /** The {@code LATEST} constant. */
        LATEST,
        /** The {@code OFFSET} constant. */
        OFFSET,
        /** The {@code TIMESTAMP} constant. */
        TIMESTAMP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EARLIEST} constant. */
        EARLIEST,
        /** The {@code LATEST} constant. */
        LATEST,
        /** The {@code OFFSET} constant. */
        OFFSET,
        /** The {@code TIMESTAMP} constant. */
        TIMESTAMP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
