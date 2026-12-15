// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of the access inventory. No <code>sort</code> keeps the default order: by
 * principal, then each principal's lines as they are read. That default compares names
 * case-sensitively, while <code>principal</code> compares them case-insensitively, so the two can
 * differ where only the case of a name's first letters tells principals apart.
 *
 * <p>The server does not know the screen's translated labels, so the columns whose cell is a
 * sentence sort on what the sentence is built from: <code>what</code> on the role's name or the
 * permission key, <code>through</code> and <code>origin</code> on their kind. Empty values (an
 * organization-wide line under <code>where</code>, access without an end under <code>until</code>,
 * an unrecorded date or origin) come last in both directions.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AccessInventorySort implements ToQueryParam {
    /** The value {@code "principal"}. */
    public static final AccessInventorySort PRINCIPAL =
            new AccessInventorySort("principal", Value.PRINCIPAL);

    /** The value {@code "what"}. */
    public static final AccessInventorySort WHAT = new AccessInventorySort("what", Value.WHAT);

    /** The value {@code "where"}. */
    public static final AccessInventorySort WHERE = new AccessInventorySort("where", Value.WHERE);

    /** The value {@code "through"}. */
    public static final AccessInventorySort THROUGH =
            new AccessInventorySort("through", Value.THROUGH);

    /** The value {@code "origin"}. */
    public static final AccessInventorySort ORIGIN =
            new AccessInventorySort("origin", Value.ORIGIN);

    /** The value {@code "until"}. */
    public static final AccessInventorySort UNTIL = new AccessInventorySort("until", Value.UNTIL);

    /** The value {@code "created"}. */
    public static final AccessInventorySort CREATED =
            new AccessInventorySort("created", Value.CREATED);

    private static final Map<String, AccessInventorySort> constants =
            Map.ofEntries(
                    Map.entry("principal", PRINCIPAL),
                    Map.entry("what", WHAT),
                    Map.entry("where", WHERE),
                    Map.entry("through", THROUGH),
                    Map.entry("origin", ORIGIN),
                    Map.entry("until", UNTIL),
                    Map.entry("created", CREATED));

    private final String value;
    private final Value variant;

    private AccessInventorySort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AccessInventorySort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AccessInventorySort of(String value) {
        AccessInventorySort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AccessInventorySort(value, Value._UNKNOWN);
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
                    "unknown AccessInventorySort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AccessInventorySort
                && Objects.equals(value, ((AccessInventorySort) o).value);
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
        /** The {@code PRINCIPAL} constant. */
        PRINCIPAL,
        /** The {@code WHAT} constant. */
        WHAT,
        /** The {@code WHERE} constant. */
        WHERE,
        /** The {@code THROUGH} constant. */
        THROUGH,
        /** The {@code ORIGIN} constant. */
        ORIGIN,
        /** The {@code UNTIL} constant. */
        UNTIL,
        /** The {@code CREATED} constant. */
        CREATED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PRINCIPAL} constant. */
        PRINCIPAL,
        /** The {@code WHAT} constant. */
        WHAT,
        /** The {@code WHERE} constant. */
        WHERE,
        /** The {@code THROUGH} constant. */
        THROUGH,
        /** The {@code ORIGIN} constant. */
        ORIGIN,
        /** The {@code UNTIL} constant. */
        UNTIL,
        /** The {@code CREATED} constant. */
        CREATED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
