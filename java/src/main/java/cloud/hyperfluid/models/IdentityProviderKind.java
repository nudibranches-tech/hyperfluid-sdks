// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which external identity provider a broker federates to.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class IdentityProviderKind implements ToQueryParam {
    /** The value {@code "github"}. */
    public static final IdentityProviderKind GITHUB =
            new IdentityProviderKind("github", Value.GITHUB);

    /** The value {@code "google"}. */
    public static final IdentityProviderKind GOOGLE =
            new IdentityProviderKind("google", Value.GOOGLE);

    /** The value {@code "oidc"}. */
    public static final IdentityProviderKind OIDC = new IdentityProviderKind("oidc", Value.OIDC);

    /** The value {@code "saml"}. */
    public static final IdentityProviderKind SAML = new IdentityProviderKind("saml", Value.SAML);

    private static final Map<String, IdentityProviderKind> constants =
            Map.ofEntries(
                    Map.entry("github", GITHUB),
                    Map.entry("google", GOOGLE),
                    Map.entry("oidc", OIDC),
                    Map.entry("saml", SAML));

    private final String value;
    private final Value variant;

    private IdentityProviderKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown IdentityProviderKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static IdentityProviderKind of(String value) {
        IdentityProviderKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new IdentityProviderKind(value, Value._UNKNOWN);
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
                    "unknown IdentityProviderKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof IdentityProviderKind
                && Objects.equals(value, ((IdentityProviderKind) o).value);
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
        /** The {@code GITHUB} constant. */
        GITHUB,
        /** The {@code GOOGLE} constant. */
        GOOGLE,
        /** The {@code OIDC} constant. */
        OIDC,
        /** The {@code SAML} constant. */
        SAML
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GITHUB} constant. */
        GITHUB,
        /** The {@code GOOGLE} constant. */
        GOOGLE,
        /** The {@code OIDC} constant. */
        OIDC,
        /** The {@code SAML} constant. */
        SAML,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
