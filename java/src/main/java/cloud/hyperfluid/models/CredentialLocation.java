// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a credential a detail row describes actually lives — the three forms <code>
 * hf_lib_domain_pipeline::models::api_key::ApiKey</code> can take in the document.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CredentialLocation implements ToQueryParam {
    /** The value {@code "secret"}. */
    public static final CredentialLocation SECRET = new CredentialLocation("secret", Value.SECRET);

    /** The value {@code "env"}. */
    public static final CredentialLocation ENV = new CredentialLocation("env", Value.ENV);

    /** The value {@code "literal"}. */
    public static final CredentialLocation LITERAL =
            new CredentialLocation("literal", Value.LITERAL);

    private static final Map<String, CredentialLocation> constants =
            Map.ofEntries(
                    Map.entry("secret", SECRET),
                    Map.entry("env", ENV),
                    Map.entry("literal", LITERAL));

    private final String value;
    private final Value variant;

    private CredentialLocation(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CredentialLocation holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CredentialLocation of(String value) {
        CredentialLocation constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CredentialLocation(value, Value._UNKNOWN);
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
                    "unknown CredentialLocation: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CredentialLocation
                && Objects.equals(value, ((CredentialLocation) o).value);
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
        /** The {@code SECRET} constant. */
        SECRET,
        /** The {@code ENV} constant. */
        ENV,
        /** The {@code LITERAL} constant. */
        LITERAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SECRET} constant. */
        SECRET,
        /** The {@code ENV} constant. */
        ENV,
        /** The {@code LITERAL} constant. */
        LITERAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
