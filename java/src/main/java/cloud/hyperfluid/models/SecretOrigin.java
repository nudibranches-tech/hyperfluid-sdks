// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who created a secret, as a list filter. Separates the credentials the operator provisions for
 * platform services (DBaaS users, Ceph keys, KV cache, mail accounts) from the ones people add,
 * which <code>secret_type</code> cannot: both are <code>plaintext</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SecretOrigin implements ToQueryParam {
    /** The value {@code "user"}. */
    public static final SecretOrigin USER = new SecretOrigin("user", Value.USER);

    /** The value {@code "platform"}. */
    public static final SecretOrigin PLATFORM = new SecretOrigin("platform", Value.PLATFORM);

    private static final Map<String, SecretOrigin> constants =
            Map.ofEntries(Map.entry("user", USER), Map.entry("platform", PLATFORM));

    private final String value;
    private final Value variant;

    private SecretOrigin(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SecretOrigin holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SecretOrigin of(String value) {
        SecretOrigin constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SecretOrigin(value, Value._UNKNOWN);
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
                    "unknown SecretOrigin: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SecretOrigin && Objects.equals(value, ((SecretOrigin) o).value);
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
        /** The {@code USER} constant. */
        USER,
        /** The {@code PLATFORM} constant. */
        PLATFORM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code USER} constant. */
        USER,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
