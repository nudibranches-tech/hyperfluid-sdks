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
public final class KafkaOperationDto implements ToQueryParam {
    /** The value {@code "read"}. */
    public static final KafkaOperationDto READ = new KafkaOperationDto("read", Value.READ);

    /** The value {@code "write"}. */
    public static final KafkaOperationDto WRITE = new KafkaOperationDto("write", Value.WRITE);

    /** The value {@code "create"}. */
    public static final KafkaOperationDto CREATE = new KafkaOperationDto("create", Value.CREATE);

    /** The value {@code "delete"}. */
    public static final KafkaOperationDto DELETE = new KafkaOperationDto("delete", Value.DELETE);

    /** The value {@code "alter"}. */
    public static final KafkaOperationDto ALTER = new KafkaOperationDto("alter", Value.ALTER);

    /** The value {@code "describe"}. */
    public static final KafkaOperationDto DESCRIBE =
            new KafkaOperationDto("describe", Value.DESCRIBE);

    /** The value {@code "describe_configs"}. */
    public static final KafkaOperationDto DESCRIBE_CONFIGS =
            new KafkaOperationDto("describe_configs", Value.DESCRIBE_CONFIGS);

    /** The value {@code "alter_configs"}. */
    public static final KafkaOperationDto ALTER_CONFIGS =
            new KafkaOperationDto("alter_configs", Value.ALTER_CONFIGS);

    private static final Map<String, KafkaOperationDto> constants =
            Map.ofEntries(
                    Map.entry("read", READ),
                    Map.entry("write", WRITE),
                    Map.entry("create", CREATE),
                    Map.entry("delete", DELETE),
                    Map.entry("alter", ALTER),
                    Map.entry("describe", DESCRIBE),
                    Map.entry("describe_configs", DESCRIBE_CONFIGS),
                    Map.entry("alter_configs", ALTER_CONFIGS));

    private final String value;
    private final Value variant;

    private KafkaOperationDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaOperationDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaOperationDto of(String value) {
        KafkaOperationDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaOperationDto(value, Value._UNKNOWN);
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
                    "unknown KafkaOperationDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaOperationDto
                && Objects.equals(value, ((KafkaOperationDto) o).value);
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
        /** The {@code READ} constant. */
        READ,
        /** The {@code WRITE} constant. */
        WRITE,
        /** The {@code CREATE} constant. */
        CREATE,
        /** The {@code DELETE} constant. */
        DELETE,
        /** The {@code ALTER} constant. */
        ALTER,
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** The {@code DESCRIBE_CONFIGS} constant. */
        DESCRIBE_CONFIGS,
        /** The {@code ALTER_CONFIGS} constant. */
        ALTER_CONFIGS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READ} constant. */
        READ,
        /** The {@code WRITE} constant. */
        WRITE,
        /** The {@code CREATE} constant. */
        CREATE,
        /** The {@code DELETE} constant. */
        DELETE,
        /** The {@code ALTER} constant. */
        ALTER,
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** The {@code DESCRIBE_CONFIGS} constant. */
        DESCRIBE_CONFIGS,
        /** The {@code ALTER_CONFIGS} constant. */
        ALTER_CONFIGS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
