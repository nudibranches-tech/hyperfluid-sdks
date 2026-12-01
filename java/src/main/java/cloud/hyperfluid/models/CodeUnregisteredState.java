// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a session without a console id stands.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CodeUnregisteredState implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final CodeUnregisteredState PENDING =
            new CodeUnregisteredState("pending", Value.PENDING);

    /** The value {@code "blocked"}. */
    public static final CodeUnregisteredState BLOCKED =
            new CodeUnregisteredState("blocked", Value.BLOCKED);

    /** The value {@code "refused"}. */
    public static final CodeUnregisteredState REFUSED =
            new CodeUnregisteredState("refused", Value.REFUSED);

    private static final Map<String, CodeUnregisteredState> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("blocked", BLOCKED),
                    Map.entry("refused", REFUSED));

    private final String value;
    private final Value variant;

    private CodeUnregisteredState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CodeUnregisteredState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CodeUnregisteredState of(String value) {
        CodeUnregisteredState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CodeUnregisteredState(value, Value._UNKNOWN);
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
                    "unknown CodeUnregisteredState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CodeUnregisteredState
                && Objects.equals(value, ((CodeUnregisteredState) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code BLOCKED} constant. */
        BLOCKED,
        /** The {@code REFUSED} constant. */
        REFUSED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code BLOCKED} constant. */
        BLOCKED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
