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
public final class ArgocdOperationPhase implements ToQueryParam {
    /** The value {@code "running"}. */
    public static final ArgocdOperationPhase RUNNING =
            new ArgocdOperationPhase("running", Value.RUNNING);

    /** The value {@code "succeeded"}. */
    public static final ArgocdOperationPhase SUCCEEDED =
            new ArgocdOperationPhase("succeeded", Value.SUCCEEDED);

    /** The value {@code "failed"}. */
    public static final ArgocdOperationPhase FAILED =
            new ArgocdOperationPhase("failed", Value.FAILED);

    /** The value {@code "error"}. */
    public static final ArgocdOperationPhase ERROR = new ArgocdOperationPhase("error", Value.ERROR);

    /** The value {@code "terminating"}. */
    public static final ArgocdOperationPhase TERMINATING =
            new ArgocdOperationPhase("terminating", Value.TERMINATING);

    private static final Map<String, ArgocdOperationPhase> constants =
            Map.ofEntries(
                    Map.entry("running", RUNNING),
                    Map.entry("succeeded", SUCCEEDED),
                    Map.entry("failed", FAILED),
                    Map.entry("error", ERROR),
                    Map.entry("terminating", TERMINATING));

    private final String value;
    private final Value variant;

    private ArgocdOperationPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArgocdOperationPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArgocdOperationPhase of(String value) {
        ArgocdOperationPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArgocdOperationPhase(value, Value._UNKNOWN);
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
                    "unknown ArgocdOperationPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArgocdOperationPhase
                && Objects.equals(value, ((ArgocdOperationPhase) o).value);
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
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code ERROR} constant. */
        ERROR,
        /** The {@code TERMINATING} constant. */
        TERMINATING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code ERROR} constant. */
        ERROR,
        /** The {@code TERMINATING} constant. */
        TERMINATING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
