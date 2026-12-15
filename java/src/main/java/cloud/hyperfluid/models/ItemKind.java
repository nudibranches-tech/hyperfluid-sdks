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
public final class ItemKind implements ToQueryParam {
    /** The value {@code "purpose"}. */
    public static final ItemKind PURPOSE = new ItemKind("purpose", Value.PURPOSE);

    /** The value {@code "need"}. */
    public static final ItemKind NEED = new ItemKind("need", Value.NEED);

    /** The value {@code "example"}. */
    public static final ItemKind EXAMPLE = new ItemKind("example", Value.EXAMPLE);

    /** The value {@code "rule"}. */
    public static final ItemKind RULE = new ItemKind("rule", Value.RULE);

    /** The value {@code "access"}. */
    public static final ItemKind ACCESS = new ItemKind("access", Value.ACCESS);

    /** The value {@code "screen"}. */
    public static final ItemKind SCREEN = new ItemKind("screen", Value.SCREEN);

    /** The value {@code "entity"}. */
    public static final ItemKind ENTITY = new ItemKind("entity", Value.ENTITY);

    /** The value {@code "state_machine"}. */
    public static final ItemKind STATE_MACHINE = new ItemKind("state_machine", Value.STATE_MACHINE);

    /** The value {@code "hook"}. */
    public static final ItemKind HOOK = new ItemKind("hook", Value.HOOK);

    /** The value {@code "interface"}. */
    public static final ItemKind INTERFACE = new ItemKind("interface", Value.INTERFACE);

    /** The value {@code "decision"}. */
    public static final ItemKind DECISION = new ItemKind("decision", Value.DECISION);

    /** The value {@code "provides"}. */
    public static final ItemKind PROVIDES = new ItemKind("provides", Value.PROVIDES);

    /** The value {@code "uses"}. */
    public static final ItemKind USES = new ItemKind("uses", Value.USES);

    /** The value {@code "resource"}. */
    public static final ItemKind RESOURCE = new ItemKind("resource", Value.RESOURCE);

    /** The value {@code "stores_in"}. */
    public static final ItemKind STORES_IN = new ItemKind("stores_in", Value.STORES_IN);

    /** The value {@code "role"}. */
    public static final ItemKind ROLE = new ItemKind("role", Value.ROLE);

    /** The value {@code "journey"}. */
    public static final ItemKind JOURNEY = new ItemKind("journey", Value.JOURNEY);

    /** The value {@code "term"}. */
    public static final ItemKind TERM = new ItemKind("term", Value.TERM);

    private static final Map<String, ItemKind> constants =
            Map.ofEntries(
                    Map.entry("purpose", PURPOSE),
                    Map.entry("need", NEED),
                    Map.entry("example", EXAMPLE),
                    Map.entry("rule", RULE),
                    Map.entry("access", ACCESS),
                    Map.entry("screen", SCREEN),
                    Map.entry("entity", ENTITY),
                    Map.entry("state_machine", STATE_MACHINE),
                    Map.entry("hook", HOOK),
                    Map.entry("interface", INTERFACE),
                    Map.entry("decision", DECISION),
                    Map.entry("provides", PROVIDES),
                    Map.entry("uses", USES),
                    Map.entry("resource", RESOURCE),
                    Map.entry("stores_in", STORES_IN),
                    Map.entry("role", ROLE),
                    Map.entry("journey", JOURNEY),
                    Map.entry("term", TERM));

    private final String value;
    private final Value variant;

    private ItemKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ItemKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ItemKind of(String value) {
        ItemKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ItemKind(value, Value._UNKNOWN);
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
                    "unknown ItemKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ItemKind && Objects.equals(value, ((ItemKind) o).value);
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
        /** The {@code PURPOSE} constant. */
        PURPOSE,
        /** The {@code NEED} constant. */
        NEED,
        /** The {@code EXAMPLE} constant. */
        EXAMPLE,
        /** The {@code RULE} constant. */
        RULE,
        /** The {@code ACCESS} constant. */
        ACCESS,
        /** The {@code SCREEN} constant. */
        SCREEN,
        /** The {@code ENTITY} constant. */
        ENTITY,
        /** The {@code STATE_MACHINE} constant. */
        STATE_MACHINE,
        /** The {@code HOOK} constant. */
        HOOK,
        /** The {@code INTERFACE} constant. */
        INTERFACE,
        /** The {@code DECISION} constant. */
        DECISION,
        /** The {@code PROVIDES} constant. */
        PROVIDES,
        /** The {@code USES} constant. */
        USES,
        /** The {@code RESOURCE} constant. */
        RESOURCE,
        /** The {@code STORES_IN} constant. */
        STORES_IN,
        /** The {@code ROLE} constant. */
        ROLE,
        /** The {@code JOURNEY} constant. */
        JOURNEY,
        /** The {@code TERM} constant. */
        TERM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PURPOSE} constant. */
        PURPOSE,
        /** The {@code NEED} constant. */
        NEED,
        /** The {@code EXAMPLE} constant. */
        EXAMPLE,
        /** The {@code RULE} constant. */
        RULE,
        /** The {@code ACCESS} constant. */
        ACCESS,
        /** The {@code SCREEN} constant. */
        SCREEN,
        /** The {@code ENTITY} constant. */
        ENTITY,
        /** The {@code STATE_MACHINE} constant. */
        STATE_MACHINE,
        /** The {@code HOOK} constant. */
        HOOK,
        /** The {@code INTERFACE} constant. */
        INTERFACE,
        /** The {@code DECISION} constant. */
        DECISION,
        /** The {@code PROVIDES} constant. */
        PROVIDES,
        /** The {@code USES} constant. */
        USES,
        /** The {@code RESOURCE} constant. */
        RESOURCE,
        /** The {@code STORES_IN} constant. */
        STORES_IN,
        /** The {@code ROLE} constant. */
        ROLE,
        /** The {@code JOURNEY} constant. */
        JOURNEY,
        /** The {@code TERM} constant. */
        TERM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
