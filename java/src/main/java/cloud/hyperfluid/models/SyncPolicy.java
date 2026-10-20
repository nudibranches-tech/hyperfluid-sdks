// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether a check rolls a changed entry out on its own (Argo CD's automated vs manual sync). Absent
 * means <code>auto</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SyncPolicy implements ToQueryParam {
    /** The value {@code "auto"}. */
    public static final SyncPolicy AUTO = new SyncPolicy("auto", Value.AUTO);

    /** The value {@code "manual"}. */
    public static final SyncPolicy MANUAL = new SyncPolicy("manual", Value.MANUAL);

    private static final Map<String, SyncPolicy> constants =
            Map.ofEntries(Map.entry("auto", AUTO), Map.entry("manual", MANUAL));

    private final String value;
    private final Value variant;

    private SyncPolicy(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SyncPolicy holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SyncPolicy of(String value) {
        SyncPolicy constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SyncPolicy(value, Value._UNKNOWN);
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
                    "unknown SyncPolicy: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SyncPolicy && Objects.equals(value, ((SyncPolicy) o).value);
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
        /** The {@code AUTO} constant. */
        AUTO,
        /** The {@code MANUAL} constant. */
        MANUAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AUTO} constant. */
        AUTO,
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
