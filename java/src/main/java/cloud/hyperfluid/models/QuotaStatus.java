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
public final class QuotaStatus implements ToQueryParam {
    /** The value {@code "ok"}. */
    public static final QuotaStatus OK = new QuotaStatus("ok", Value.OK);

    /** The value {@code "warning"}. */
    public static final QuotaStatus WARNING = new QuotaStatus("warning", Value.WARNING);

    /** The value {@code "exceeded"}. */
    public static final QuotaStatus EXCEEDED = new QuotaStatus("exceeded", Value.EXCEEDED);

    private static final Map<String, QuotaStatus> constants =
            Map.ofEntries(
                    Map.entry("ok", OK),
                    Map.entry("warning", WARNING),
                    Map.entry("exceeded", EXCEEDED));

    private final String value;
    private final Value variant;

    private QuotaStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown QuotaStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static QuotaStatus of(String value) {
        QuotaStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new QuotaStatus(value, Value._UNKNOWN);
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
                    "unknown QuotaStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof QuotaStatus && Objects.equals(value, ((QuotaStatus) o).value);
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
        /** The {@code OK} constant. */
        OK,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code EXCEEDED} constant. */
        EXCEEDED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OK} constant. */
        OK,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code EXCEEDED} constant. */
        EXCEEDED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
