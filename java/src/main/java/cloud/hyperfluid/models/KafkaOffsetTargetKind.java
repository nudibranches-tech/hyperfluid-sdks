// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a reset moves the offsets to.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class KafkaOffsetTargetKind implements ToQueryParam {
    /** The value {@code "earliest"}. */
    public static final KafkaOffsetTargetKind EARLIEST =
            new KafkaOffsetTargetKind("earliest", Value.EARLIEST);

    /** The value {@code "latest"}. */
    public static final KafkaOffsetTargetKind LATEST =
            new KafkaOffsetTargetKind("latest", Value.LATEST);

    /** The value {@code "timestamp"}. */
    public static final KafkaOffsetTargetKind TIMESTAMP =
            new KafkaOffsetTargetKind("timestamp", Value.TIMESTAMP);

    /** The value {@code "offset"}. */
    public static final KafkaOffsetTargetKind OFFSET =
            new KafkaOffsetTargetKind("offset", Value.OFFSET);

    private static final Map<String, KafkaOffsetTargetKind> constants =
            Map.ofEntries(
                    Map.entry("earliest", EARLIEST),
                    Map.entry("latest", LATEST),
                    Map.entry("timestamp", TIMESTAMP),
                    Map.entry("offset", OFFSET));

    private final String value;
    private final Value variant;

    private KafkaOffsetTargetKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaOffsetTargetKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaOffsetTargetKind of(String value) {
        KafkaOffsetTargetKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaOffsetTargetKind(value, Value._UNKNOWN);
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
                    "unknown KafkaOffsetTargetKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaOffsetTargetKind
                && Objects.equals(value, ((KafkaOffsetTargetKind) o).value);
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
        /** The {@code TIMESTAMP} constant. */
        TIMESTAMP,
        /** The {@code OFFSET} constant. */
        OFFSET
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EARLIEST} constant. */
        EARLIEST,
        /** The {@code LATEST} constant. */
        LATEST,
        /** The {@code TIMESTAMP} constant. */
        TIMESTAMP,
        /** The {@code OFFSET} constant. */
        OFFSET,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
