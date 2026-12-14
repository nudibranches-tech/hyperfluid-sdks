// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a release carries no check for an Example, for the console to name and to point at what to
 * change.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class UnwrittenReason implements ToQueryParam {
    /** The value {@code "no_data"}. */
    public static final UnwrittenReason NO_DATA = new UnwrittenReason("no_data", Value.NO_DATA);

    /** The value {@code "no_model"}. */
    public static final UnwrittenReason NO_MODEL = new UnwrittenReason("no_model", Value.NO_MODEL);

    /** The value {@code "no_answer"}. */
    public static final UnwrittenReason NO_ANSWER =
            new UnwrittenReason("no_answer", Value.NO_ANSWER);

    /** The value {@code "refused"}. */
    public static final UnwrittenReason REFUSED = new UnwrittenReason("refused", Value.REFUSED);

    /** The value {@code "not_in_time"}. */
    public static final UnwrittenReason NOT_IN_TIME =
            new UnwrittenReason("not_in_time", Value.NOT_IN_TIME);

    /** The value {@code "unreadable"}. */
    public static final UnwrittenReason UNREADABLE =
            new UnwrittenReason("unreadable", Value.UNREADABLE);

    /** The value {@code "other"}. */
    public static final UnwrittenReason OTHER = new UnwrittenReason("other", Value.OTHER);

    private static final Map<String, UnwrittenReason> constants =
            Map.ofEntries(
                    Map.entry("no_data", NO_DATA),
                    Map.entry("no_model", NO_MODEL),
                    Map.entry("no_answer", NO_ANSWER),
                    Map.entry("refused", REFUSED),
                    Map.entry("not_in_time", NOT_IN_TIME),
                    Map.entry("unreadable", UNREADABLE),
                    Map.entry("other", OTHER));

    private final String value;
    private final Value variant;

    private UnwrittenReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown UnwrittenReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static UnwrittenReason of(String value) {
        UnwrittenReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new UnwrittenReason(value, Value._UNKNOWN);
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
                    "unknown UnwrittenReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof UnwrittenReason && Objects.equals(value, ((UnwrittenReason) o).value);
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
        /** The {@code NO_DATA} constant. */
        NO_DATA,
        /** The {@code NO_MODEL} constant. */
        NO_MODEL,
        /** The {@code NO_ANSWER} constant. */
        NO_ANSWER,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code NOT_IN_TIME} constant. */
        NOT_IN_TIME,
        /** The {@code UNREADABLE} constant. */
        UNREADABLE,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NO_DATA} constant. */
        NO_DATA,
        /** The {@code NO_MODEL} constant. */
        NO_MODEL,
        /** The {@code NO_ANSWER} constant. */
        NO_ANSWER,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code NOT_IN_TIME} constant. */
        NOT_IN_TIME,
        /** The {@code UNREADABLE} constant. */
        UNREADABLE,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
