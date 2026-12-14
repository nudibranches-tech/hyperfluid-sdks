// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A responsibility on a node (ADR-0060 D13.6). The defaults keep who answers today: the owner team
 * holds every role but architect, which the steward team holds when there is one.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ProductRole implements ToQueryParam {
    /** The value {@code "analyst"}. */
    public static final ProductRole ANALYST = new ProductRole("analyst", Value.ANALYST);

    /** The value {@code "architect"}. */
    public static final ProductRole ARCHITECT = new ProductRole("architect", Value.ARCHITECT);

    /** The value {@code "developer"}. */
    public static final ProductRole DEVELOPER = new ProductRole("developer", Value.DEVELOPER);

    /** The value {@code "tester"}. */
    public static final ProductRole TESTER = new ProductRole("tester", Value.TESTER);

    /** The value {@code "reviewer"}. */
    public static final ProductRole REVIEWER = new ProductRole("reviewer", Value.REVIEWER);

    /** The value {@code "release_manager"}. */
    public static final ProductRole RELEASE_MANAGER =
            new ProductRole("release_manager", Value.RELEASE_MANAGER);

    /** The value {@code "ops"}. */
    public static final ProductRole OPS = new ProductRole("ops", Value.OPS);

    private static final Map<String, ProductRole> constants =
            Map.ofEntries(
                    Map.entry("analyst", ANALYST),
                    Map.entry("architect", ARCHITECT),
                    Map.entry("developer", DEVELOPER),
                    Map.entry("tester", TESTER),
                    Map.entry("reviewer", REVIEWER),
                    Map.entry("release_manager", RELEASE_MANAGER),
                    Map.entry("ops", OPS));

    private final String value;
    private final Value variant;

    private ProductRole(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ProductRole holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ProductRole of(String value) {
        ProductRole constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ProductRole(value, Value._UNKNOWN);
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
                    "unknown ProductRole: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ProductRole && Objects.equals(value, ((ProductRole) o).value);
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
        /** The {@code ANALYST} constant. */
        ANALYST,
        /** The {@code ARCHITECT} constant. */
        ARCHITECT,
        /** The {@code DEVELOPER} constant. */
        DEVELOPER,
        /** The {@code TESTER} constant. */
        TESTER,
        /** The {@code REVIEWER} constant. */
        REVIEWER,
        /** The {@code RELEASE_MANAGER} constant. */
        RELEASE_MANAGER,
        /** The {@code OPS} constant. */
        OPS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ANALYST} constant. */
        ANALYST,
        /** The {@code ARCHITECT} constant. */
        ARCHITECT,
        /** The {@code DEVELOPER} constant. */
        DEVELOPER,
        /** The {@code TESTER} constant. */
        TESTER,
        /** The {@code REVIEWER} constant. */
        REVIEWER,
        /** The {@code RELEASE_MANAGER} constant. */
        RELEASE_MANAGER,
        /** The {@code OPS} constant. */
        OPS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
