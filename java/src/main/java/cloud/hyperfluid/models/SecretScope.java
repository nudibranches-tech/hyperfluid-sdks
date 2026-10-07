// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Visibility scope of a secret. Immutable after creation.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SecretScope implements ToQueryParam {
    /** The value {@code "organization"}. */
    public static final SecretScope ORGANIZATION =
            new SecretScope("organization", Value.ORGANIZATION);

    /** The value {@code "user"}. */
    public static final SecretScope USER = new SecretScope("user", Value.USER);

    private static final Map<String, SecretScope> constants =
            Map.ofEntries(Map.entry("organization", ORGANIZATION), Map.entry("user", USER));

    private final String value;
    private final Value variant;

    private SecretScope(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SecretScope holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SecretScope of(String value) {
        SecretScope constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SecretScope(value, Value._UNKNOWN);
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
                    "unknown SecretScope: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SecretScope && Objects.equals(value, ((SecretScope) o).value);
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
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** The {@code USER} constant. */
        USER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** The {@code USER} constant. */
        USER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
