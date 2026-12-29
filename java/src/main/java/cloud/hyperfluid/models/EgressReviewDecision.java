// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a reviewer decided on a proposed item: the organization's reviewers accept, refuse or
 * escalate; the cockpit accepts or refuses an escalated one.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EgressReviewDecision implements ToQueryParam {
    /** The value {@code "accepted"}. */
    public static final EgressReviewDecision ACCEPTED =
            new EgressReviewDecision("accepted", Value.ACCEPTED);

    /** The value {@code "refused"}. */
    public static final EgressReviewDecision REFUSED =
            new EgressReviewDecision("refused", Value.REFUSED);

    /** The value {@code "escalated"}. */
    public static final EgressReviewDecision ESCALATED =
            new EgressReviewDecision("escalated", Value.ESCALATED);

    /** The value {@code "cockpit_accepted"}. */
    public static final EgressReviewDecision COCKPIT_ACCEPTED =
            new EgressReviewDecision("cockpit_accepted", Value.COCKPIT_ACCEPTED);

    /** The value {@code "cockpit_refused"}. */
    public static final EgressReviewDecision COCKPIT_REFUSED =
            new EgressReviewDecision("cockpit_refused", Value.COCKPIT_REFUSED);

    private static final Map<String, EgressReviewDecision> constants =
            Map.ofEntries(
                    Map.entry("accepted", ACCEPTED),
                    Map.entry("refused", REFUSED),
                    Map.entry("escalated", ESCALATED),
                    Map.entry("cockpit_accepted", COCKPIT_ACCEPTED),
                    Map.entry("cockpit_refused", COCKPIT_REFUSED));

    private final String value;
    private final Value variant;

    private EgressReviewDecision(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EgressReviewDecision holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EgressReviewDecision of(String value) {
        EgressReviewDecision constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EgressReviewDecision(value, Value._UNKNOWN);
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
                    "unknown EgressReviewDecision: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EgressReviewDecision
                && Objects.equals(value, ((EgressReviewDecision) o).value);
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
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code ESCALATED} constant. */
        ESCALATED,
        /** The {@code COCKPIT_ACCEPTED} constant. */
        COCKPIT_ACCEPTED,
        /** The {@code COCKPIT_REFUSED} constant. */
        COCKPIT_REFUSED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code ESCALATED} constant. */
        ESCALATED,
        /** The {@code COCKPIT_ACCEPTED} constant. */
        COCKPIT_ACCEPTED,
        /** The {@code COCKPIT_REFUSED} constant. */
        COCKPIT_REFUSED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
