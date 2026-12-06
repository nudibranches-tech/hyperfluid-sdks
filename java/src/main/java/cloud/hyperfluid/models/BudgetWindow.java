// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which period a budget covers: one 2h slot, or the calendar month (D1).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BudgetWindow implements ToQueryParam {
    /** The value {@code "slot"}. */
    public static final BudgetWindow SLOT = new BudgetWindow("slot", Value.SLOT);

    /** The value {@code "month"}. */
    public static final BudgetWindow MONTH = new BudgetWindow("month", Value.MONTH);

    private static final Map<String, BudgetWindow> constants =
            Map.ofEntries(Map.entry("slot", SLOT), Map.entry("month", MONTH));

    private final String value;
    private final Value variant;

    private BudgetWindow(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BudgetWindow holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BudgetWindow of(String value) {
        BudgetWindow constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BudgetWindow(value, Value._UNKNOWN);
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
                    "unknown BudgetWindow: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BudgetWindow && Objects.equals(value, ((BudgetWindow) o).value);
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
        /** The {@code SLOT} constant. */
        SLOT,
        /** The {@code MONTH} constant. */
        MONTH
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SLOT} constant. */
        SLOT,
        /** The {@code MONTH} constant. */
        MONTH,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
