// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Predefined resource tiers for the Airflow api-server/scheduler/dag-processor/ triggerer pods.
 * Memory request and limit are always equal.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AirflowNodeTier implements ToQueryParam {
    /** The value {@code "micro"}. */
    public static final AirflowNodeTier MICRO = new AirflowNodeTier("micro", Value.MICRO);

    /** The value {@code "small"}. */
    public static final AirflowNodeTier SMALL = new AirflowNodeTier("small", Value.SMALL);

    /** The value {@code "medium"}. */
    public static final AirflowNodeTier MEDIUM = new AirflowNodeTier("medium", Value.MEDIUM);

    /** The value {@code "large"}. */
    public static final AirflowNodeTier LARGE = new AirflowNodeTier("large", Value.LARGE);

    private static final Map<String, AirflowNodeTier> constants =
            Map.ofEntries(
                    Map.entry("micro", MICRO),
                    Map.entry("small", SMALL),
                    Map.entry("medium", MEDIUM),
                    Map.entry("large", LARGE));

    private final String value;
    private final Value variant;

    private AirflowNodeTier(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AirflowNodeTier holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AirflowNodeTier of(String value) {
        AirflowNodeTier constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AirflowNodeTier(value, Value._UNKNOWN);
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
                    "unknown AirflowNodeTier: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AirflowNodeTier && Objects.equals(value, ((AirflowNodeTier) o).value);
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
        /** The {@code MICRO} constant. */
        MICRO,
        /** The {@code SMALL} constant. */
        SMALL,
        /** The {@code MEDIUM} constant. */
        MEDIUM,
        /** The {@code LARGE} constant. */
        LARGE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MICRO} constant. */
        MICRO,
        /** The {@code SMALL} constant. */
        SMALL,
        /** The {@code MEDIUM} constant. */
        MEDIUM,
        /** The {@code LARGE} constant. */
        LARGE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
