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
public final class EgressItemStatusDto implements ToQueryParam {
    /** The value {@code "accepted"}. */
    public static final EgressItemStatusDto ACCEPTED =
            new EgressItemStatusDto("accepted", Value.ACCEPTED);

    /** The value {@code "proposed"}. */
    public static final EgressItemStatusDto PROPOSED =
            new EgressItemStatusDto("proposed", Value.PROPOSED);

    /** The value {@code "refused"}. */
    public static final EgressItemStatusDto REFUSED =
            new EgressItemStatusDto("refused", Value.REFUSED);

    /** The value {@code "expired"}. */
    public static final EgressItemStatusDto EXPIRED =
            new EgressItemStatusDto("expired", Value.EXPIRED);

    private static final Map<String, EgressItemStatusDto> constants =
            Map.ofEntries(
                    Map.entry("accepted", ACCEPTED),
                    Map.entry("proposed", PROPOSED),
                    Map.entry("refused", REFUSED),
                    Map.entry("expired", EXPIRED));

    private final String value;
    private final Value variant;

    private EgressItemStatusDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EgressItemStatusDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EgressItemStatusDto of(String value) {
        EgressItemStatusDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EgressItemStatusDto(value, Value._UNKNOWN);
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
                    "unknown EgressItemStatusDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EgressItemStatusDto
                && Objects.equals(value, ((EgressItemStatusDto) o).value);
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
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code EXPIRED} constant. */
        EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
