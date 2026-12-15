// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether the environment's task pods have a network path to a foreign row's host and port, read
 * from what the operator renders (C26). Advisory only (D11): never a control.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ForeignConnectionReachability implements ToQueryParam {
    /** The value {@code "open"}. */
    public static final ForeignConnectionReachability OPEN =
            new ForeignConnectionReachability("open", Value.OPEN);

    /** The value {@code "no_path"}. */
    public static final ForeignConnectionReachability NO_PATH =
            new ForeignConnectionReachability("no_path", Value.NO_PATH);

    /** The value {@code "disabled_by_rule"}. */
    public static final ForeignConnectionReachability DISABLED_BY_RULE =
            new ForeignConnectionReachability("disabled_by_rule", Value.DISABLED_BY_RULE);

    /** The value {@code "unknown"}. */
    public static final ForeignConnectionReachability UNKNOWN =
            new ForeignConnectionReachability("unknown", Value.UNKNOWN);

    private static final Map<String, ForeignConnectionReachability> constants =
            Map.ofEntries(
                    Map.entry("open", OPEN),
                    Map.entry("no_path", NO_PATH),
                    Map.entry("disabled_by_rule", DISABLED_BY_RULE),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private ForeignConnectionReachability(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ForeignConnectionReachability holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ForeignConnectionReachability of(String value) {
        ForeignConnectionReachability constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new ForeignConnectionReachability(value, Value._UNKNOWN);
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
                    "unknown ForeignConnectionReachability: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ForeignConnectionReachability
                && Objects.equals(value, ((ForeignConnectionReachability) o).value);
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
        /** The {@code OPEN} constant. */
        OPEN,
        /** The {@code NO_PATH} constant. */
        NO_PATH,
        /** The {@code DISABLED_BY_RULE} constant. */
        DISABLED_BY_RULE,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OPEN} constant. */
        OPEN,
        /** The {@code NO_PATH} constant. */
        NO_PATH,
        /** The {@code DISABLED_BY_RULE} constant. */
        DISABLED_BY_RULE,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
