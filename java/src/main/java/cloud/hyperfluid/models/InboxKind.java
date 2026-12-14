// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a row asks for. The three kinds of the Inbox's filters, and <code>act</code> for every other
 * step a person takes (Submit, Put on Staging, Put live…).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InboxKind implements ToQueryParam {
    /** The value {@code "approve"}. */
    public static final InboxKind APPROVE = new InboxKind("approve", Value.APPROVE);

    /** The value {@code "approve_version"}. */
    public static final InboxKind APPROVE_VERSION =
            new InboxKind("approve_version", Value.APPROVE_VERSION);

    /** The value {@code "sign_off"}. */
    public static final InboxKind SIGN_OFF = new InboxKind("sign_off", Value.SIGN_OFF);

    /** The value {@code "failing"}. */
    public static final InboxKind FAILING = new InboxKind("failing", Value.FAILING);

    /** The value {@code "act"}. */
    public static final InboxKind ACT = new InboxKind("act", Value.ACT);

    private static final Map<String, InboxKind> constants =
            Map.ofEntries(
                    Map.entry("approve", APPROVE),
                    Map.entry("approve_version", APPROVE_VERSION),
                    Map.entry("sign_off", SIGN_OFF),
                    Map.entry("failing", FAILING),
                    Map.entry("act", ACT));

    private final String value;
    private final Value variant;

    private InboxKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InboxKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InboxKind of(String value) {
        InboxKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InboxKind(value, Value._UNKNOWN);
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
                    "unknown InboxKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InboxKind && Objects.equals(value, ((InboxKind) o).value);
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
        /** The {@code APPROVE} constant. */
        APPROVE,
        /** The {@code APPROVE_VERSION} constant. */
        APPROVE_VERSION,
        /** The {@code SIGN_OFF} constant. */
        SIGN_OFF,
        /** The {@code FAILING} constant. */
        FAILING,
        /** The {@code ACT} constant. */
        ACT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code APPROVE} constant. */
        APPROVE,
        /** The {@code APPROVE_VERSION} constant. */
        APPROVE_VERSION,
        /** The {@code SIGN_OFF} constant. */
        SIGN_OFF,
        /** The {@code FAILING} constant. */
        FAILING,
        /** The {@code ACT} constant. */
        ACT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
