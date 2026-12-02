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
public final class ArgocdSyncStatus implements ToQueryParam {
    /** The value {@code "synced"}. */
    public static final ArgocdSyncStatus SYNCED = new ArgocdSyncStatus("synced", Value.SYNCED);

    /** The value {@code "out_of_sync"}. */
    public static final ArgocdSyncStatus OUT_OF_SYNC =
            new ArgocdSyncStatus("out_of_sync", Value.OUT_OF_SYNC);

    /** The value {@code "unknown"}. */
    public static final ArgocdSyncStatus UNKNOWN = new ArgocdSyncStatus("unknown", Value.UNKNOWN);

    private static final Map<String, ArgocdSyncStatus> constants =
            Map.ofEntries(
                    Map.entry("synced", SYNCED),
                    Map.entry("out_of_sync", OUT_OF_SYNC),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private ArgocdSyncStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArgocdSyncStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArgocdSyncStatus of(String value) {
        ArgocdSyncStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArgocdSyncStatus(value, Value._UNKNOWN);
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
                    "unknown ArgocdSyncStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArgocdSyncStatus && Objects.equals(value, ((ArgocdSyncStatus) o).value);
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
        /** The {@code SYNCED} constant. */
        SYNCED,
        /** The {@code OUT_OF_SYNC} constant. */
        OUT_OF_SYNC,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SYNCED} constant. */
        SYNCED,
        /** The {@code OUT_OF_SYNC} constant. */
        OUT_OF_SYNC,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
