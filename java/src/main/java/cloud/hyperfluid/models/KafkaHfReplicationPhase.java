// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The phase of a replication, as the platform reports it. The row is <code>deleting</code> from the
 * user DELETE until the platform's cleanup removes it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class KafkaHfReplicationPhase implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final KafkaHfReplicationPhase PENDING =
            new KafkaHfReplicationPhase("pending", Value.PENDING);

    /** The value {@code "running"}. */
    public static final KafkaHfReplicationPhase RUNNING =
            new KafkaHfReplicationPhase("running", Value.RUNNING);

    /** The value {@code "failed"}. */
    public static final KafkaHfReplicationPhase FAILED =
            new KafkaHfReplicationPhase("failed", Value.FAILED);

    /** The value {@code "deleting"}. */
    public static final KafkaHfReplicationPhase DELETING =
            new KafkaHfReplicationPhase("deleting", Value.DELETING);

    private static final Map<String, KafkaHfReplicationPhase> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("running", RUNNING),
                    Map.entry("failed", FAILED),
                    Map.entry("deleting", DELETING));

    private final String value;
    private final Value variant;

    private KafkaHfReplicationPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaHfReplicationPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaHfReplicationPhase of(String value) {
        KafkaHfReplicationPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaHfReplicationPhase(value, Value._UNKNOWN);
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
                    "unknown KafkaHfReplicationPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaHfReplicationPhase
                && Objects.equals(value, ((KafkaHfReplicationPhase) o).value);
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
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code DELETING} constant. */
        DELETING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code DELETING} constant. */
        DELETING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
