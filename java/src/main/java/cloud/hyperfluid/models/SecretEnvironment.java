// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which place's value of a <code>secret</code> resource a person sets: Staging's, Production's, or
 * the one every Preview of the product shares.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SecretEnvironment implements ToQueryParam {
    /** The value {@code "staging"}. */
    public static final SecretEnvironment STAGING = new SecretEnvironment("staging", Value.STAGING);

    /** The value {@code "production"}. */
    public static final SecretEnvironment PRODUCTION =
            new SecretEnvironment("production", Value.PRODUCTION);

    /** The value {@code "preview"}. */
    public static final SecretEnvironment PREVIEW = new SecretEnvironment("preview", Value.PREVIEW);

    private static final Map<String, SecretEnvironment> constants =
            Map.ofEntries(
                    Map.entry("staging", STAGING),
                    Map.entry("production", PRODUCTION),
                    Map.entry("preview", PREVIEW));

    private final String value;
    private final Value variant;

    private SecretEnvironment(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SecretEnvironment holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SecretEnvironment of(String value) {
        SecretEnvironment constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SecretEnvironment(value, Value._UNKNOWN);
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
                    "unknown SecretEnvironment: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SecretEnvironment
                && Objects.equals(value, ((SecretEnvironment) o).value);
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
        /** The {@code STAGING} constant. */
        STAGING,
        /** The {@code PRODUCTION} constant. */
        PRODUCTION,
        /** The {@code PREVIEW} constant. */
        PREVIEW
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code STAGING} constant. */
        STAGING,
        /** The {@code PRODUCTION} constant. */
        PRODUCTION,
        /** The {@code PREVIEW} constant. */
        PREVIEW,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
