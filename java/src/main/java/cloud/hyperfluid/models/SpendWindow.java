// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a ceiling is measured over.
 *
 * <p>Three of the four are rolling. A calendar window lets a caller spend its whole day in the last
 * minute of one and again in the first minute of the next, which is exactly the burst a ceiling
 * exists to prevent. <code>Monthly</code> is the calendar month anyway, because that is what an
 * invoice is and a monthly ceiling that straddles two invoices explains nothing to the person
 * reading them.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SpendWindow implements ToQueryParam {
    /** The value {@code "rolling4h"}. */
    public static final SpendWindow ROLLING4H = new SpendWindow("rolling4h", Value.ROLLING4H);

    /** The value {@code "daily"}. */
    public static final SpendWindow DAILY = new SpendWindow("daily", Value.DAILY);

    /** The value {@code "weekly"}. */
    public static final SpendWindow WEEKLY = new SpendWindow("weekly", Value.WEEKLY);

    /** The value {@code "monthly"}. */
    public static final SpendWindow MONTHLY = new SpendWindow("monthly", Value.MONTHLY);

    private static final Map<String, SpendWindow> constants =
            Map.ofEntries(
                    Map.entry("rolling4h", ROLLING4H),
                    Map.entry("daily", DAILY),
                    Map.entry("weekly", WEEKLY),
                    Map.entry("monthly", MONTHLY));

    private final String value;
    private final Value variant;

    private SpendWindow(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SpendWindow holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SpendWindow of(String value) {
        SpendWindow constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SpendWindow(value, Value._UNKNOWN);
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
                    "unknown SpendWindow: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SpendWindow && Objects.equals(value, ((SpendWindow) o).value);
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
        /** The {@code ROLLING4H} constant. */
        ROLLING4H,
        /** The {@code DAILY} constant. */
        DAILY,
        /** The {@code WEEKLY} constant. */
        WEEKLY,
        /** The {@code MONTHLY} constant. */
        MONTHLY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ROLLING4H} constant. */
        ROLLING4H,
        /** The {@code DAILY} constant. */
        DAILY,
        /** The {@code WEEKLY} constant. */
        WEEKLY,
        /** The {@code MONTHLY} constant. */
        MONTHLY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
