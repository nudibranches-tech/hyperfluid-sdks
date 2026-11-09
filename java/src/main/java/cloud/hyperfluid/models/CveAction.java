// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a matching rule does, from the mildest to the most disruptive.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CveAction implements ToQueryParam {
    /** The value {@code "alert"}. */
    public static final CveAction ALERT = new CveAction("alert", Value.ALERT);

    /** The value {@code "block_deploy"}. */
    public static final CveAction BLOCK_DEPLOY = new CveAction("block_deploy", Value.BLOCK_DEPLOY);

    /** The value {@code "cut_egress"}. */
    public static final CveAction CUT_EGRESS = new CveAction("cut_egress", Value.CUT_EGRESS);

    /** The value {@code "cut_ingress"}. */
    public static final CveAction CUT_INGRESS = new CveAction("cut_ingress", Value.CUT_INGRESS);

    /** The value {@code "isolate"}. */
    public static final CveAction ISOLATE = new CveAction("isolate", Value.ISOLATE);

    /** The value {@code "stop"}. */
    public static final CveAction STOP = new CveAction("stop", Value.STOP);

    private static final Map<String, CveAction> constants =
            Map.ofEntries(
                    Map.entry("alert", ALERT),
                    Map.entry("block_deploy", BLOCK_DEPLOY),
                    Map.entry("cut_egress", CUT_EGRESS),
                    Map.entry("cut_ingress", CUT_INGRESS),
                    Map.entry("isolate", ISOLATE),
                    Map.entry("stop", STOP));

    private final String value;
    private final Value variant;

    private CveAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CveAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CveAction of(String value) {
        CveAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CveAction(value, Value._UNKNOWN);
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
                    "unknown CveAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CveAction && Objects.equals(value, ((CveAction) o).value);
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
        /** The {@code ALERT} constant. */
        ALERT,
        /** The {@code BLOCK_DEPLOY} constant. */
        BLOCK_DEPLOY,
        /** The {@code CUT_EGRESS} constant. */
        CUT_EGRESS,
        /** The {@code CUT_INGRESS} constant. */
        CUT_INGRESS,
        /** The {@code ISOLATE} constant. */
        ISOLATE,
        /** The {@code STOP} constant. */
        STOP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALERT} constant. */
        ALERT,
        /** The {@code BLOCK_DEPLOY} constant. */
        BLOCK_DEPLOY,
        /** The {@code CUT_EGRESS} constant. */
        CUT_EGRESS,
        /** The {@code CUT_INGRESS} constant. */
        CUT_INGRESS,
        /** The {@code ISOLATE} constant. */
        ISOLATE,
        /** The {@code STOP} constant. */
        STOP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
