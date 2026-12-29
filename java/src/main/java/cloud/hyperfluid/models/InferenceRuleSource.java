// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a rule's value comes from.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InferenceRuleSource implements ToQueryParam {
    /** The value {@code "built_in"}. */
    public static final InferenceRuleSource BUILT_IN =
            new InferenceRuleSource("built_in", Value.BUILT_IN);

    /** The value {@code "platform"}. */
    public static final InferenceRuleSource PLATFORM =
            new InferenceRuleSource("platform", Value.PLATFORM);

    /** The value {@code "organization"}. */
    public static final InferenceRuleSource ORGANIZATION =
            new InferenceRuleSource("organization", Value.ORGANIZATION);

    private static final Map<String, InferenceRuleSource> constants =
            Map.ofEntries(
                    Map.entry("built_in", BUILT_IN),
                    Map.entry("platform", PLATFORM),
                    Map.entry("organization", ORGANIZATION));

    private final String value;
    private final Value variant;

    private InferenceRuleSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InferenceRuleSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InferenceRuleSource of(String value) {
        InferenceRuleSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InferenceRuleSource(value, Value._UNKNOWN);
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
                    "unknown InferenceRuleSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InferenceRuleSource
                && Objects.equals(value, ((InferenceRuleSource) o).value);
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
        /** The {@code BUILT_IN} constant. */
        BUILT_IN,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BUILT_IN} constant. */
        BUILT_IN,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
