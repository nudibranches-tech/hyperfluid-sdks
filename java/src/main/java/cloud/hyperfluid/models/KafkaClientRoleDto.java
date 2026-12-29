// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The role of a Kafka client (snake_case on the wire).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class KafkaClientRoleDto implements ToQueryParam {
    /** The value {@code "application"}. */
    public static final KafkaClientRoleDto APPLICATION =
            new KafkaClientRoleDto("application", Value.APPLICATION);

    /** The value {@code "console"}. */
    public static final KafkaClientRoleDto CONSOLE =
            new KafkaClientRoleDto("console", Value.CONSOLE);

    /** The value {@code "ops"}. */
    public static final KafkaClientRoleDto OPS = new KafkaClientRoleDto("ops", Value.OPS);

    /** The value {@code "registry"}. */
    public static final KafkaClientRoleDto REGISTRY =
            new KafkaClientRoleDto("registry", Value.REGISTRY);

    /** The value {@code "connect"}. */
    public static final KafkaClientRoleDto CONNECT =
            new KafkaClientRoleDto("connect", Value.CONNECT);

    /** The value {@code "mirror"}. */
    public static final KafkaClientRoleDto MIRROR = new KafkaClientRoleDto("mirror", Value.MIRROR);

    private static final Map<String, KafkaClientRoleDto> constants =
            Map.ofEntries(
                    Map.entry("application", APPLICATION),
                    Map.entry("console", CONSOLE),
                    Map.entry("ops", OPS),
                    Map.entry("registry", REGISTRY),
                    Map.entry("connect", CONNECT),
                    Map.entry("mirror", MIRROR));

    private final String value;
    private final Value variant;

    private KafkaClientRoleDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaClientRoleDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaClientRoleDto of(String value) {
        KafkaClientRoleDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaClientRoleDto(value, Value._UNKNOWN);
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
                    "unknown KafkaClientRoleDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaClientRoleDto
                && Objects.equals(value, ((KafkaClientRoleDto) o).value);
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
        /** The {@code APPLICATION} constant. */
        APPLICATION,
        /** The {@code CONSOLE} constant. */
        CONSOLE,
        /** The {@code OPS} constant. */
        OPS,
        /** The {@code REGISTRY} constant. */
        REGISTRY,
        /** The {@code CONNECT} constant. */
        CONNECT,
        /** The {@code MIRROR} constant. */
        MIRROR
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code APPLICATION} constant. */
        APPLICATION,
        /** The {@code CONSOLE} constant. */
        CONSOLE,
        /** The {@code OPS} constant. */
        OPS,
        /** The {@code REGISTRY} constant. */
        REGISTRY,
        /** The {@code CONNECT} constant. */
        CONNECT,
        /** The {@code MIRROR} constant. */
        MIRROR,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
