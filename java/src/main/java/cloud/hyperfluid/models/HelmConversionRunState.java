// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * <code>helm_conversion_runs.status</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class HelmConversionRunState implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final HelmConversionRunState PENDING =
            new HelmConversionRunState("pending", Value.PENDING);

    /** The value {@code "running"}. */
    public static final HelmConversionRunState RUNNING =
            new HelmConversionRunState("running", Value.RUNNING);

    /** The value {@code "cancelling"}. */
    public static final HelmConversionRunState CANCELLING =
            new HelmConversionRunState("cancelling", Value.CANCELLING);

    /** The value {@code "succeeded"}. */
    public static final HelmConversionRunState SUCCEEDED =
            new HelmConversionRunState("succeeded", Value.SUCCEEDED);

    /** The value {@code "failed"}. */
    public static final HelmConversionRunState FAILED =
            new HelmConversionRunState("failed", Value.FAILED);

    /** The value {@code "cancelled"}. */
    public static final HelmConversionRunState CANCELLED =
            new HelmConversionRunState("cancelled", Value.CANCELLED);

    private static final Map<String, HelmConversionRunState> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("running", RUNNING),
                    Map.entry("cancelling", CANCELLING),
                    Map.entry("succeeded", SUCCEEDED),
                    Map.entry("failed", FAILED),
                    Map.entry("cancelled", CANCELLED));

    private final String value;
    private final Value variant;

    private HelmConversionRunState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown HelmConversionRunState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static HelmConversionRunState of(String value) {
        HelmConversionRunState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new HelmConversionRunState(value, Value._UNKNOWN);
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
                    "unknown HelmConversionRunState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof HelmConversionRunState
                && Objects.equals(value, ((HelmConversionRunState) o).value);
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
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code CANCELLING} constant. */
        CANCELLING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code CANCELLING} constant. */
        CANCELLING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
