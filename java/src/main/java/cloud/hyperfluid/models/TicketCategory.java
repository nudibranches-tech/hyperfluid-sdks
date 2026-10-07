// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What the ticket is about, chosen by the reporter. Used to route triage, not to change behaviour.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TicketCategory implements ToQueryParam {
    /** The value {@code "technical"}. */
    public static final TicketCategory TECHNICAL = new TicketCategory("technical", Value.TECHNICAL);

    /** The value {@code "billing"}. */
    public static final TicketCategory BILLING = new TicketCategory("billing", Value.BILLING);

    /** The value {@code "quota"}. */
    public static final TicketCategory QUOTA = new TicketCategory("quota", Value.QUOTA);

    /** The value {@code "bug"}. */
    public static final TicketCategory BUG = new TicketCategory("bug", Value.BUG);

    /** The value {@code "feature_request"}. */
    public static final TicketCategory FEATURE_REQUEST =
            new TicketCategory("feature_request", Value.FEATURE_REQUEST);

    /** The value {@code "other"}. */
    public static final TicketCategory OTHER = new TicketCategory("other", Value.OTHER);

    private static final Map<String, TicketCategory> constants =
            Map.ofEntries(
                    Map.entry("technical", TECHNICAL),
                    Map.entry("billing", BILLING),
                    Map.entry("quota", QUOTA),
                    Map.entry("bug", BUG),
                    Map.entry("feature_request", FEATURE_REQUEST),
                    Map.entry("other", OTHER));

    private final String value;
    private final Value variant;

    private TicketCategory(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TicketCategory holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TicketCategory of(String value) {
        TicketCategory constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TicketCategory(value, Value._UNKNOWN);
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
                    "unknown TicketCategory: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TicketCategory && Objects.equals(value, ((TicketCategory) o).value);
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
        /** The {@code TECHNICAL} constant. */
        TECHNICAL,
        /** The {@code BILLING} constant. */
        BILLING,
        /** The {@code QUOTA} constant. */
        QUOTA,
        /** The {@code BUG} constant. */
        BUG,
        /** The {@code FEATURE_REQUEST} constant. */
        FEATURE_REQUEST,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TECHNICAL} constant. */
        TECHNICAL,
        /** The {@code BILLING} constant. */
        BILLING,
        /** The {@code QUOTA} constant. */
        QUOTA,
        /** The {@code BUG} constant. */
        BUG,
        /** The {@code FEATURE_REQUEST} constant. */
        FEATURE_REQUEST,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
