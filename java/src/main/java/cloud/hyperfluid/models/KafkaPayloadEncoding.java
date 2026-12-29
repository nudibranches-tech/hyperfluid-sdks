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
public final class KafkaPayloadEncoding implements ToQueryParam {
    /** The value {@code "utf8"}. */
    public static final KafkaPayloadEncoding UTF8 = new KafkaPayloadEncoding("utf8", Value.UTF8);

    /** The value {@code "json"}. */
    public static final KafkaPayloadEncoding JSON = new KafkaPayloadEncoding("json", Value.JSON);

    /** The value {@code "avro"}. */
    public static final KafkaPayloadEncoding AVRO = new KafkaPayloadEncoding("avro", Value.AVRO);

    /** The value {@code "protobuf"}. */
    public static final KafkaPayloadEncoding PROTOBUF =
            new KafkaPayloadEncoding("protobuf", Value.PROTOBUF);

    /** The value {@code "json_schema"}. */
    public static final KafkaPayloadEncoding JSON_SCHEMA =
            new KafkaPayloadEncoding("json_schema", Value.JSON_SCHEMA);

    /** The value {@code "base64"}. */
    public static final KafkaPayloadEncoding BASE64 =
            new KafkaPayloadEncoding("base64", Value.BASE64);

    /** The value {@code "null"}. */
    public static final KafkaPayloadEncoding NULL = new KafkaPayloadEncoding("null", Value.NULL);

    private static final Map<String, KafkaPayloadEncoding> constants =
            Map.ofEntries(
                    Map.entry("utf8", UTF8),
                    Map.entry("json", JSON),
                    Map.entry("avro", AVRO),
                    Map.entry("protobuf", PROTOBUF),
                    Map.entry("json_schema", JSON_SCHEMA),
                    Map.entry("base64", BASE64),
                    Map.entry("null", NULL));

    private final String value;
    private final Value variant;

    private KafkaPayloadEncoding(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaPayloadEncoding holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaPayloadEncoding of(String value) {
        KafkaPayloadEncoding constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaPayloadEncoding(value, Value._UNKNOWN);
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
                    "unknown KafkaPayloadEncoding: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaPayloadEncoding
                && Objects.equals(value, ((KafkaPayloadEncoding) o).value);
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
        /** The {@code UTF8} constant. */
        UTF8,
        /** The {@code JSON} constant. */
        JSON,
        /** The {@code AVRO} constant. */
        AVRO,
        /** The {@code PROTOBUF} constant. */
        PROTOBUF,
        /** The {@code JSON_SCHEMA} constant. */
        JSON_SCHEMA,
        /** The {@code BASE64} constant. */
        BASE64,
        /** The {@code NULL} constant. */
        NULL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UTF8} constant. */
        UTF8,
        /** The {@code JSON} constant. */
        JSON,
        /** The {@code AVRO} constant. */
        AVRO,
        /** The {@code PROTOBUF} constant. */
        PROTOBUF,
        /** The {@code JSON_SCHEMA} constant. */
        JSON_SCHEMA,
        /** The {@code BASE64} constant. */
        BASE64,
        /** The {@code NULL} constant. */
        NULL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
