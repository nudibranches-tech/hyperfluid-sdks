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
public final class CodeSessionPhaseDto implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final CodeSessionPhaseDto PENDING =
            new CodeSessionPhaseDto("pending", Value.PENDING);

    /** The value {@code "provisioning"}. */
    public static final CodeSessionPhaseDto PROVISIONING =
            new CodeSessionPhaseDto("provisioning", Value.PROVISIONING);

    /** The value {@code "ready"}. */
    public static final CodeSessionPhaseDto READY = new CodeSessionPhaseDto("ready", Value.READY);

    /** The value {@code "suspended"}. */
    public static final CodeSessionPhaseDto SUSPENDED =
            new CodeSessionPhaseDto("suspended", Value.SUSPENDED);

    /** The value {@code "failed"}. */
    public static final CodeSessionPhaseDto FAILED =
            new CodeSessionPhaseDto("failed", Value.FAILED);

    /** The value {@code "terminating"}. */
    public static final CodeSessionPhaseDto TERMINATING =
            new CodeSessionPhaseDto("terminating", Value.TERMINATING);

    private static final Map<String, CodeSessionPhaseDto> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("provisioning", PROVISIONING),
                    Map.entry("ready", READY),
                    Map.entry("suspended", SUSPENDED),
                    Map.entry("failed", FAILED),
                    Map.entry("terminating", TERMINATING));

    private final String value;
    private final Value variant;

    private CodeSessionPhaseDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CodeSessionPhaseDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CodeSessionPhaseDto of(String value) {
        CodeSessionPhaseDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CodeSessionPhaseDto(value, Value._UNKNOWN);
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
                    "unknown CodeSessionPhaseDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CodeSessionPhaseDto
                && Objects.equals(value, ((CodeSessionPhaseDto) o).value);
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
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code TERMINATING} constant. */
        TERMINATING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code TERMINATING} constant. */
        TERMINATING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
