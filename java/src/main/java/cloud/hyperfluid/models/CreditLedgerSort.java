// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of the credit statement (<code>sort</code> on <code>GET .../credits/ledger
 * </code>). A closed vocabulary: the repository maps each variant to a fixed <code>ORDER BY</code>
 * fragment, so caller input never reaches the SQL.
 *
 * <p>Only the two orders a statement reads sensibly in. Each line carries the balance it left
 * behind (<code>balance_after_micro_credits</code>, stored when the line was written), so the value
 * stays right in any order, but a running balance only reads as one in time order.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CreditLedgerSort implements ToQueryParam {
    /** The value {@code "created_at"}. */
    public static final CreditLedgerSort CREATED_AT =
            new CreditLedgerSort("created_at", Value.CREATED_AT);

    /** The value {@code "amount"}. */
    public static final CreditLedgerSort AMOUNT = new CreditLedgerSort("amount", Value.AMOUNT);

    private static final Map<String, CreditLedgerSort> constants =
            Map.ofEntries(Map.entry("created_at", CREATED_AT), Map.entry("amount", AMOUNT));

    private final String value;
    private final Value variant;

    private CreditLedgerSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CreditLedgerSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CreditLedgerSort of(String value) {
        CreditLedgerSort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CreditLedgerSort(value, Value._UNKNOWN);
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
                    "unknown CreditLedgerSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CreditLedgerSort && Objects.equals(value, ((CreditLedgerSort) o).value);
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
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** The {@code AMOUNT} constant. */
        AMOUNT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** The {@code AMOUNT} constant. */
        AMOUNT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
