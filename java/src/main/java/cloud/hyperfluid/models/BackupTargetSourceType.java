// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a backup target writes, as its creation named it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BackupTargetSourceType implements ToQueryParam {
    /** The value {@code "internal"}. */
    public static final BackupTargetSourceType INTERNAL =
            new BackupTargetSourceType("internal", Value.INTERNAL);

    /** The value {@code "external"}. */
    public static final BackupTargetSourceType EXTERNAL =
            new BackupTargetSourceType("external", Value.EXTERNAL);

    /** The value {@code "platform"}. */
    public static final BackupTargetSourceType PLATFORM =
            new BackupTargetSourceType("platform", Value.PLATFORM);

    private static final Map<String, BackupTargetSourceType> constants =
            Map.ofEntries(
                    Map.entry("internal", INTERNAL),
                    Map.entry("external", EXTERNAL),
                    Map.entry("platform", PLATFORM));

    private final String value;
    private final Value variant;

    private BackupTargetSourceType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BackupTargetSourceType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BackupTargetSourceType of(String value) {
        BackupTargetSourceType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BackupTargetSourceType(value, Value._UNKNOWN);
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
                    "unknown BackupTargetSourceType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BackupTargetSourceType
                && Objects.equals(value, ((BackupTargetSourceType) o).value);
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
        /** The {@code INTERNAL} constant. */
        INTERNAL,
        /** The {@code EXTERNAL} constant. */
        EXTERNAL,
        /** The {@code PLATFORM} constant. */
        PLATFORM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INTERNAL} constant. */
        INTERNAL,
        /** The {@code EXTERNAL} constant. */
        EXTERNAL,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
