// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How the replicas of a <code>ContainerApp</code> reach one persistent volume.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PersistenceAccess implements ToQueryParam {
    /** The value {@code "exclusive"}. */
    public static final PersistenceAccess EXCLUSIVE =
            new PersistenceAccess("exclusive", Value.EXCLUSIVE);

    /** The value {@code "shared"}. */
    public static final PersistenceAccess SHARED = new PersistenceAccess("shared", Value.SHARED);

    /** The value {@code "perReplica"}. */
    public static final PersistenceAccess PER_REPLICA =
            new PersistenceAccess("perReplica", Value.PER_REPLICA);

    private static final Map<String, PersistenceAccess> constants =
            Map.ofEntries(
                    Map.entry("exclusive", EXCLUSIVE),
                    Map.entry("shared", SHARED),
                    Map.entry("perReplica", PER_REPLICA));

    private final String value;
    private final Value variant;

    private PersistenceAccess(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PersistenceAccess holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PersistenceAccess of(String value) {
        PersistenceAccess constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PersistenceAccess(value, Value._UNKNOWN);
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
                    "unknown PersistenceAccess: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PersistenceAccess
                && Objects.equals(value, ((PersistenceAccess) o).value);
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
        /** The {@code EXCLUSIVE} constant. */
        EXCLUSIVE,
        /** The {@code SHARED} constant. */
        SHARED,
        /** The {@code PER_REPLICA} constant. */
        PER_REPLICA
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EXCLUSIVE} constant. */
        EXCLUSIVE,
        /** The {@code SHARED} constant. */
        SHARED,
        /** The {@code PER_REPLICA} constant. */
        PER_REPLICA,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
