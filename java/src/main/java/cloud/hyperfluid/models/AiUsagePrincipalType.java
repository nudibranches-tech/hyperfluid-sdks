// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Principal kinds the gateway attributes usage to.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AiUsagePrincipalType implements ToQueryParam {
    /** The value {@code "api_key"}. */
    public static final AiUsagePrincipalType API_KEY =
            new AiUsagePrincipalType("api_key", Value.API_KEY);

    /** The value {@code "service_account"}. */
    public static final AiUsagePrincipalType SERVICE_ACCOUNT =
            new AiUsagePrincipalType("service_account", Value.SERVICE_ACCOUNT);

    /** The value {@code "user"}. */
    public static final AiUsagePrincipalType USER = new AiUsagePrincipalType("user", Value.USER);

    /** The value {@code "peer"}. */
    public static final AiUsagePrincipalType PEER = new AiUsagePrincipalType("peer", Value.PEER);

    /** The value {@code "unknown"}. */
    public static final AiUsagePrincipalType UNKNOWN =
            new AiUsagePrincipalType("unknown", Value.UNKNOWN);

    private static final Map<String, AiUsagePrincipalType> constants =
            Map.ofEntries(
                    Map.entry("api_key", API_KEY),
                    Map.entry("service_account", SERVICE_ACCOUNT),
                    Map.entry("user", USER),
                    Map.entry("peer", PEER),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private AiUsagePrincipalType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AiUsagePrincipalType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AiUsagePrincipalType of(String value) {
        AiUsagePrincipalType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AiUsagePrincipalType(value, Value._UNKNOWN);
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
                    "unknown AiUsagePrincipalType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AiUsagePrincipalType
                && Objects.equals(value, ((AiUsagePrincipalType) o).value);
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
        /** The {@code API_KEY} constant. */
        API_KEY,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** The {@code USER} constant. */
        USER,
        /** The {@code PEER} constant. */
        PEER,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code API_KEY} constant. */
        API_KEY,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** The {@code USER} constant. */
        USER,
        /** The {@code PEER} constant. */
        PEER,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
