// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a finding lets an attacker do, derived from its CWE, CVSS vector and text — never stored, so
 * a better classifier applies to every stored finding.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RiskClass implements ToQueryParam {
    /** The value {@code "rce"}. */
    public static final RiskClass RCE = new RiskClass("rce", Value.RCE);

    /** The value {@code "network_reachable"}. */
    public static final RiskClass NETWORK_REACHABLE =
            new RiskClass("network_reachable", Value.NETWORK_REACHABLE);

    /** The value {@code "known_exploited"}. */
    public static final RiskClass KNOWN_EXPLOITED =
            new RiskClass("known_exploited", Value.KNOWN_EXPLOITED);

    /** The value {@code "privilege_escalation"}. */
    public static final RiskClass PRIVILEGE_ESCALATION =
            new RiskClass("privilege_escalation", Value.PRIVILEGE_ESCALATION);

    private static final Map<String, RiskClass> constants =
            Map.ofEntries(
                    Map.entry("rce", RCE),
                    Map.entry("network_reachable", NETWORK_REACHABLE),
                    Map.entry("known_exploited", KNOWN_EXPLOITED),
                    Map.entry("privilege_escalation", PRIVILEGE_ESCALATION));

    private final String value;
    private final Value variant;

    private RiskClass(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RiskClass holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RiskClass of(String value) {
        RiskClass constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RiskClass(value, Value._UNKNOWN);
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
                    "unknown RiskClass: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RiskClass && Objects.equals(value, ((RiskClass) o).value);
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
        /** The {@code RCE} constant. */
        RCE,
        /** The {@code NETWORK_REACHABLE} constant. */
        NETWORK_REACHABLE,
        /** The {@code KNOWN_EXPLOITED} constant. */
        KNOWN_EXPLOITED,
        /** The {@code PRIVILEGE_ESCALATION} constant. */
        PRIVILEGE_ESCALATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RCE} constant. */
        RCE,
        /** The {@code NETWORK_REACHABLE} constant. */
        NETWORK_REACHABLE,
        /** The {@code KNOWN_EXPLOITED} constant. */
        KNOWN_EXPLOITED,
        /** The {@code PRIVILEGE_ESCALATION} constant. */
        PRIVILEGE_ESCALATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
