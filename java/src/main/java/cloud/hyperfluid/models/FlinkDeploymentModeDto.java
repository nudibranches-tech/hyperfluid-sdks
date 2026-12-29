// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * <code>application</code> runs one job; <code>session</code> is a cluster that takes SQL.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class FlinkDeploymentModeDto implements ToQueryParam {
    /** The value {@code "application"}. */
    public static final FlinkDeploymentModeDto APPLICATION =
            new FlinkDeploymentModeDto("application", Value.APPLICATION);

    /** The value {@code "session"}. */
    public static final FlinkDeploymentModeDto SESSION =
            new FlinkDeploymentModeDto("session", Value.SESSION);

    private static final Map<String, FlinkDeploymentModeDto> constants =
            Map.ofEntries(Map.entry("application", APPLICATION), Map.entry("session", SESSION));

    private final String value;
    private final Value variant;

    private FlinkDeploymentModeDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FlinkDeploymentModeDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FlinkDeploymentModeDto of(String value) {
        FlinkDeploymentModeDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FlinkDeploymentModeDto(value, Value._UNKNOWN);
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
                    "unknown FlinkDeploymentModeDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FlinkDeploymentModeDto
                && Objects.equals(value, ((FlinkDeploymentModeDto) o).value);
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
        /** The {@code APPLICATION} constant. */
        APPLICATION,
        /** The {@code SESSION} constant. */
        SESSION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code APPLICATION} constant. */
        APPLICATION,
        /** The {@code SESSION} constant. */
        SESSION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
