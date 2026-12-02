// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class ArgocdRevisionLockedReason implements ToQueryParam {
    /** The value {@code "multi_source"}. */
    public static final ArgocdRevisionLockedReason MULTI_SOURCE =
            new ArgocdRevisionLockedReason("multi_source", Value.MULTI_SOURCE);

    /** The value {@code "source_hydrator"}. */
    public static final ArgocdRevisionLockedReason SOURCE_HYDRATOR =
            new ArgocdRevisionLockedReason("source_hydrator", Value.SOURCE_HYDRATOR);

    private static final Map<String, ArgocdRevisionLockedReason> constants =
            Map.ofEntries(
                    Map.entry("multi_source", MULTI_SOURCE),
                    Map.entry("source_hydrator", SOURCE_HYDRATOR));

    private final String value;
    private final Value variant;

    private ArgocdRevisionLockedReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArgocdRevisionLockedReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArgocdRevisionLockedReason of(String value) {
        ArgocdRevisionLockedReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArgocdRevisionLockedReason(value, Value._UNKNOWN);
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
                    "unknown ArgocdRevisionLockedReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArgocdRevisionLockedReason
                && Objects.equals(value, ((ArgocdRevisionLockedReason) o).value);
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
        /** The {@code MULTI_SOURCE} constant. */
        MULTI_SOURCE,
        /** The {@code SOURCE_HYDRATOR} constant. */
        SOURCE_HYDRATOR
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MULTI_SOURCE} constant. */
        MULTI_SOURCE,
        /** The {@code SOURCE_HYDRATOR} constant. */
        SOURCE_HYDRATOR,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
