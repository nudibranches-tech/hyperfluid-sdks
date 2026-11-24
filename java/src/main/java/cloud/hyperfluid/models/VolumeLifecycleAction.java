// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What happened to a volume (ADR-0060 D-K).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VolumeLifecycleAction implements ToQueryParam {
    /** The value {@code "created"}. */
    public static final VolumeLifecycleAction CREATED =
            new VolumeLifecycleAction("created", Value.CREATED);

    /** The value {@code "resized"}. */
    public static final VolumeLifecycleAction RESIZED =
            new VolumeLifecycleAction("resized", Value.RESIZED);

    /** The value {@code "attached"}. */
    public static final VolumeLifecycleAction ATTACHED =
            new VolumeLifecycleAction("attached", Value.ATTACHED);

    /** The value {@code "detached"}. */
    public static final VolumeLifecycleAction DETACHED =
            new VolumeLifecycleAction("detached", Value.DETACHED);

    /** The value {@code "deleted"}. */
    public static final VolumeLifecycleAction DELETED =
            new VolumeLifecycleAction("deleted", Value.DELETED);

    private static final Map<String, VolumeLifecycleAction> constants =
            Map.ofEntries(
                    Map.entry("created", CREATED),
                    Map.entry("resized", RESIZED),
                    Map.entry("attached", ATTACHED),
                    Map.entry("detached", DETACHED),
                    Map.entry("deleted", DELETED));

    private final String value;
    private final Value variant;

    private VolumeLifecycleAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeLifecycleAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeLifecycleAction of(String value) {
        VolumeLifecycleAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeLifecycleAction(value, Value._UNKNOWN);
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
                    "unknown VolumeLifecycleAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeLifecycleAction
                && Objects.equals(value, ((VolumeLifecycleAction) o).value);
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
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code RESIZED} constant. */
        RESIZED,
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code DETACHED} constant. */
        DETACHED,
        /** The {@code DELETED} constant. */
        DELETED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code RESIZED} constant. */
        RESIZED,
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code DETACHED} constant. */
        DETACHED,
        /** The {@code DELETED} constant. */
        DELETED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
