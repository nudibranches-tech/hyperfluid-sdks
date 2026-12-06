// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What creating the request would answer.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PreviewOutcome implements ToQueryParam {
    /** The value {@code "ready"}. */
    public static final PreviewOutcome READY = new PreviewOutcome("ready", Value.READY);

    /** The value {@code "not_enough_approvers"}. */
    public static final PreviewOutcome NOT_ENOUGH_APPROVERS =
            new PreviewOutcome("not_enough_approvers", Value.NOT_ENOUGH_APPROVERS);

    /** The value {@code "already_open"}. */
    public static final PreviewOutcome ALREADY_OPEN =
            new PreviewOutcome("already_open", Value.ALREADY_OPEN);

    /** The value {@code "different_open"}. */
    public static final PreviewOutcome DIFFERENT_OPEN =
            new PreviewOutcome("different_open", Value.DIFFERENT_OPEN);

    /** The value {@code "too_many_open"}. */
    public static final PreviewOutcome TOO_MANY_OPEN =
            new PreviewOutcome("too_many_open", Value.TOO_MANY_OPEN);

    /** The value {@code "rate_limited"}. */
    public static final PreviewOutcome RATE_LIMITED =
            new PreviewOutcome("rate_limited", Value.RATE_LIMITED);

    /** The value {@code "refused"}. */
    public static final PreviewOutcome REFUSED = new PreviewOutcome("refused", Value.REFUSED);

    private static final Map<String, PreviewOutcome> constants =
            Map.ofEntries(
                    Map.entry("ready", READY),
                    Map.entry("not_enough_approvers", NOT_ENOUGH_APPROVERS),
                    Map.entry("already_open", ALREADY_OPEN),
                    Map.entry("different_open", DIFFERENT_OPEN),
                    Map.entry("too_many_open", TOO_MANY_OPEN),
                    Map.entry("rate_limited", RATE_LIMITED),
                    Map.entry("refused", REFUSED));

    private final String value;
    private final Value variant;

    private PreviewOutcome(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PreviewOutcome holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PreviewOutcome of(String value) {
        PreviewOutcome constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PreviewOutcome(value, Value._UNKNOWN);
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
                    "unknown PreviewOutcome: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PreviewOutcome && Objects.equals(value, ((PreviewOutcome) o).value);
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
        /** The {@code READY} constant. */
        READY,
        /** The {@code NOT_ENOUGH_APPROVERS} constant. */
        NOT_ENOUGH_APPROVERS,
        /** The {@code ALREADY_OPEN} constant. */
        ALREADY_OPEN,
        /** The {@code DIFFERENT_OPEN} constant. */
        DIFFERENT_OPEN,
        /** The {@code TOO_MANY_OPEN} constant. */
        TOO_MANY_OPEN,
        /** The {@code RATE_LIMITED} constant. */
        RATE_LIMITED,
        /** The {@code REFUSED} constant. */
        REFUSED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READY} constant. */
        READY,
        /** The {@code NOT_ENOUGH_APPROVERS} constant. */
        NOT_ENOUGH_APPROVERS,
        /** The {@code ALREADY_OPEN} constant. */
        ALREADY_OPEN,
        /** The {@code DIFFERENT_OPEN} constant. */
        DIFFERENT_OPEN,
        /** The {@code TOO_MANY_OPEN} constant. */
        TOO_MANY_OPEN,
        /** The {@code RATE_LIMITED} constant. */
        RATE_LIMITED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
