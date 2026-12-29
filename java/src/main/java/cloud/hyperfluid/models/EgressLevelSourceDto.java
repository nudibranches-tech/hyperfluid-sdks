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
public final class EgressLevelSourceDto implements ToQueryParam {
    /** The value {@code "platform"}. */
    public static final EgressLevelSourceDto PLATFORM =
            new EgressLevelSourceDto("platform", Value.PLATFORM);

    /** The value {@code "platform_rule_reference"}. */
    public static final EgressLevelSourceDto PLATFORM_RULE_REFERENCE =
            new EgressLevelSourceDto("platform_rule_reference", Value.PLATFORM_RULE_REFERENCE);

    /** The value {@code "organization_entry"}. */
    public static final EgressLevelSourceDto ORGANIZATION_ENTRY =
            new EgressLevelSourceDto("organization_entry", Value.ORGANIZATION_ENTRY);

    /** The value {@code "environment"}. */
    public static final EgressLevelSourceDto ENVIRONMENT =
            new EgressLevelSourceDto("environment", Value.ENVIRONMENT);

    private static final Map<String, EgressLevelSourceDto> constants =
            Map.ofEntries(
                    Map.entry("platform", PLATFORM),
                    Map.entry("platform_rule_reference", PLATFORM_RULE_REFERENCE),
                    Map.entry("organization_entry", ORGANIZATION_ENTRY),
                    Map.entry("environment", ENVIRONMENT));

    private final String value;
    private final Value variant;

    private EgressLevelSourceDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EgressLevelSourceDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EgressLevelSourceDto of(String value) {
        EgressLevelSourceDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EgressLevelSourceDto(value, Value._UNKNOWN);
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
                    "unknown EgressLevelSourceDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EgressLevelSourceDto
                && Objects.equals(value, ((EgressLevelSourceDto) o).value);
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
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code PLATFORM_RULE_REFERENCE} constant. */
        PLATFORM_RULE_REFERENCE,
        /** The {@code ORGANIZATION_ENTRY} constant. */
        ORGANIZATION_ENTRY,
        /** The {@code ENVIRONMENT} constant. */
        ENVIRONMENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code PLATFORM_RULE_REFERENCE} constant. */
        PLATFORM_RULE_REFERENCE,
        /** The {@code ORGANIZATION_ENTRY} constant. */
        ORGANIZATION_ENTRY,
        /** The {@code ENVIRONMENT} constant. */
        ENVIRONMENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
