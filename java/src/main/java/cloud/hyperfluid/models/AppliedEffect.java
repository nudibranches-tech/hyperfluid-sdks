// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What applying an approved permission or role request did to the access of the requester (ADR-0077
 * cycle 2, B6). Stored in <code>requests.result</code> as <code>applied_effect</code>, so the
 * response tells the truth instead of the console recomputing it from the clock.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AppliedEffect implements ToQueryParam {
    /** The value {@code "created"}. */
    public static final AppliedEffect CREATED = new AppliedEffect("created", Value.CREATED);

    /** The value {@code "extended"}. */
    public static final AppliedEffect EXTENDED = new AppliedEffect("extended", Value.EXTENDED);

    /** The value {@code "made_permanent"}. */
    public static final AppliedEffect MADE_PERMANENT =
            new AppliedEffect("made_permanent", Value.MADE_PERMANENT);

    /** The value {@code "already_held"}. */
    public static final AppliedEffect ALREADY_HELD =
            new AppliedEffect("already_held", Value.ALREADY_HELD);

    /** The value {@code "org_wide_role"}. */
    public static final AppliedEffect ORG_WIDE_ROLE =
            new AppliedEffect("org_wide_role", Value.ORG_WIDE_ROLE);

    private static final Map<String, AppliedEffect> constants =
            Map.ofEntries(
                    Map.entry("created", CREATED),
                    Map.entry("extended", EXTENDED),
                    Map.entry("made_permanent", MADE_PERMANENT),
                    Map.entry("already_held", ALREADY_HELD),
                    Map.entry("org_wide_role", ORG_WIDE_ROLE));

    private final String value;
    private final Value variant;

    private AppliedEffect(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AppliedEffect holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AppliedEffect of(String value) {
        AppliedEffect constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AppliedEffect(value, Value._UNKNOWN);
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
                    "unknown AppliedEffect: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AppliedEffect && Objects.equals(value, ((AppliedEffect) o).value);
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
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code EXTENDED} constant. */
        EXTENDED,
        /** The {@code MADE_PERMANENT} constant. */
        MADE_PERMANENT,
        /** The {@code ALREADY_HELD} constant. */
        ALREADY_HELD,
        /** The {@code ORG_WIDE_ROLE} constant. */
        ORG_WIDE_ROLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code EXTENDED} constant. */
        EXTENDED,
        /** The {@code MADE_PERMANENT} constant. */
        MADE_PERMANENT,
        /** The {@code ALREADY_HELD} constant. */
        ALREADY_HELD,
        /** The {@code ORG_WIDE_ROLE} constant. */
        ORG_WIDE_ROLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
