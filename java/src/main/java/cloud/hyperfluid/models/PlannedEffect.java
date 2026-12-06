// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What approving would do to one grant slot of the requester.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PlannedEffect implements ToQueryParam {
    /** The value {@code "new_grant"}. */
    public static final PlannedEffect NEW_GRANT = new PlannedEffect("new_grant", Value.NEW_GRANT);

    /** The value {@code "extends_grant"}. */
    public static final PlannedEffect EXTENDS_GRANT =
            new PlannedEffect("extends_grant", Value.EXTENDS_GRANT);

    /** The value {@code "makes_permanent"}. */
    public static final PlannedEffect MAKES_PERMANENT =
            new PlannedEffect("makes_permanent", Value.MAKES_PERMANENT);

    /** The value {@code "already_held"}. */
    public static final PlannedEffect ALREADY_HELD =
            new PlannedEffect("already_held", Value.ALREADY_HELD);

    /** The value {@code "new_role_binding"}. */
    public static final PlannedEffect NEW_ROLE_BINDING =
            new PlannedEffect("new_role_binding", Value.NEW_ROLE_BINDING);

    /** The value {@code "extends_role_binding"}. */
    public static final PlannedEffect EXTENDS_ROLE_BINDING =
            new PlannedEffect("extends_role_binding", Value.EXTENDS_ROLE_BINDING);

    /** The value {@code "org_wide_role"}. */
    public static final PlannedEffect ORG_WIDE_ROLE =
            new PlannedEffect("org_wide_role", Value.ORG_WIDE_ROLE);

    /** The value {@code "extends_wider_grant"}. */
    public static final PlannedEffect EXTENDS_WIDER_GRANT =
            new PlannedEffect("extends_wider_grant", Value.EXTENDS_WIDER_GRANT);

    /** The value {@code "slot_held_wider"}. */
    public static final PlannedEffect SLOT_HELD_WIDER =
            new PlannedEffect("slot_held_wider", Value.SLOT_HELD_WIDER);

    /** The value {@code "role_change"}. */
    public static final PlannedEffect ROLE_CHANGE =
            new PlannedEffect("role_change", Value.ROLE_CHANGE);

    private static final Map<String, PlannedEffect> constants =
            Map.ofEntries(
                    Map.entry("new_grant", NEW_GRANT),
                    Map.entry("extends_grant", EXTENDS_GRANT),
                    Map.entry("makes_permanent", MAKES_PERMANENT),
                    Map.entry("already_held", ALREADY_HELD),
                    Map.entry("new_role_binding", NEW_ROLE_BINDING),
                    Map.entry("extends_role_binding", EXTENDS_ROLE_BINDING),
                    Map.entry("org_wide_role", ORG_WIDE_ROLE),
                    Map.entry("extends_wider_grant", EXTENDS_WIDER_GRANT),
                    Map.entry("slot_held_wider", SLOT_HELD_WIDER),
                    Map.entry("role_change", ROLE_CHANGE));

    private final String value;
    private final Value variant;

    private PlannedEffect(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PlannedEffect holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PlannedEffect of(String value) {
        PlannedEffect constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PlannedEffect(value, Value._UNKNOWN);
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
                    "unknown PlannedEffect: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PlannedEffect && Objects.equals(value, ((PlannedEffect) o).value);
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
        /** The {@code NEW_GRANT} constant. */
        NEW_GRANT,
        /** The {@code EXTENDS_GRANT} constant. */
        EXTENDS_GRANT,
        /** The {@code MAKES_PERMANENT} constant. */
        MAKES_PERMANENT,
        /** The {@code ALREADY_HELD} constant. */
        ALREADY_HELD,
        /** The {@code NEW_ROLE_BINDING} constant. */
        NEW_ROLE_BINDING,
        /** The {@code EXTENDS_ROLE_BINDING} constant. */
        EXTENDS_ROLE_BINDING,
        /** The {@code ORG_WIDE_ROLE} constant. */
        ORG_WIDE_ROLE,
        /** The {@code EXTENDS_WIDER_GRANT} constant. */
        EXTENDS_WIDER_GRANT,
        /** The {@code SLOT_HELD_WIDER} constant. */
        SLOT_HELD_WIDER,
        /** The {@code ROLE_CHANGE} constant. */
        ROLE_CHANGE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NEW_GRANT} constant. */
        NEW_GRANT,
        /** The {@code EXTENDS_GRANT} constant. */
        EXTENDS_GRANT,
        /** The {@code MAKES_PERMANENT} constant. */
        MAKES_PERMANENT,
        /** The {@code ALREADY_HELD} constant. */
        ALREADY_HELD,
        /** The {@code NEW_ROLE_BINDING} constant. */
        NEW_ROLE_BINDING,
        /** The {@code EXTENDS_ROLE_BINDING} constant. */
        EXTENDS_ROLE_BINDING,
        /** The {@code ORG_WIDE_ROLE} constant. */
        ORG_WIDE_ROLE,
        /** The {@code EXTENDS_WIDER_GRANT} constant. */
        EXTENDS_WIDER_GRANT,
        /** The {@code SLOT_HELD_WIDER} constant. */
        SLOT_HELD_WIDER,
        /** The {@code ROLE_CHANGE} constant. */
        ROLE_CHANGE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
