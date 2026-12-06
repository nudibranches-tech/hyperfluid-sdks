// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A question put to the inventory. A line answers it or does not.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InventoryFilter implements ToQueryParam {
    /** The value {@code "direct_outside_groups"}. */
    public static final InventoryFilter DIRECT_OUTSIDE_GROUPS =
            new InventoryFilter("direct_outside_groups", Value.DIRECT_OUTSIDE_GROUPS);

    /** The value {@code "sensitive_holders"}. */
    public static final InventoryFilter SENSITIVE_HOLDERS =
            new InventoryFilter("sensitive_holders", Value.SENSITIVE_HOLDERS);

    /** The value {@code "ending_in_7_days"}. */
    public static final InventoryFilter ENDING_IN_7_DAYS =
            new InventoryFilter("ending_in_7_days", Value.ENDING_IN_7_DAYS);

    /** The value {@code "changed_without_request"}. */
    public static final InventoryFilter CHANGED_WITHOUT_REQUEST =
            new InventoryFilter("changed_without_request", Value.CHANGED_WITHOUT_REQUEST);

    /** The value {@code "roles_changed_since_request"}. */
    public static final InventoryFilter ROLES_CHANGED_SINCE_REQUEST =
            new InventoryFilter("roles_changed_since_request", Value.ROLES_CHANGED_SINCE_REQUEST);

    private static final Map<String, InventoryFilter> constants =
            Map.ofEntries(
                    Map.entry("direct_outside_groups", DIRECT_OUTSIDE_GROUPS),
                    Map.entry("sensitive_holders", SENSITIVE_HOLDERS),
                    Map.entry("ending_in_7_days", ENDING_IN_7_DAYS),
                    Map.entry("changed_without_request", CHANGED_WITHOUT_REQUEST),
                    Map.entry("roles_changed_since_request", ROLES_CHANGED_SINCE_REQUEST));

    private final String value;
    private final Value variant;

    private InventoryFilter(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InventoryFilter holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InventoryFilter of(String value) {
        InventoryFilter constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InventoryFilter(value, Value._UNKNOWN);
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
                    "unknown InventoryFilter: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InventoryFilter && Objects.equals(value, ((InventoryFilter) o).value);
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
        /** The {@code DIRECT_OUTSIDE_GROUPS} constant. */
        DIRECT_OUTSIDE_GROUPS,
        /** The {@code SENSITIVE_HOLDERS} constant. */
        SENSITIVE_HOLDERS,
        /** The {@code ENDING_IN_7_DAYS} constant. */
        ENDING_IN_7_DAYS,
        /** The {@code CHANGED_WITHOUT_REQUEST} constant. */
        CHANGED_WITHOUT_REQUEST,
        /** The {@code ROLES_CHANGED_SINCE_REQUEST} constant. */
        ROLES_CHANGED_SINCE_REQUEST
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DIRECT_OUTSIDE_GROUPS} constant. */
        DIRECT_OUTSIDE_GROUPS,
        /** The {@code SENSITIVE_HOLDERS} constant. */
        SENSITIVE_HOLDERS,
        /** The {@code ENDING_IN_7_DAYS} constant. */
        ENDING_IN_7_DAYS,
        /** The {@code CHANGED_WITHOUT_REQUEST} constant. */
        CHANGED_WITHOUT_REQUEST,
        /** The {@code ROLES_CHANGED_SINCE_REQUEST} constant. */
        ROLES_CHANGED_SINCE_REQUEST,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
