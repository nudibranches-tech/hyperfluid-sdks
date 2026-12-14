// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The kinds an in-place edit writes: the functional items the drafted Spec carries, and on the
 * technical half the entities (with their fields) and the decisions (UX revision W3-E).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EditKind implements ToQueryParam {
    /** The value {@code "need"}. */
    public static final EditKind NEED = new EditKind("need", Value.NEED);

    /** The value {@code "rule"}. */
    public static final EditKind RULE = new EditKind("rule", Value.RULE);

    /** The value {@code "example"}. */
    public static final EditKind EXAMPLE = new EditKind("example", Value.EXAMPLE);

    /** The value {@code "access"}. */
    public static final EditKind ACCESS = new EditKind("access", Value.ACCESS);

    /** The value {@code "entity"}. */
    public static final EditKind ENTITY = new EditKind("entity", Value.ENTITY);

    /** The value {@code "decision"}. */
    public static final EditKind DECISION = new EditKind("decision", Value.DECISION);

    /** The value {@code "screen"}. */
    public static final EditKind SCREEN = new EditKind("screen", Value.SCREEN);

    /** The value {@code "role"}. */
    public static final EditKind ROLE = new EditKind("role", Value.ROLE);

    /** The value {@code "journey"}. */
    public static final EditKind JOURNEY = new EditKind("journey", Value.JOURNEY);

    /** The value {@code "term"}. */
    public static final EditKind TERM = new EditKind("term", Value.TERM);

    /** The value {@code "resource"}. */
    public static final EditKind RESOURCE = new EditKind("resource", Value.RESOURCE);

    private static final Map<String, EditKind> constants =
            Map.ofEntries(
                    Map.entry("need", NEED),
                    Map.entry("rule", RULE),
                    Map.entry("example", EXAMPLE),
                    Map.entry("access", ACCESS),
                    Map.entry("entity", ENTITY),
                    Map.entry("decision", DECISION),
                    Map.entry("screen", SCREEN),
                    Map.entry("role", ROLE),
                    Map.entry("journey", JOURNEY),
                    Map.entry("term", TERM),
                    Map.entry("resource", RESOURCE));

    private final String value;
    private final Value variant;

    private EditKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EditKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EditKind of(String value) {
        EditKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EditKind(value, Value._UNKNOWN);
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
                    "unknown EditKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EditKind && Objects.equals(value, ((EditKind) o).value);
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
        /** The {@code NEED} constant. */
        NEED,
        /** The {@code RULE} constant. */
        RULE,
        /** The {@code EXAMPLE} constant. */
        EXAMPLE,
        /** The {@code ACCESS} constant. */
        ACCESS,
        /** The {@code ENTITY} constant. */
        ENTITY,
        /** The {@code DECISION} constant. */
        DECISION,
        /** The {@code SCREEN} constant. */
        SCREEN,
        /** The {@code ROLE} constant. */
        ROLE,
        /** The {@code JOURNEY} constant. */
        JOURNEY,
        /** The {@code TERM} constant. */
        TERM,
        /** The {@code RESOURCE} constant. */
        RESOURCE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NEED} constant. */
        NEED,
        /** The {@code RULE} constant. */
        RULE,
        /** The {@code EXAMPLE} constant. */
        EXAMPLE,
        /** The {@code ACCESS} constant. */
        ACCESS,
        /** The {@code ENTITY} constant. */
        ENTITY,
        /** The {@code DECISION} constant. */
        DECISION,
        /** The {@code SCREEN} constant. */
        SCREEN,
        /** The {@code ROLE} constant. */
        ROLE,
        /** The {@code JOURNEY} constant. */
        JOURNEY,
        /** The {@code TERM} constant. */
        TERM,
        /** The {@code RESOURCE} constant. */
        RESOURCE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
