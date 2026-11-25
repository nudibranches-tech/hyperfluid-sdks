// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where the bot stands in one of its rooms.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MatrixBotRoomState implements ToQueryParam {
    /** The value {@code "joined"}. */
    public static final MatrixBotRoomState JOINED = new MatrixBotRoomState("joined", Value.JOINED);

    /** The value {@code "invited"}. */
    public static final MatrixBotRoomState INVITED =
            new MatrixBotRoomState("invited", Value.INVITED);

    /** The value {@code "missing"}. */
    public static final MatrixBotRoomState MISSING =
            new MatrixBotRoomState("missing", Value.MISSING);

    /** The value {@code "cannot_post"}. */
    public static final MatrixBotRoomState CANNOT_POST =
            new MatrixBotRoomState("cannot_post", Value.CANNOT_POST);

    /** The value {@code "unknown"}. */
    public static final MatrixBotRoomState UNKNOWN =
            new MatrixBotRoomState("unknown", Value.UNKNOWN);

    private static final Map<String, MatrixBotRoomState> constants =
            Map.ofEntries(
                    Map.entry("joined", JOINED),
                    Map.entry("invited", INVITED),
                    Map.entry("missing", MISSING),
                    Map.entry("cannot_post", CANNOT_POST),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private MatrixBotRoomState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MatrixBotRoomState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MatrixBotRoomState of(String value) {
        MatrixBotRoomState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MatrixBotRoomState(value, Value._UNKNOWN);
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
                    "unknown MatrixBotRoomState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MatrixBotRoomState
                && Objects.equals(value, ((MatrixBotRoomState) o).value);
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
        /** The {@code JOINED} constant. */
        JOINED,
        /** The {@code INVITED} constant. */
        INVITED,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code CANNOT_POST} constant. */
        CANNOT_POST,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code JOINED} constant. */
        JOINED,
        /** The {@code INVITED} constant. */
        INVITED,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code CANNOT_POST} constant. */
        CANNOT_POST,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
