// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class EligibilityVia implements ToQueryParam {
    /** The value {@code "role"}. */
    public static final EligibilityVia ROLE = new EligibilityVia("role", Value.ROLE);

    /** The value {@code "group"}. */
    public static final EligibilityVia GROUP = new EligibilityVia("group", Value.GROUP);

    /** The value {@code "direct"}. */
    public static final EligibilityVia DIRECT = new EligibilityVia("direct", Value.DIRECT);

    private static final Map<String, EligibilityVia> constants =
            Map.ofEntries(
                    Map.entry("role", ROLE),
                    Map.entry("group", GROUP),
                    Map.entry("direct", DIRECT));

    private final String value;
    private final Value variant;

    private EligibilityVia(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EligibilityVia holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EligibilityVia of(String value) {
        EligibilityVia constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EligibilityVia(value, Value._UNKNOWN);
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
                    "unknown EligibilityVia: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EligibilityVia && Objects.equals(value, ((EligibilityVia) o).value);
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
        /** The {@code ROLE} constant. */
        ROLE,
        /** The {@code GROUP} constant. */
        GROUP,
        /** The {@code DIRECT} constant. */
        DIRECT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ROLE} constant. */
        ROLE,
        /** The {@code GROUP} constant. */
        GROUP,
        /** The {@code DIRECT} constant. */
        DIRECT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
