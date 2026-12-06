// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How an environment was labelled by the organization (D-C2-13). Production is a label, never a
 * guess: until an organization labels it, an environment is <code>unlabelled</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EnvironmentClassification implements ToQueryParam {
    /** The value {@code "unlabelled"}. */
    public static final EnvironmentClassification UNLABELLED =
            new EnvironmentClassification("unlabelled", Value.UNLABELLED);

    /** The value {@code "production"}. */
    public static final EnvironmentClassification PRODUCTION =
            new EnvironmentClassification("production", Value.PRODUCTION);

    /** The value {@code "staging"}. */
    public static final EnvironmentClassification STAGING =
            new EnvironmentClassification("staging", Value.STAGING);

    /** The value {@code "development"}. */
    public static final EnvironmentClassification DEVELOPMENT =
            new EnvironmentClassification("development", Value.DEVELOPMENT);

    /** The value {@code "regulated"}. */
    public static final EnvironmentClassification REGULATED =
            new EnvironmentClassification("regulated", Value.REGULATED);

    private static final Map<String, EnvironmentClassification> constants =
            Map.ofEntries(
                    Map.entry("unlabelled", UNLABELLED),
                    Map.entry("production", PRODUCTION),
                    Map.entry("staging", STAGING),
                    Map.entry("development", DEVELOPMENT),
                    Map.entry("regulated", REGULATED));

    private final String value;
    private final Value variant;

    private EnvironmentClassification(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EnvironmentClassification holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EnvironmentClassification of(String value) {
        EnvironmentClassification constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EnvironmentClassification(value, Value._UNKNOWN);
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
                    "unknown EnvironmentClassification: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EnvironmentClassification
                && Objects.equals(value, ((EnvironmentClassification) o).value);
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
        /** The {@code UNLABELLED} constant. */
        UNLABELLED,
        /** The {@code PRODUCTION} constant. */
        PRODUCTION,
        /** The {@code STAGING} constant. */
        STAGING,
        /** The {@code DEVELOPMENT} constant. */
        DEVELOPMENT,
        /** The {@code REGULATED} constant. */
        REGULATED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UNLABELLED} constant. */
        UNLABELLED,
        /** The {@code PRODUCTION} constant. */
        PRODUCTION,
        /** The {@code STAGING} constant. */
        STAGING,
        /** The {@code DEVELOPMENT} constant. */
        DEVELOPMENT,
        /** The {@code REGULATED} constant. */
        REGULATED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
