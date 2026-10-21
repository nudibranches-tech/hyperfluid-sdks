// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What happened to a Git source. Only events are recorded, never every check.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SourceSyncKind implements ToQueryParam {
    /** The value {@code "applied"}. */
    public static final SourceSyncKind APPLIED = new SourceSyncKind("applied", Value.APPLIED);

    /** The value {@code "no_change"}. */
    public static final SourceSyncKind NO_CHANGE = new SourceSyncKind("no_change", Value.NO_CHANGE);

    /** The value {@code "failed"}. */
    public static final SourceSyncKind FAILED = new SourceSyncKind("failed", Value.FAILED);

    /** The value {@code "recovered"}. */
    public static final SourceSyncKind RECOVERED = new SourceSyncKind("recovered", Value.RECOVERED);

    /** The value {@code "warning"}. */
    public static final SourceSyncKind WARNING = new SourceSyncKind("warning", Value.WARNING);

    /** The value {@code "available"}. */
    public static final SourceSyncKind AVAILABLE = new SourceSyncKind("available", Value.AVAILABLE);

    /** The value {@code "attached"}. */
    public static final SourceSyncKind ATTACHED = new SourceSyncKind("attached", Value.ATTACHED);

    /** The value {@code "edited"}. */
    public static final SourceSyncKind EDITED = new SourceSyncKind("edited", Value.EDITED);

    /** The value {@code "detached"}. */
    public static final SourceSyncKind DETACHED = new SourceSyncKind("detached", Value.DETACHED);

    private static final Map<String, SourceSyncKind> constants =
            Map.ofEntries(
                    Map.entry("applied", APPLIED),
                    Map.entry("no_change", NO_CHANGE),
                    Map.entry("failed", FAILED),
                    Map.entry("recovered", RECOVERED),
                    Map.entry("warning", WARNING),
                    Map.entry("available", AVAILABLE),
                    Map.entry("attached", ATTACHED),
                    Map.entry("edited", EDITED),
                    Map.entry("detached", DETACHED));

    private final String value;
    private final Value variant;

    private SourceSyncKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SourceSyncKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SourceSyncKind of(String value) {
        SourceSyncKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SourceSyncKind(value, Value._UNKNOWN);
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
                    "unknown SourceSyncKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SourceSyncKind && Objects.equals(value, ((SourceSyncKind) o).value);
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
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code NO_CHANGE} constant. */
        NO_CHANGE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code RECOVERED} constant. */
        RECOVERED,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code AVAILABLE} constant. */
        AVAILABLE,
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code EDITED} constant. */
        EDITED,
        /** The {@code DETACHED} constant. */
        DETACHED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code NO_CHANGE} constant. */
        NO_CHANGE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code RECOVERED} constant. */
        RECOVERED,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code AVAILABLE} constant. */
        AVAILABLE,
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code EDITED} constant. */
        EDITED,
        /** The {@code DETACHED} constant. */
        DETACHED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
