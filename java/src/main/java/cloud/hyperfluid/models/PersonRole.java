// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A role a person holds on a product.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PersonRole implements ToQueryParam {
    /** The value {@code "owner_team"}. */
    public static final PersonRole OWNER_TEAM = new PersonRole("owner_team", Value.OWNER_TEAM);

    /** The value {@code "technical_team"}. */
    public static final PersonRole TECHNICAL_TEAM =
            new PersonRole("technical_team", Value.TECHNICAL_TEAM);

    private static final Map<String, PersonRole> constants =
            Map.ofEntries(
                    Map.entry("owner_team", OWNER_TEAM),
                    Map.entry("technical_team", TECHNICAL_TEAM));

    private final String value;
    private final Value variant;

    private PersonRole(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PersonRole holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PersonRole of(String value) {
        PersonRole constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PersonRole(value, Value._UNKNOWN);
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
                    "unknown PersonRole: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PersonRole && Objects.equals(value, ((PersonRole) o).value);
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
        /** The {@code OWNER_TEAM} constant. */
        OWNER_TEAM,
        /** The {@code TECHNICAL_TEAM} constant. */
        TECHNICAL_TEAM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OWNER_TEAM} constant. */
        OWNER_TEAM,
        /** The {@code TECHNICAL_TEAM} constant. */
        TECHNICAL_TEAM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
