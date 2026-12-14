// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The inference providers a model can come from, as the dev workstation and every other surface
 * that picks a model (a Yggdrasil catalog, ADR-0060 D11) name them on the wire.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InferenceProvider implements ToQueryParam {
    /** The value {@code "sapience"}. */
    public static final InferenceProvider SAPIENCE =
            new InferenceProvider("sapience", Value.SAPIENCE);

    /** The value {@code "openrouter"}. */
    public static final InferenceProvider OPENROUTER =
            new InferenceProvider("openrouter", Value.OPENROUTER);

    /** The value {@code "claude"}. */
    public static final InferenceProvider CLAUDE = new InferenceProvider("claude", Value.CLAUDE);

    private static final Map<String, InferenceProvider> constants =
            Map.ofEntries(
                    Map.entry("sapience", SAPIENCE),
                    Map.entry("openrouter", OPENROUTER),
                    Map.entry("claude", CLAUDE));

    private final String value;
    private final Value variant;

    private InferenceProvider(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InferenceProvider holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InferenceProvider of(String value) {
        InferenceProvider constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InferenceProvider(value, Value._UNKNOWN);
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
                    "unknown InferenceProvider: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InferenceProvider
                && Objects.equals(value, ((InferenceProvider) o).value);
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
        /** The {@code SAPIENCE} constant. */
        SAPIENCE,
        /** The {@code OPENROUTER} constant. */
        OPENROUTER,
        /** The {@code CLAUDE} constant. */
        CLAUDE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SAPIENCE} constant. */
        SAPIENCE,
        /** The {@code OPENROUTER} constant. */
        OPENROUTER,
        /** The {@code CLAUDE} constant. */
        CLAUDE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
