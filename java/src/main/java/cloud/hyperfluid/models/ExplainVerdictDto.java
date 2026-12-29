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
public final class ExplainVerdictDto implements ToQueryParam {
    /** The value {@code "allowed"}. */
    public static final ExplainVerdictDto ALLOWED = new ExplainVerdictDto("allowed", Value.ALLOWED);

    /** The value {@code "not_in_environment"}. */
    public static final ExplainVerdictDto NOT_IN_ENVIRONMENT =
            new ExplainVerdictDto("not_in_environment", Value.NOT_IN_ENVIRONMENT);

    /** The value {@code "not_allowed_by_organization"}. */
    public static final ExplainVerdictDto NOT_ALLOWED_BY_ORGANIZATION =
            new ExplainVerdictDto("not_allowed_by_organization", Value.NOT_ALLOWED_BY_ORGANIZATION);

    /** The value {@code "not_offered_by_platform"}. */
    public static final ExplainVerdictDto NOT_OFFERED_BY_PLATFORM =
            new ExplainVerdictDto("not_offered_by_platform", Value.NOT_OFFERED_BY_PLATFORM);

    private static final Map<String, ExplainVerdictDto> constants =
            Map.ofEntries(
                    Map.entry("allowed", ALLOWED),
                    Map.entry("not_in_environment", NOT_IN_ENVIRONMENT),
                    Map.entry("not_allowed_by_organization", NOT_ALLOWED_BY_ORGANIZATION),
                    Map.entry("not_offered_by_platform", NOT_OFFERED_BY_PLATFORM));

    private final String value;
    private final Value variant;

    private ExplainVerdictDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ExplainVerdictDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ExplainVerdictDto of(String value) {
        ExplainVerdictDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ExplainVerdictDto(value, Value._UNKNOWN);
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
                    "unknown ExplainVerdictDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ExplainVerdictDto
                && Objects.equals(value, ((ExplainVerdictDto) o).value);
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
        /** The {@code ALLOWED} constant. */
        ALLOWED,
        /** The {@code NOT_IN_ENVIRONMENT} constant. */
        NOT_IN_ENVIRONMENT,
        /** The {@code NOT_ALLOWED_BY_ORGANIZATION} constant. */
        NOT_ALLOWED_BY_ORGANIZATION,
        /** The {@code NOT_OFFERED_BY_PLATFORM} constant. */
        NOT_OFFERED_BY_PLATFORM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALLOWED} constant. */
        ALLOWED,
        /** The {@code NOT_IN_ENVIRONMENT} constant. */
        NOT_IN_ENVIRONMENT,
        /** The {@code NOT_ALLOWED_BY_ORGANIZATION} constant. */
        NOT_ALLOWED_BY_ORGANIZATION,
        /** The {@code NOT_OFFERED_BY_PLATFORM} constant. */
        NOT_OFFERED_BY_PLATFORM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
