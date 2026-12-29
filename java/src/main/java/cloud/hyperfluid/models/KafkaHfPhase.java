// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The lifecycle of a client or an access row, as the platform reports it. <code>deleting</code> is
 * also set as soon as a user deletes it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class KafkaHfPhase implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final KafkaHfPhase PENDING = new KafkaHfPhase("pending", Value.PENDING);

    /** The value {@code "ready"}. */
    public static final KafkaHfPhase READY = new KafkaHfPhase("ready", Value.READY);

    /** The value {@code "failed"}. */
    public static final KafkaHfPhase FAILED = new KafkaHfPhase("failed", Value.FAILED);

    /** The value {@code "deleting"}. */
    public static final KafkaHfPhase DELETING = new KafkaHfPhase("deleting", Value.DELETING);

    private static final Map<String, KafkaHfPhase> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("ready", READY),
                    Map.entry("failed", FAILED),
                    Map.entry("deleting", DELETING));

    private final String value;
    private final Value variant;

    private KafkaHfPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaHfPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaHfPhase of(String value) {
        KafkaHfPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaHfPhase(value, Value._UNKNOWN);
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
                    "unknown KafkaHfPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaHfPhase && Objects.equals(value, ((KafkaHfPhase) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code DELETING} constant. */
        DELETING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code DELETING} constant. */
        DELETING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
