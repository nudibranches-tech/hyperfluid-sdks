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
public final class DataDockStatus implements ToQueryParam {
    /** The value {@code "Offline"}. */
    public static final DataDockStatus OFFLINE = new DataDockStatus("Offline", Value.OFFLINE);

    /** The value {@code "Online"}. */
    public static final DataDockStatus ONLINE = new DataDockStatus("Online", Value.ONLINE);

    /** The value {@code "Pending"}. */
    public static final DataDockStatus PENDING = new DataDockStatus("Pending", Value.PENDING);

    /** The value {@code "Sleeping"}. */
    public static final DataDockStatus SLEEPING = new DataDockStatus("Sleeping", Value.SLEEPING);

    /** The value {@code "Deleting"}. */
    public static final DataDockStatus DELETING = new DataDockStatus("Deleting", Value.DELETING);

    /** The value {@code "Checking"}. */
    public static final DataDockStatus CHECKING = new DataDockStatus("Checking", Value.CHECKING);

    private static final Map<String, DataDockStatus> constants =
            Map.ofEntries(
                    Map.entry("Offline", OFFLINE),
                    Map.entry("Online", ONLINE),
                    Map.entry("Pending", PENDING),
                    Map.entry("Sleeping", SLEEPING),
                    Map.entry("Deleting", DELETING),
                    Map.entry("Checking", CHECKING));

    private final String value;
    private final Value variant;

    private DataDockStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DataDockStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DataDockStatus of(String value) {
        DataDockStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DataDockStatus(value, Value._UNKNOWN);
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
                    "unknown DataDockStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DataDockStatus && Objects.equals(value, ((DataDockStatus) o).value);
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
        /** The {@code OFFLINE} constant. */
        OFFLINE,
        /** The {@code ONLINE} constant. */
        ONLINE,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SLEEPING} constant. */
        SLEEPING,
        /** The {@code DELETING} constant. */
        DELETING,
        /** The {@code CHECKING} constant. */
        CHECKING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OFFLINE} constant. */
        OFFLINE,
        /** The {@code ONLINE} constant. */
        ONLINE,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SLEEPING} constant. */
        SLEEPING,
        /** The {@code DELETING} constant. */
        DELETING,
        /** The {@code CHECKING} constant. */
        CHECKING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
