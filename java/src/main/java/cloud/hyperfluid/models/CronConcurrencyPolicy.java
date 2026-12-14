// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a CronJob does when a run is still going at the next scheduled time.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CronConcurrencyPolicy implements ToQueryParam {
    /** The value {@code "Allow"}. */
    public static final CronConcurrencyPolicy ALLOW =
            new CronConcurrencyPolicy("Allow", Value.ALLOW);

    /** The value {@code "Forbid"}. */
    public static final CronConcurrencyPolicy FORBID =
            new CronConcurrencyPolicy("Forbid", Value.FORBID);

    /** The value {@code "Replace"}. */
    public static final CronConcurrencyPolicy REPLACE =
            new CronConcurrencyPolicy("Replace", Value.REPLACE);

    private static final Map<String, CronConcurrencyPolicy> constants =
            Map.ofEntries(
                    Map.entry("Allow", ALLOW),
                    Map.entry("Forbid", FORBID),
                    Map.entry("Replace", REPLACE));

    private final String value;
    private final Value variant;

    private CronConcurrencyPolicy(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CronConcurrencyPolicy holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CronConcurrencyPolicy of(String value) {
        CronConcurrencyPolicy constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CronConcurrencyPolicy(value, Value._UNKNOWN);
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
                    "unknown CronConcurrencyPolicy: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CronConcurrencyPolicy
                && Objects.equals(value, ((CronConcurrencyPolicy) o).value);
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
        /** The {@code ALLOW} constant. */
        ALLOW,
        /** The {@code FORBID} constant. */
        FORBID,
        /** The {@code REPLACE} constant. */
        REPLACE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALLOW} constant. */
        ALLOW,
        /** The {@code FORBID} constant. */
        FORBID,
        /** The {@code REPLACE} constant. */
        REPLACE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
