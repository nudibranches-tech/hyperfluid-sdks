// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a bot's notifier stands.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MatrixBotPhase implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final MatrixBotPhase PENDING = new MatrixBotPhase("pending", Value.PENDING);

    /** The value {@code "connecting"}. */
    public static final MatrixBotPhase CONNECTING =
            new MatrixBotPhase("connecting", Value.CONNECTING);

    /** The value {@code "connected"}. */
    public static final MatrixBotPhase CONNECTED = new MatrixBotPhase("connected", Value.CONNECTED);

    /** The value {@code "needs_login"}. */
    public static final MatrixBotPhase NEEDS_LOGIN =
            new MatrixBotPhase("needs_login", Value.NEEDS_LOGIN);

    /** The value {@code "degraded"}. */
    public static final MatrixBotPhase DEGRADED = new MatrixBotPhase("degraded", Value.DEGRADED);

    /** The value {@code "disabled"}. */
    public static final MatrixBotPhase DISABLED = new MatrixBotPhase("disabled", Value.DISABLED);

    /** The value {@code "unknown"}. */
    public static final MatrixBotPhase UNKNOWN = new MatrixBotPhase("unknown", Value.UNKNOWN);

    private static final Map<String, MatrixBotPhase> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("connecting", CONNECTING),
                    Map.entry("connected", CONNECTED),
                    Map.entry("needs_login", NEEDS_LOGIN),
                    Map.entry("degraded", DEGRADED),
                    Map.entry("disabled", DISABLED),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private MatrixBotPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MatrixBotPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MatrixBotPhase of(String value) {
        MatrixBotPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MatrixBotPhase(value, Value._UNKNOWN);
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
                    "unknown MatrixBotPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MatrixBotPhase && Objects.equals(value, ((MatrixBotPhase) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code CONNECTING} constant. */
        CONNECTING,
        /** The {@code CONNECTED} constant. */
        CONNECTED,
        /** The {@code NEEDS_LOGIN} constant. */
        NEEDS_LOGIN,
        /** The {@code DEGRADED} constant. */
        DEGRADED,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code CONNECTING} constant. */
        CONNECTING,
        /** The {@code CONNECTED} constant. */
        CONNECTED,
        /** The {@code NEEDS_LOGIN} constant. */
        NEEDS_LOGIN,
        /** The {@code DEGRADED} constant. */
        DEGRADED,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
