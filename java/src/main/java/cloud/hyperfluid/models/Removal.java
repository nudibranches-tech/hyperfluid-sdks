// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What removing a resource from the Spec does to what the platform made of it, by its kind's
 * decommission semantics: an attached resource is only detached (never deleted, it is the
 * organization's), a key is revoked, anything else is kept, detached, until "Delete data".
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Removal implements ToQueryParam {
    /** The value {@code "detach"}. */
    public static final Removal DETACH = new Removal("detach", Value.DETACH);

    /** The value {@code "revoke"}. */
    public static final Removal REVOKE = new Removal("revoke", Value.REVOKE);

    /** The value {@code "retain"}. */
    public static final Removal RETAIN = new Removal("retain", Value.RETAIN);

    private static final Map<String, Removal> constants =
            Map.ofEntries(
                    Map.entry("detach", DETACH),
                    Map.entry("revoke", REVOKE),
                    Map.entry("retain", RETAIN));

    private final String value;
    private final Value variant;

    private Removal(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Removal holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Removal of(String value) {
        Removal constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Removal(value, Value._UNKNOWN);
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
            throw new cloud.hyperfluid.exceptions.InvalidDataException("unknown Removal: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Removal && Objects.equals(value, ((Removal) o).value);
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
        /** The {@code DETACH} constant. */
        DETACH,
        /** The {@code REVOKE} constant. */
        REVOKE,
        /** The {@code RETAIN} constant. */
        RETAIN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DETACH} constant. */
        DETACH,
        /** The {@code REVOKE} constant. */
        REVOKE,
        /** The {@code RETAIN} constant. */
        RETAIN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
