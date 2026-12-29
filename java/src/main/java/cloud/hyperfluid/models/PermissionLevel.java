// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Permission level granted to the user on the target database.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PermissionLevel implements ToQueryParam {
    /** The value {@code "viewer"}. */
    public static final PermissionLevel VIEWER = new PermissionLevel("viewer", Value.VIEWER);

    /** The value {@code "editor"}. */
    public static final PermissionLevel EDITOR = new PermissionLevel("editor", Value.EDITOR);

    /** The value {@code "writer"}. */
    public static final PermissionLevel WRITER = new PermissionLevel("writer", Value.WRITER);

    private static final Map<String, PermissionLevel> constants =
            Map.ofEntries(
                    Map.entry("viewer", VIEWER),
                    Map.entry("editor", EDITOR),
                    Map.entry("writer", WRITER));

    private final String value;
    private final Value variant;

    private PermissionLevel(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PermissionLevel holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PermissionLevel of(String value) {
        PermissionLevel constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PermissionLevel(value, Value._UNKNOWN);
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
                    "unknown PermissionLevel: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PermissionLevel && Objects.equals(value, ((PermissionLevel) o).value);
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
        /** The {@code WRITER} constant. */
        WRITER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VIEWER} constant. */
        VIEWER,
        /** The {@code EDITOR} constant. */
        EDITOR,
        /** The {@code WRITER} constant. */
        WRITER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
