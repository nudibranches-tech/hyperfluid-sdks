// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What audit mode does to the workstation preview proxy.
 *
 * <p>The preview forwards arbitrary HTTP and WebSocket traffic to any non-reserved port a user
 * listens on, so a <code>ttyd</code> on :8080 is a terminal the console tap never sees. An audit
 * mode that ignores that is theatre, so the posture is an explicit, recorded decision rather than
 * an oversight.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PreviewPosture implements ToQueryParam {
    /** The value {@code "allow"}. */
    public static final PreviewPosture ALLOW = new PreviewPosture("allow", Value.ALLOW);

    /** The value {@code "record"}. */
    public static final PreviewPosture RECORD = new PreviewPosture("record", Value.RECORD);

    /** The value {@code "block"}. */
    public static final PreviewPosture BLOCK = new PreviewPosture("block", Value.BLOCK);

    private static final Map<String, PreviewPosture> constants =
            Map.ofEntries(
                    Map.entry("allow", ALLOW),
                    Map.entry("record", RECORD),
                    Map.entry("block", BLOCK));

    private final String value;
    private final Value variant;

    private PreviewPosture(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PreviewPosture holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PreviewPosture of(String value) {
        PreviewPosture constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PreviewPosture(value, Value._UNKNOWN);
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
                    "unknown PreviewPosture: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PreviewPosture && Objects.equals(value, ((PreviewPosture) o).value);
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
        /** The {@code ALLOW} constant. */
        ALLOW,
        /** The {@code RECORD} constant. */
        RECORD,
        /** The {@code BLOCK} constant. */
        BLOCK
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALLOW} constant. */
        ALLOW,
        /** The {@code RECORD} constant. */
        RECORD,
        /** The {@code BLOCK} constant. */
        BLOCK,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
