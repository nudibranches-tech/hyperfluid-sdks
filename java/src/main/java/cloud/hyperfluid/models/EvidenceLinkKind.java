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
public final class EvidenceLinkKind implements ToQueryParam {
    /** The value {@code "logs"}. */
    public static final EvidenceLinkKind LOGS = new EvidenceLinkKind("logs", Value.LOGS);

    /** The value {@code "metrics"}. */
    public static final EvidenceLinkKind METRICS = new EvidenceLinkKind("metrics", Value.METRICS);

    /** The value {@code "deploys"}. */
    public static final EvidenceLinkKind DEPLOYS = new EvidenceLinkKind("deploys", Value.DEPLOYS);

    /** The value {@code "status"}. */
    public static final EvidenceLinkKind STATUS = new EvidenceLinkKind("status", Value.STATUS);

    private static final Map<String, EvidenceLinkKind> constants =
            Map.ofEntries(
                    Map.entry("logs", LOGS),
                    Map.entry("metrics", METRICS),
                    Map.entry("deploys", DEPLOYS),
                    Map.entry("status", STATUS));

    private final String value;
    private final Value variant;

    private EvidenceLinkKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EvidenceLinkKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EvidenceLinkKind of(String value) {
        EvidenceLinkKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EvidenceLinkKind(value, Value._UNKNOWN);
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
                    "unknown EvidenceLinkKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EvidenceLinkKind && Objects.equals(value, ((EvidenceLinkKind) o).value);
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
        /** The {@code LOGS} constant. */
        LOGS,
        /** The {@code METRICS} constant. */
        METRICS,
        /** The {@code DEPLOYS} constant. */
        DEPLOYS,
        /** The {@code STATUS} constant. */
        STATUS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code LOGS} constant. */
        LOGS,
        /** The {@code METRICS} constant. */
        METRICS,
        /** The {@code DEPLOYS} constant. */
        DEPLOYS,
        /** The {@code STATUS} constant. */
        STATUS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
