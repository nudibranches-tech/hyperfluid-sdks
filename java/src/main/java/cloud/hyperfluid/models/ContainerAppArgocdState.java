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
public final class ContainerAppArgocdState implements ToQueryParam {
    /** The value {@code "not_tracked"}. */
    public static final ContainerAppArgocdState NOT_TRACKED =
            new ContainerAppArgocdState("not_tracked", Value.NOT_TRACKED);

    /** The value {@code "tracked"}. */
    public static final ContainerAppArgocdState TRACKED =
            new ContainerAppArgocdState("tracked", Value.TRACKED);

    /** The value {@code "unresolved"}. */
    public static final ContainerAppArgocdState UNRESOLVED =
            new ContainerAppArgocdState("unresolved", Value.UNRESOLVED);

    private static final Map<String, ContainerAppArgocdState> constants =
            Map.ofEntries(
                    Map.entry("not_tracked", NOT_TRACKED),
                    Map.entry("tracked", TRACKED),
                    Map.entry("unresolved", UNRESOLVED));

    private final String value;
    private final Value variant;

    private ContainerAppArgocdState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ContainerAppArgocdState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ContainerAppArgocdState of(String value) {
        ContainerAppArgocdState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ContainerAppArgocdState(value, Value._UNKNOWN);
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
                    "unknown ContainerAppArgocdState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ContainerAppArgocdState
                && Objects.equals(value, ((ContainerAppArgocdState) o).value);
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
        /** The {@code NOT_TRACKED} constant. */
        NOT_TRACKED,
        /** The {@code TRACKED} constant. */
        TRACKED,
        /** The {@code UNRESOLVED} constant. */
        UNRESOLVED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_TRACKED} constant. */
        NOT_TRACKED,
        /** The {@code TRACKED} constant. */
        TRACKED,
        /** The {@code UNRESOLVED} constant. */
        UNRESOLVED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
