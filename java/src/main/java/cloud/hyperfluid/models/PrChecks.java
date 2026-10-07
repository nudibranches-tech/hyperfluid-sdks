// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Rolled-up CI status for a PR, derived from GitHub's <code>statusCheckRollup</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PrChecks implements ToQueryParam {
    /** The value {@code "none"}. */
    public static final PrChecks NONE = new PrChecks("none", Value.NONE);

    /** The value {@code "pending"}. */
    public static final PrChecks PENDING = new PrChecks("pending", Value.PENDING);

    /** The value {@code "success"}. */
    public static final PrChecks SUCCESS = new PrChecks("success", Value.SUCCESS);

    /** The value {@code "failure"}. */
    public static final PrChecks FAILURE = new PrChecks("failure", Value.FAILURE);

    private static final Map<String, PrChecks> constants =
            Map.ofEntries(
                    Map.entry("none", NONE),
                    Map.entry("pending", PENDING),
                    Map.entry("success", SUCCESS),
                    Map.entry("failure", FAILURE));

    private final String value;
    private final Value variant;

    private PrChecks(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PrChecks holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PrChecks of(String value) {
        PrChecks constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PrChecks(value, Value._UNKNOWN);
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
                    "unknown PrChecks: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PrChecks && Objects.equals(value, ((PrChecks) o).value);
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
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SUCCESS} constant. */
        SUCCESS,
        /** The {@code FAILURE} constant. */
        FAILURE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SUCCESS} constant. */
        SUCCESS,
        /** The {@code FAILURE} constant. */
        FAILURE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
