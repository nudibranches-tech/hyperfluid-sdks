// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What the workstation's pod holds.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ScmPodState implements ToQueryParam {
    /** The value {@code "ok"}. */
    public static final ScmPodState OK = new ScmPodState("ok", Value.OK);

    /** The value {@code "propagating"}. */
    public static final ScmPodState PROPAGATING = new ScmPodState("propagating", Value.PROPAGATING);

    /** The value {@code "stale"}. */
    public static final ScmPodState STALE = new ScmPodState("stale", Value.STALE);

    /** The value {@code "auth_failed"}. */
    public static final ScmPodState AUTH_FAILED = new ScmPodState("auth_failed", Value.AUTH_FAILED);

    /** The value {@code "unreachable"}. */
    public static final ScmPodState UNREACHABLE = new ScmPodState("unreachable", Value.UNREACHABLE);

    /** The value {@code "no_helper"}. */
    public static final ScmPodState NO_HELPER = new ScmPodState("no_helper", Value.NO_HELPER);

    /** The value {@code "no_token"}. */
    public static final ScmPodState NO_TOKEN = new ScmPodState("no_token", Value.NO_TOKEN);

    /** The value {@code "not_running"}. */
    public static final ScmPodState NOT_RUNNING = new ScmPodState("not_running", Value.NOT_RUNNING);

    /** The value {@code "origin_mismatch"}. */
    public static final ScmPodState ORIGIN_MISMATCH =
            new ScmPodState("origin_mismatch", Value.ORIGIN_MISMATCH);

    /** The value {@code "unknown"}. */
    public static final ScmPodState UNKNOWN = new ScmPodState("unknown", Value.UNKNOWN);

    private static final Map<String, ScmPodState> constants =
            Map.ofEntries(
                    Map.entry("ok", OK),
                    Map.entry("propagating", PROPAGATING),
                    Map.entry("stale", STALE),
                    Map.entry("auth_failed", AUTH_FAILED),
                    Map.entry("unreachable", UNREACHABLE),
                    Map.entry("no_helper", NO_HELPER),
                    Map.entry("no_token", NO_TOKEN),
                    Map.entry("not_running", NOT_RUNNING),
                    Map.entry("origin_mismatch", ORIGIN_MISMATCH),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private ScmPodState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ScmPodState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ScmPodState of(String value) {
        ScmPodState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ScmPodState(value, Value._UNKNOWN);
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
                    "unknown ScmPodState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ScmPodState && Objects.equals(value, ((ScmPodState) o).value);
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
        /** The {@code OK} constant. */
        OK,
        /** The {@code PROPAGATING} constant. */
        PROPAGATING,
        /** The {@code STALE} constant. */
        STALE,
        /** The {@code AUTH_FAILED} constant. */
        AUTH_FAILED,
        /** The {@code UNREACHABLE} constant. */
        UNREACHABLE,
        /** The {@code NO_HELPER} constant. */
        NO_HELPER,
        /** The {@code NO_TOKEN} constant. */
        NO_TOKEN,
        /** The {@code NOT_RUNNING} constant. */
        NOT_RUNNING,
        /** The {@code ORIGIN_MISMATCH} constant. */
        ORIGIN_MISMATCH,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OK} constant. */
        OK,
        /** The {@code PROPAGATING} constant. */
        PROPAGATING,
        /** The {@code STALE} constant. */
        STALE,
        /** The {@code AUTH_FAILED} constant. */
        AUTH_FAILED,
        /** The {@code UNREACHABLE} constant. */
        UNREACHABLE,
        /** The {@code NO_HELPER} constant. */
        NO_HELPER,
        /** The {@code NO_TOKEN} constant. */
        NO_TOKEN,
        /** The {@code NOT_RUNNING} constant. */
        NOT_RUNNING,
        /** The {@code ORIGIN_MISMATCH} constant. */
        ORIGIN_MISMATCH,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
