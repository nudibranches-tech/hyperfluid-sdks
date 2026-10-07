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
public final class EgressDestinationKindDto implements ToQueryParam {
    /** The value {@code "fqdn"}. */
    public static final EgressDestinationKindDto FQDN =
            new EgressDestinationKindDto("fqdn", Value.FQDN);

    /** The value {@code "pod"}. */
    public static final EgressDestinationKindDto POD =
            new EgressDestinationKindDto("pod", Value.POD);

    /** The value {@code "identity"}. */
    public static final EgressDestinationKindDto IDENTITY =
            new EgressDestinationKindDto("identity", Value.IDENTITY);

    private static final Map<String, EgressDestinationKindDto> constants =
            Map.ofEntries(
                    Map.entry("fqdn", FQDN),
                    Map.entry("pod", POD),
                    Map.entry("identity", IDENTITY));

    private final String value;
    private final Value variant;

    private EgressDestinationKindDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EgressDestinationKindDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EgressDestinationKindDto of(String value) {
        EgressDestinationKindDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EgressDestinationKindDto(value, Value._UNKNOWN);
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
                    "unknown EgressDestinationKindDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EgressDestinationKindDto
                && Objects.equals(value, ((EgressDestinationKindDto) o).value);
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
        /** The {@code FQDN} constant. */
        FQDN,
        /** The {@code POD} constant. */
        POD,
        /** The {@code IDENTITY} constant. */
        IDENTITY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FQDN} constant. */
        FQDN,
        /** The {@code POD} constant. */
        POD,
        /** The {@code IDENTITY} constant. */
        IDENTITY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
