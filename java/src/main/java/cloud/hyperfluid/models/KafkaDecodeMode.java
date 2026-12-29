// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How the payloads of a read are decoded.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class KafkaDecodeMode implements ToQueryParam {
    /** The value {@code "auto"}. */
    public static final KafkaDecodeMode AUTO = new KafkaDecodeMode("auto", Value.AUTO);

    /** The value {@code "utf8"}. */
    public static final KafkaDecodeMode UTF8 = new KafkaDecodeMode("utf8", Value.UTF8);

    /** The value {@code "json"}. */
    public static final KafkaDecodeMode JSON = new KafkaDecodeMode("json", Value.JSON);

    /** The value {@code "schema_registry"}. */
    public static final KafkaDecodeMode SCHEMA_REGISTRY =
            new KafkaDecodeMode("schema_registry", Value.SCHEMA_REGISTRY);

    /** The value {@code "base64"}. */
    public static final KafkaDecodeMode BASE64 = new KafkaDecodeMode("base64", Value.BASE64);

    private static final Map<String, KafkaDecodeMode> constants =
            Map.ofEntries(
                    Map.entry("auto", AUTO),
                    Map.entry("utf8", UTF8),
                    Map.entry("json", JSON),
                    Map.entry("schema_registry", SCHEMA_REGISTRY),
                    Map.entry("base64", BASE64));

    private final String value;
    private final Value variant;

    private KafkaDecodeMode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaDecodeMode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaDecodeMode of(String value) {
        KafkaDecodeMode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaDecodeMode(value, Value._UNKNOWN);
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
                    "unknown KafkaDecodeMode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaDecodeMode && Objects.equals(value, ((KafkaDecodeMode) o).value);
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
        /** The {@code AUTO} constant. */
        AUTO,
        /** The {@code UTF8} constant. */
        UTF8,
        /** The {@code JSON} constant. */
        JSON,
        /** The {@code SCHEMA_REGISTRY} constant. */
        SCHEMA_REGISTRY,
        /** The {@code BASE64} constant. */
        BASE64
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AUTO} constant. */
        AUTO,
        /** The {@code UTF8} constant. */
        UTF8,
        /** The {@code JSON} constant. */
        JSON,
        /** The {@code SCHEMA_REGISTRY} constant. */
        SCHEMA_REGISTRY,
        /** The {@code BASE64} constant. */
        BASE64,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
