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
public final class ApplyState implements ToQueryParam {
    /** The value {@code "queued"}. */
    public static final ApplyState QUEUED = new ApplyState("queued", Value.QUEUED);

    /** The value {@code "applied"}. */
    public static final ApplyState APPLIED = new ApplyState("applied", Value.APPLIED);

    /** The value {@code "bounced"}. */
    public static final ApplyState BOUNCED = new ApplyState("bounced", Value.BOUNCED);

    private static final Map<String, ApplyState> constants =
            Map.ofEntries(
                    Map.entry("queued", QUEUED),
                    Map.entry("applied", APPLIED),
                    Map.entry("bounced", BOUNCED));

    private final String value;
    private final Value variant;

    private ApplyState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ApplyState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ApplyState of(String value) {
        ApplyState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ApplyState(value, Value._UNKNOWN);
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
                    "unknown ApplyState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ApplyState && Objects.equals(value, ((ApplyState) o).value);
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
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code BOUNCED} constant. */
        BOUNCED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code BOUNCED} constant. */
        BOUNCED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
