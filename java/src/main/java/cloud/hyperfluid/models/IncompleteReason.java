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
public final class IncompleteReason implements ToQueryParam {
    /** The value {@code "outdated"}. */
    public static final IncompleteReason OUTDATED =
            new IncompleteReason("outdated", Value.OUTDATED);

    /** The value {@code "last_scan_failed"}. */
    public static final IncompleteReason LAST_SCAN_FAILED =
            new IncompleteReason("last_scan_failed", Value.LAST_SCAN_FAILED);

    /** The value {@code "truncated"}. */
    public static final IncompleteReason TRUNCATED =
            new IncompleteReason("truncated", Value.TRUNCATED);

    private static final Map<String, IncompleteReason> constants =
            Map.ofEntries(
                    Map.entry("outdated", OUTDATED),
                    Map.entry("last_scan_failed", LAST_SCAN_FAILED),
                    Map.entry("truncated", TRUNCATED));

    private final String value;
    private final Value variant;

    private IncompleteReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown IncompleteReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static IncompleteReason of(String value) {
        IncompleteReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new IncompleteReason(value, Value._UNKNOWN);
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
                    "unknown IncompleteReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof IncompleteReason && Objects.equals(value, ((IncompleteReason) o).value);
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
        /** The {@code OUTDATED} constant. */
        OUTDATED,
        /** The {@code LAST_SCAN_FAILED} constant. */
        LAST_SCAN_FAILED,
        /** The {@code TRUNCATED} constant. */
        TRUNCATED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OUTDATED} constant. */
        OUTDATED,
        /** The {@code LAST_SCAN_FAILED} constant. */
        LAST_SCAN_FAILED,
        /** The {@code TRUNCATED} constant. */
        TRUNCATED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
