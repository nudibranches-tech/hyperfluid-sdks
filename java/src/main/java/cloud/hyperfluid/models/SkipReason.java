// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why an invariant was skipped: never a pass in disguise.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SkipReason implements ToQueryParam {
    /** The value {@code "nothing_to_check"}. */
    public static final SkipReason NOTHING_TO_CHECK =
            new SkipReason("nothing_to_check", Value.NOTHING_TO_CHECK);

    /** The value {@code "not_checkable_yet"}. */
    public static final SkipReason NOT_CHECKABLE_YET =
            new SkipReason("not_checkable_yet", Value.NOT_CHECKABLE_YET);

    private static final Map<String, SkipReason> constants =
            Map.ofEntries(
                    Map.entry("nothing_to_check", NOTHING_TO_CHECK),
                    Map.entry("not_checkable_yet", NOT_CHECKABLE_YET));

    private final String value;
    private final Value variant;

    private SkipReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SkipReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SkipReason of(String value) {
        SkipReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SkipReason(value, Value._UNKNOWN);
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
                    "unknown SkipReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SkipReason && Objects.equals(value, ((SkipReason) o).value);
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
        /** The {@code NOTHING_TO_CHECK} constant. */
        NOTHING_TO_CHECK,
        /** The {@code NOT_CHECKABLE_YET} constant. */
        NOT_CHECKABLE_YET
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOTHING_TO_CHECK} constant. */
        NOTHING_TO_CHECK,
        /** The {@code NOT_CHECKABLE_YET} constant. */
        NOT_CHECKABLE_YET,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
