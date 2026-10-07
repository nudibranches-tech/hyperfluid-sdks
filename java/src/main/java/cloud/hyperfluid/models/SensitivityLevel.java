// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sensitivity level for data classification
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SensitivityLevel implements ToQueryParam {
    /** The value {@code "public"}. */
    public static final SensitivityLevel PUBLIC = new SensitivityLevel("public", Value.PUBLIC);

    /** The value {@code "internal"}. */
    public static final SensitivityLevel INTERNAL =
            new SensitivityLevel("internal", Value.INTERNAL);

    /** The value {@code "confidential"}. */
    public static final SensitivityLevel CONFIDENTIAL =
            new SensitivityLevel("confidential", Value.CONFIDENTIAL);

    /** The value {@code "restricted"}. */
    public static final SensitivityLevel RESTRICTED =
            new SensitivityLevel("restricted", Value.RESTRICTED);

    private static final Map<String, SensitivityLevel> constants =
            Map.ofEntries(
                    Map.entry("public", PUBLIC),
                    Map.entry("internal", INTERNAL),
                    Map.entry("confidential", CONFIDENTIAL),
                    Map.entry("restricted", RESTRICTED));

    private final String value;
    private final Value variant;

    private SensitivityLevel(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SensitivityLevel holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SensitivityLevel of(String value) {
        SensitivityLevel constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SensitivityLevel(value, Value._UNKNOWN);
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
                    "unknown SensitivityLevel: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SensitivityLevel && Objects.equals(value, ((SensitivityLevel) o).value);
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
        /** The {@code PUBLIC} constant. */
        PUBLIC,
        /** The {@code INTERNAL} constant. */
        INTERNAL,
        /** The {@code CONFIDENTIAL} constant. */
        CONFIDENTIAL,
        /** The {@code RESTRICTED} constant. */
        RESTRICTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PUBLIC} constant. */
        PUBLIC,
        /** The {@code INTERNAL} constant. */
        INTERNAL,
        /** The {@code CONFIDENTIAL} constant. */
        CONFIDENTIAL,
        /** The {@code RESTRICTED} constant. */
        RESTRICTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
