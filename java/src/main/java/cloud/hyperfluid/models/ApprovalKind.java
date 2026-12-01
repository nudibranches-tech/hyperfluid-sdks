// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How an approval counts. A kind that escalates collects <code>Endorse</code> rows: the
 * organization vouches for the request and the platform decides.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ApprovalKind implements ToQueryParam {
    /** The value {@code "approve"}. */
    public static final ApprovalKind APPROVE = new ApprovalKind("approve", Value.APPROVE);

    /** The value {@code "endorse"}. */
    public static final ApprovalKind ENDORSE = new ApprovalKind("endorse", Value.ENDORSE);

    private static final Map<String, ApprovalKind> constants =
            Map.ofEntries(Map.entry("approve", APPROVE), Map.entry("endorse", ENDORSE));

    private final String value;
    private final Value variant;

    private ApprovalKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ApprovalKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ApprovalKind of(String value) {
        ApprovalKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ApprovalKind(value, Value._UNKNOWN);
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
                    "unknown ApprovalKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ApprovalKind && Objects.equals(value, ((ApprovalKind) o).value);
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
        /** The {@code APPROVE} constant. */
        APPROVE,
        /** The {@code ENDORSE} constant. */
        ENDORSE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code APPROVE} constant. */
        APPROVE,
        /** The {@code ENDORSE} constant. */
        ENDORSE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
