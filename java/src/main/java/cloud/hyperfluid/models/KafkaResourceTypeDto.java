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
public final class KafkaResourceTypeDto implements ToQueryParam {
    /** The value {@code "topic"}. */
    public static final KafkaResourceTypeDto TOPIC = new KafkaResourceTypeDto("topic", Value.TOPIC);

    /** The value {@code "group"}. */
    public static final KafkaResourceTypeDto GROUP = new KafkaResourceTypeDto("group", Value.GROUP);

    /** The value {@code "transactional_id"}. */
    public static final KafkaResourceTypeDto TRANSACTIONAL_ID =
            new KafkaResourceTypeDto("transactional_id", Value.TRANSACTIONAL_ID);

    private static final Map<String, KafkaResourceTypeDto> constants =
            Map.ofEntries(
                    Map.entry("topic", TOPIC),
                    Map.entry("group", GROUP),
                    Map.entry("transactional_id", TRANSACTIONAL_ID));

    private final String value;
    private final Value variant;

    private KafkaResourceTypeDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaResourceTypeDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaResourceTypeDto of(String value) {
        KafkaResourceTypeDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaResourceTypeDto(value, Value._UNKNOWN);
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
                    "unknown KafkaResourceTypeDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaResourceTypeDto
                && Objects.equals(value, ((KafkaResourceTypeDto) o).value);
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
        /** The {@code TOPIC} constant. */
        TOPIC,
        /** The {@code GROUP} constant. */
        GROUP,
        /** The {@code TRANSACTIONAL_ID} constant. */
        TRANSACTIONAL_ID
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TOPIC} constant. */
        TOPIC,
        /** The {@code GROUP} constant. */
        GROUP,
        /** The {@code TRANSACTIONAL_ID} constant. */
        TRANSACTIONAL_ID,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
