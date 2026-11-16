// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What was done to a workstation's git credential.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ScmCredentialChangeAction implements ToQueryParam {
    /** The value {@code "rotate"}. */
    public static final ScmCredentialChangeAction ROTATE =
            new ScmCredentialChangeAction("rotate", Value.ROTATE);

    /** The value {@code "replace"}. */
    public static final ScmCredentialChangeAction REPLACE =
            new ScmCredentialChangeAction("replace", Value.REPLACE);

    /** The value {@code "refresh"}. */
    public static final ScmCredentialChangeAction REFRESH =
            new ScmCredentialChangeAction("refresh", Value.REFRESH);

    /** The value {@code "remint"}. */
    public static final ScmCredentialChangeAction REMINT =
            new ScmCredentialChangeAction("remint", Value.REMINT);

    /** The value {@code "restart"}. */
    public static final ScmCredentialChangeAction RESTART =
            new ScmCredentialChangeAction("restart", Value.RESTART);

    private static final Map<String, ScmCredentialChangeAction> constants =
            Map.ofEntries(
                    Map.entry("rotate", ROTATE),
                    Map.entry("replace", REPLACE),
                    Map.entry("refresh", REFRESH),
                    Map.entry("remint", REMINT),
                    Map.entry("restart", RESTART));

    private final String value;
    private final Value variant;

    private ScmCredentialChangeAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ScmCredentialChangeAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ScmCredentialChangeAction of(String value) {
        ScmCredentialChangeAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ScmCredentialChangeAction(value, Value._UNKNOWN);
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
                    "unknown ScmCredentialChangeAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ScmCredentialChangeAction
                && Objects.equals(value, ((ScmCredentialChangeAction) o).value);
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
        /** The {@code ROTATE} constant. */
        ROTATE,
        /** The {@code REPLACE} constant. */
        REPLACE,
        /** The {@code REFRESH} constant. */
        REFRESH,
        /** The {@code REMINT} constant. */
        REMINT,
        /** The {@code RESTART} constant. */
        RESTART
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ROTATE} constant. */
        ROTATE,
        /** The {@code REPLACE} constant. */
        REPLACE,
        /** The {@code REFRESH} constant. */
        REFRESH,
        /** The {@code REMINT} constant. */
        REMINT,
        /** The {@code RESTART} constant. */
        RESTART,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
