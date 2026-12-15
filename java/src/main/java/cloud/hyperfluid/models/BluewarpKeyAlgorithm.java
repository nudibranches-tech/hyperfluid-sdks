// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * <code>key_algorithm</code> of the mint body: the algorithm of the key the client generated
 * (WebCrypto, non-extractable).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BluewarpKeyAlgorithm implements ToQueryParam {
    /** The value {@code "Ed25519"}. */
    public static final BluewarpKeyAlgorithm ED25519 =
            new BluewarpKeyAlgorithm("Ed25519", Value.ED25519);

    /** The value {@code "ES256"}. */
    public static final BluewarpKeyAlgorithm ES256 = new BluewarpKeyAlgorithm("ES256", Value.ES256);

    private static final Map<String, BluewarpKeyAlgorithm> constants =
            Map.ofEntries(Map.entry("Ed25519", ED25519), Map.entry("ES256", ES256));

    private final String value;
    private final Value variant;

    private BluewarpKeyAlgorithm(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BluewarpKeyAlgorithm holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BluewarpKeyAlgorithm of(String value) {
        BluewarpKeyAlgorithm constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BluewarpKeyAlgorithm(value, Value._UNKNOWN);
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
                    "unknown BluewarpKeyAlgorithm: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BluewarpKeyAlgorithm
                && Objects.equals(value, ((BluewarpKeyAlgorithm) o).value);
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
        /** The {@code ED25519} constant. */
        ED25519,
        /** The {@code ES256} constant. */
        ES256
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ED25519} constant. */
        ED25519,
        /** The {@code ES256} constant. */
        ES256,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
