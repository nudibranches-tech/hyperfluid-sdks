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
public final class SamlNameIdFormat implements ToQueryParam {
    /** The value {@code "persistent"}. */
    public static final SamlNameIdFormat PERSISTENT =
            new SamlNameIdFormat("persistent", Value.PERSISTENT);

    /** The value {@code "transient"}. */
    public static final SamlNameIdFormat TRANSIENT =
            new SamlNameIdFormat("transient", Value.TRANSIENT);

    /** The value {@code "emailAddress"}. */
    public static final SamlNameIdFormat EMAIL_ADDRESS =
            new SamlNameIdFormat("emailAddress", Value.EMAIL_ADDRESS);

    /** The value {@code "unspecified"}. */
    public static final SamlNameIdFormat UNSPECIFIED =
            new SamlNameIdFormat("unspecified", Value.UNSPECIFIED);

    private static final Map<String, SamlNameIdFormat> constants =
            Map.ofEntries(
                    Map.entry("persistent", PERSISTENT),
                    Map.entry("transient", TRANSIENT),
                    Map.entry("emailAddress", EMAIL_ADDRESS),
                    Map.entry("unspecified", UNSPECIFIED));

    private final String value;
    private final Value variant;

    private SamlNameIdFormat(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SamlNameIdFormat holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SamlNameIdFormat of(String value) {
        SamlNameIdFormat constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SamlNameIdFormat(value, Value._UNKNOWN);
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
                    "unknown SamlNameIdFormat: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SamlNameIdFormat && Objects.equals(value, ((SamlNameIdFormat) o).value);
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
        /** The {@code PERSISTENT} constant. */
        PERSISTENT,
        /** The {@code TRANSIENT} constant. */
        TRANSIENT,
        /** The {@code EMAIL_ADDRESS} constant. */
        EMAIL_ADDRESS,
        /** The {@code UNSPECIFIED} constant. */
        UNSPECIFIED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PERSISTENT} constant. */
        PERSISTENT,
        /** The {@code TRANSIENT} constant. */
        TRANSIENT,
        /** The {@code EMAIL_ADDRESS} constant. */
        EMAIL_ADDRESS,
        /** The {@code UNSPECIFIED} constant. */
        UNSPECIFIED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
