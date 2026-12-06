// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a decision came out as it did, as far as the caller may be told: the layer of the policy that
 * decided, never what it read.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ExplainReason implements ToQueryParam {
    /** The value {@code "allowed"}. */
    public static final ExplainReason ALLOWED = new ExplainReason("allowed", Value.ALLOWED);

    /** The value {@code "no_grant"}. */
    public static final ExplainReason NO_GRANT = new ExplainReason("no_grant", Value.NO_GRANT);

    /** The value {@code "explicit_deny"}. */
    public static final ExplainReason EXPLICIT_DENY =
            new ExplainReason("explicit_deny", Value.EXPLICIT_DENY);

    /** The value {@code "guardrail_blocked"}. */
    public static final ExplainReason GUARDRAIL_BLOCKED =
            new ExplainReason("guardrail_blocked", Value.GUARDRAIL_BLOCKED);

    /** The value {@code "unavailable"}. */
    public static final ExplainReason UNAVAILABLE =
            new ExplainReason("unavailable", Value.UNAVAILABLE);

    private static final Map<String, ExplainReason> constants =
            Map.ofEntries(
                    Map.entry("allowed", ALLOWED),
                    Map.entry("no_grant", NO_GRANT),
                    Map.entry("explicit_deny", EXPLICIT_DENY),
                    Map.entry("guardrail_blocked", GUARDRAIL_BLOCKED),
                    Map.entry("unavailable", UNAVAILABLE));

    private final String value;
    private final Value variant;

    private ExplainReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ExplainReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ExplainReason of(String value) {
        ExplainReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ExplainReason(value, Value._UNKNOWN);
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
                    "unknown ExplainReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ExplainReason && Objects.equals(value, ((ExplainReason) o).value);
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
        /** The {@code ALLOWED} constant. */
        ALLOWED,
        /** The {@code NO_GRANT} constant. */
        NO_GRANT,
        /** The {@code EXPLICIT_DENY} constant. */
        EXPLICIT_DENY,
        /** The {@code GUARDRAIL_BLOCKED} constant. */
        GUARDRAIL_BLOCKED,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALLOWED} constant. */
        ALLOWED,
        /** The {@code NO_GRANT} constant. */
        NO_GRANT,
        /** The {@code EXPLICIT_DENY} constant. */
        EXPLICIT_DENY,
        /** The {@code GUARDRAIL_BLOCKED} constant. */
        GUARDRAIL_BLOCKED,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
