// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The three built-in role bundles. They are seeded as ordinary editable rows in <code>roles</code>
 * (<code>is_system = true</code>); the ranking here is used **only** to compute the *initial*
 * bundle contents at seed time (a higher tier inherits everything the tiers below it get by
 * default). Enforcement never compares these literals.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SystemRole implements ToQueryParam {
    /** The value {@code "viewer"}. */
    public static final SystemRole VIEWER = new SystemRole("viewer", Value.VIEWER);

    /** The value {@code "editor"}. */
    public static final SystemRole EDITOR = new SystemRole("editor", Value.EDITOR);

    /** The value {@code "owner"}. */
    public static final SystemRole OWNER = new SystemRole("owner", Value.OWNER);

    private static final Map<String, SystemRole> constants =
            Map.ofEntries(
                    Map.entry("viewer", VIEWER),
                    Map.entry("editor", EDITOR),
                    Map.entry("owner", OWNER));

    private final String value;
    private final Value variant;

    private SystemRole(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SystemRole holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SystemRole of(String value) {
        SystemRole constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SystemRole(value, Value._UNKNOWN);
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
                    "unknown SystemRole: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SystemRole && Objects.equals(value, ((SystemRole) o).value);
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
        /** The {@code VIEWER} constant. */
        VIEWER,
        /** The {@code EDITOR} constant. */
        EDITOR,
        /** The {@code OWNER} constant. */
        OWNER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VIEWER} constant. */
        VIEWER,
        /** The {@code EDITOR} constant. */
        EDITOR,
        /** The {@code OWNER} constant. */
        OWNER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
