// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where an extension is, as the operator last observed it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ExtensionPhase implements ToQueryParam {
    /** The value {@code "installing"}. */
    public static final ExtensionPhase INSTALLING =
            new ExtensionPhase("installing", Value.INSTALLING);

    /** The value {@code "installed"}. */
    public static final ExtensionPhase INSTALLED = new ExtensionPhase("installed", Value.INSTALLED);

    /** The value {@code "failed"}. */
    public static final ExtensionPhase FAILED = new ExtensionPhase("failed", Value.FAILED);

    /** The value {@code "absent"}. */
    public static final ExtensionPhase ABSENT = new ExtensionPhase("absent", Value.ABSENT);

    /** The value {@code "unmanaged"}. */
    public static final ExtensionPhase UNMANAGED = new ExtensionPhase("unmanaged", Value.UNMANAGED);

    private static final Map<String, ExtensionPhase> constants =
            Map.ofEntries(
                    Map.entry("installing", INSTALLING),
                    Map.entry("installed", INSTALLED),
                    Map.entry("failed", FAILED),
                    Map.entry("absent", ABSENT),
                    Map.entry("unmanaged", UNMANAGED));

    private final String value;
    private final Value variant;

    private ExtensionPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ExtensionPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ExtensionPhase of(String value) {
        ExtensionPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ExtensionPhase(value, Value._UNKNOWN);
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
                    "unknown ExtensionPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ExtensionPhase && Objects.equals(value, ((ExtensionPhase) o).value);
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
        /** The {@code INSTALLING} constant. */
        INSTALLING,
        /** The {@code INSTALLED} constant. */
        INSTALLED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code ABSENT} constant. */
        ABSENT,
        /** The {@code UNMANAGED} constant. */
        UNMANAGED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INSTALLING} constant. */
        INSTALLING,
        /** The {@code INSTALLED} constant. */
        INSTALLED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code ABSENT} constant. */
        ABSENT,
        /** The {@code UNMANAGED} constant. */
        UNMANAGED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
