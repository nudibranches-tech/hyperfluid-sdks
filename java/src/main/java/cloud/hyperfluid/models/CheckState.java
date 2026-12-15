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
public final class CheckState implements ToQueryParam {
    /** The value {@code "described"}. */
    public static final CheckState DESCRIBED = new CheckState("described", Value.DESCRIBED);

    /** The value {@code "checked"}. */
    public static final CheckState CHECKED = new CheckState("checked", Value.CHECKED);

    /** The value {@code "failing"}. */
    public static final CheckState FAILING = new CheckState("failing", Value.FAILING);

    private static final Map<String, CheckState> constants =
            Map.ofEntries(
                    Map.entry("described", DESCRIBED),
                    Map.entry("checked", CHECKED),
                    Map.entry("failing", FAILING));

    private final String value;
    private final Value variant;

    private CheckState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CheckState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CheckState of(String value) {
        CheckState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CheckState(value, Value._UNKNOWN);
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
                    "unknown CheckState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CheckState && Objects.equals(value, ((CheckState) o).value);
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
        /** The {@code DESCRIBED} constant. */
        DESCRIBED,
        /** The {@code CHECKED} constant. */
        CHECKED,
        /** The {@code FAILING} constant. */
        FAILING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DESCRIBED} constant. */
        DESCRIBED,
        /** The {@code CHECKED} constant. */
        CHECKED,
        /** The {@code FAILING} constant. */
        FAILING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
