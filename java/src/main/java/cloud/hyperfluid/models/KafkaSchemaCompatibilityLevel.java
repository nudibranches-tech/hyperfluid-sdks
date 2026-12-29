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
public final class KafkaSchemaCompatibilityLevel implements ToQueryParam {
    /** The value {@code "BACKWARD"}. */
    public static final KafkaSchemaCompatibilityLevel BACKWARD =
            new KafkaSchemaCompatibilityLevel("BACKWARD", Value.BACKWARD);

    /** The value {@code "BACKWARD_TRANSITIVE"}. */
    public static final KafkaSchemaCompatibilityLevel BACKWARD_TRANSITIVE =
            new KafkaSchemaCompatibilityLevel("BACKWARD_TRANSITIVE", Value.BACKWARD_TRANSITIVE);

    /** The value {@code "FORWARD"}. */
    public static final KafkaSchemaCompatibilityLevel FORWARD =
            new KafkaSchemaCompatibilityLevel("FORWARD", Value.FORWARD);

    /** The value {@code "FORWARD_TRANSITIVE"}. */
    public static final KafkaSchemaCompatibilityLevel FORWARD_TRANSITIVE =
            new KafkaSchemaCompatibilityLevel("FORWARD_TRANSITIVE", Value.FORWARD_TRANSITIVE);

    /** The value {@code "FULL"}. */
    public static final KafkaSchemaCompatibilityLevel FULL =
            new KafkaSchemaCompatibilityLevel("FULL", Value.FULL);

    /** The value {@code "FULL_TRANSITIVE"}. */
    public static final KafkaSchemaCompatibilityLevel FULL_TRANSITIVE =
            new KafkaSchemaCompatibilityLevel("FULL_TRANSITIVE", Value.FULL_TRANSITIVE);

    /** The value {@code "NONE"}. */
    public static final KafkaSchemaCompatibilityLevel NONE =
            new KafkaSchemaCompatibilityLevel("NONE", Value.NONE);

    private static final Map<String, KafkaSchemaCompatibilityLevel> constants =
            Map.ofEntries(
                    Map.entry("BACKWARD", BACKWARD),
                    Map.entry("BACKWARD_TRANSITIVE", BACKWARD_TRANSITIVE),
                    Map.entry("FORWARD", FORWARD),
                    Map.entry("FORWARD_TRANSITIVE", FORWARD_TRANSITIVE),
                    Map.entry("FULL", FULL),
                    Map.entry("FULL_TRANSITIVE", FULL_TRANSITIVE),
                    Map.entry("NONE", NONE));

    private final String value;
    private final Value variant;

    private KafkaSchemaCompatibilityLevel(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaSchemaCompatibilityLevel holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaSchemaCompatibilityLevel of(String value) {
        KafkaSchemaCompatibilityLevel constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new KafkaSchemaCompatibilityLevel(value, Value._UNKNOWN);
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
                    "unknown KafkaSchemaCompatibilityLevel: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaSchemaCompatibilityLevel
                && Objects.equals(value, ((KafkaSchemaCompatibilityLevel) o).value);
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
        /** The {@code BACKWARD} constant. */
        BACKWARD,
        /** The {@code BACKWARD_TRANSITIVE} constant. */
        BACKWARD_TRANSITIVE,
        /** The {@code FORWARD} constant. */
        FORWARD,
        /** The {@code FORWARD_TRANSITIVE} constant. */
        FORWARD_TRANSITIVE,
        /** The {@code FULL} constant. */
        FULL,
        /** The {@code FULL_TRANSITIVE} constant. */
        FULL_TRANSITIVE,
        /** The {@code NONE} constant. */
        NONE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BACKWARD} constant. */
        BACKWARD,
        /** The {@code BACKWARD_TRANSITIVE} constant. */
        BACKWARD_TRANSITIVE,
        /** The {@code FORWARD} constant. */
        FORWARD,
        /** The {@code FORWARD_TRANSITIVE} constant. */
        FORWARD_TRANSITIVE,
        /** The {@code FULL} constant. */
        FULL,
        /** The {@code FULL_TRANSITIVE} constant. */
        FULL_TRANSITIVE,
        /** The {@code NONE} constant. */
        NONE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
