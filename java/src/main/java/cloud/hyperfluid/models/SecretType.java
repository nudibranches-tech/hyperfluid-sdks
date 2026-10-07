// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The type of value stored in the secret.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SecretType implements ToQueryParam {
    /** The value {@code "plaintext"}. */
    public static final SecretType PLAINTEXT = new SecretType("plaintext", Value.PLAINTEXT);

    /** The value {@code "json"}. */
    public static final SecretType JSON = new SecretType("json", Value.JSON);

    /** The value {@code "oci_registry_config"}. */
    public static final SecretType OCI_REGISTRY_CONFIG =
            new SecretType("oci_registry_config", Value.OCI_REGISTRY_CONFIG);

    /** The value {@code "scm_credential"}. */
    public static final SecretType SCM_CREDENTIAL =
            new SecretType("scm_credential", Value.SCM_CREDENTIAL);

    private static final Map<String, SecretType> constants =
            Map.ofEntries(
                    Map.entry("plaintext", PLAINTEXT),
                    Map.entry("json", JSON),
                    Map.entry("oci_registry_config", OCI_REGISTRY_CONFIG),
                    Map.entry("scm_credential", SCM_CREDENTIAL));

    private final String value;
    private final Value variant;

    private SecretType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SecretType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SecretType of(String value) {
        SecretType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SecretType(value, Value._UNKNOWN);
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
                    "unknown SecretType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SecretType && Objects.equals(value, ((SecretType) o).value);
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
        /** The {@code PLAINTEXT} constant. */
        PLAINTEXT,
        /** The {@code JSON} constant. */
        JSON,
        /** The {@code OCI_REGISTRY_CONFIG} constant. */
        OCI_REGISTRY_CONFIG,
        /** The {@code SCM_CREDENTIAL} constant. */
        SCM_CREDENTIAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLAINTEXT} constant. */
        PLAINTEXT,
        /** The {@code JSON} constant. */
        JSON,
        /** The {@code OCI_REGISTRY_CONFIG} constant. */
        OCI_REGISTRY_CONFIG,
        /** The {@code SCM_CREDENTIAL} constant. */
        SCM_CREDENTIAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
