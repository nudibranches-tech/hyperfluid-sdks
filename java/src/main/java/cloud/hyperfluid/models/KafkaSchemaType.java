// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The schema languages, lowercase on this API (the registry's own spelling is uppercase).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class KafkaSchemaType implements ToQueryParam {
    /** The value {@code "avro"}. */
    public static final KafkaSchemaType AVRO = new KafkaSchemaType("avro", Value.AVRO);

    /** The value {@code "protobuf"}. */
    public static final KafkaSchemaType PROTOBUF = new KafkaSchemaType("protobuf", Value.PROTOBUF);

    /** The value {@code "json"}. */
    public static final KafkaSchemaType JSON = new KafkaSchemaType("json", Value.JSON);

    private static final Map<String, KafkaSchemaType> constants =
            Map.ofEntries(
                    Map.entry("avro", AVRO),
                    Map.entry("protobuf", PROTOBUF),
                    Map.entry("json", JSON));

    private final String value;
    private final Value variant;

    private KafkaSchemaType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaSchemaType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaSchemaType of(String value) {
        KafkaSchemaType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaSchemaType(value, Value._UNKNOWN);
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
                    "unknown KafkaSchemaType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaSchemaType && Objects.equals(value, ((KafkaSchemaType) o).value);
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
        /** The {@code AVRO} constant. */
        AVRO,
        /** The {@code PROTOBUF} constant. */
        PROTOBUF,
        /** The {@code JSON} constant. */
        JSON
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AVRO} constant. */
        AVRO,
        /** The {@code PROTOBUF} constant. */
        PROTOBUF,
        /** The {@code JSON} constant. */
        JSON,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
