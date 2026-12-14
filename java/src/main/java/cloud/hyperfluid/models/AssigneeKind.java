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
public final class AssigneeKind implements ToQueryParam {
    /** The value {@code "user"}. */
    public static final AssigneeKind USER = new AssigneeKind("user", Value.USER);

    /** The value {@code "group"}. */
    public static final AssigneeKind GROUP = new AssigneeKind("group", Value.GROUP);

    /** The value {@code "product_role"}. */
    public static final AssigneeKind PRODUCT_ROLE =
            new AssigneeKind("product_role", Value.PRODUCT_ROLE);

    /** The value {@code "ai"}. */
    public static final AssigneeKind AI = new AssigneeKind("ai", Value.AI);

    private static final Map<String, AssigneeKind> constants =
            Map.ofEntries(
                    Map.entry("user", USER),
                    Map.entry("group", GROUP),
                    Map.entry("product_role", PRODUCT_ROLE),
                    Map.entry("ai", AI));

    private final String value;
    private final Value variant;

    private AssigneeKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AssigneeKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AssigneeKind of(String value) {
        AssigneeKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AssigneeKind(value, Value._UNKNOWN);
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
                    "unknown AssigneeKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AssigneeKind && Objects.equals(value, ((AssigneeKind) o).value);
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
        /** The {@code USER} constant. */
        USER,
        /** The {@code GROUP} constant. */
        GROUP,
        /** The {@code PRODUCT_ROLE} constant. */
        PRODUCT_ROLE,
        /** The {@code AI} constant. */
        AI
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code USER} constant. */
        USER,
        /** The {@code GROUP} constant. */
        GROUP,
        /** The {@code PRODUCT_ROLE} constant. */
        PRODUCT_ROLE,
        /** The {@code AI} constant. */
        AI,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
