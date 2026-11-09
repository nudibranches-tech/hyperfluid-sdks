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
public final class EnforcementStatus implements ToQueryParam {
    /** The value {@code "pending_grace"}. */
    public static final EnforcementStatus PENDING_GRACE =
            new EnforcementStatus("pending_grace", Value.PENDING_GRACE);

    /** The value {@code "active"}. */
    public static final EnforcementStatus ACTIVE = new EnforcementStatus("active", Value.ACTIVE);

    /** The value {@code "dry_run"}. */
    public static final EnforcementStatus DRY_RUN = new EnforcementStatus("dry_run", Value.DRY_RUN);

    /** The value {@code "suppressed"}. */
    public static final EnforcementStatus SUPPRESSED =
            new EnforcementStatus("suppressed", Value.SUPPRESSED);

    /** The value {@code "released"}. */
    public static final EnforcementStatus RELEASED =
            new EnforcementStatus("released", Value.RELEASED);

    private static final Map<String, EnforcementStatus> constants =
            Map.ofEntries(
                    Map.entry("pending_grace", PENDING_GRACE),
                    Map.entry("active", ACTIVE),
                    Map.entry("dry_run", DRY_RUN),
                    Map.entry("suppressed", SUPPRESSED),
                    Map.entry("released", RELEASED));

    private final String value;
    private final Value variant;

    private EnforcementStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EnforcementStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EnforcementStatus of(String value) {
        EnforcementStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EnforcementStatus(value, Value._UNKNOWN);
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
                    "unknown EnforcementStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EnforcementStatus
                && Objects.equals(value, ((EnforcementStatus) o).value);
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
        /** The {@code PENDING_GRACE} constant. */
        PENDING_GRACE,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code DRY_RUN} constant. */
        DRY_RUN,
        /** The {@code SUPPRESSED} constant. */
        SUPPRESSED,
        /** The {@code RELEASED} constant. */
        RELEASED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING_GRACE} constant. */
        PENDING_GRACE,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code DRY_RUN} constant. */
        DRY_RUN,
        /** The {@code SUPPRESSED} constant. */
        SUPPRESSED,
        /** The {@code RELEASED} constant. */
        RELEASED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
