// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How far a Plan reaches (ADR-0060 D13.3). A contained Plan is made and run in one action ("Build
 * it") by the author; a cross-boundary one is made by the product's architect first, then built.
 * Neither is approved: approvals are the catalog's rules', on the version.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PlanScope implements ToQueryParam {
    /** The value {@code "contained"}. */
    public static final PlanScope CONTAINED = new PlanScope("contained", Value.CONTAINED);

    /** The value {@code "cross_boundary"}. */
    public static final PlanScope CROSS_BOUNDARY =
            new PlanScope("cross_boundary", Value.CROSS_BOUNDARY);

    private static final Map<String, PlanScope> constants =
            Map.ofEntries(
                    Map.entry("contained", CONTAINED), Map.entry("cross_boundary", CROSS_BOUNDARY));

    private final String value;
    private final Value variant;

    private PlanScope(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PlanScope holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PlanScope of(String value) {
        PlanScope constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PlanScope(value, Value._UNKNOWN);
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
                    "unknown PlanScope: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PlanScope && Objects.equals(value, ((PlanScope) o).value);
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
        /** The {@code CONTAINED} constant. */
        CONTAINED,
        /** The {@code CROSS_BOUNDARY} constant. */
        CROSS_BOUNDARY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINED} constant. */
        CONTAINED,
        /** The {@code CROSS_BOUNDARY} constant. */
        CROSS_BOUNDARY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
