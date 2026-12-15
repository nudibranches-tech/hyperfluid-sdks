// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of the organization's model catalog (<code>sort</code> on <code>
 * GET .../sapience/model-catalog</code>). The cockpit's listing also sorts by the platform's
 * decision; a tenant only ever sees models that are sold, so that column is not offered here.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ModelCatalogSort implements ToQueryParam {
    /** The value {@code "model"}. */
    public static final ModelCatalogSort MODEL = new ModelCatalogSort("model", Value.MODEL);

    /** The value {@code "context_length"}. */
    public static final ModelCatalogSort CONTEXT_LENGTH =
            new ModelCatalogSort("context_length", Value.CONTEXT_LENGTH);

    /** The value {@code "prompt_price"}. */
    public static final ModelCatalogSort PROMPT_PRICE =
            new ModelCatalogSort("prompt_price", Value.PROMPT_PRICE);

    /** The value {@code "completion_price"}. */
    public static final ModelCatalogSort COMPLETION_PRICE =
            new ModelCatalogSort("completion_price", Value.COMPLETION_PRICE);

    private static final Map<String, ModelCatalogSort> constants =
            Map.ofEntries(
                    Map.entry("model", MODEL),
                    Map.entry("context_length", CONTEXT_LENGTH),
                    Map.entry("prompt_price", PROMPT_PRICE),
                    Map.entry("completion_price", COMPLETION_PRICE));

    private final String value;
    private final Value variant;

    private ModelCatalogSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ModelCatalogSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ModelCatalogSort of(String value) {
        ModelCatalogSort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ModelCatalogSort(value, Value._UNKNOWN);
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
                    "unknown ModelCatalogSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ModelCatalogSort && Objects.equals(value, ((ModelCatalogSort) o).value);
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
        /** The {@code MODEL} constant. */
        MODEL,
        /** The {@code CONTEXT_LENGTH} constant. */
        CONTEXT_LENGTH,
        /** The {@code PROMPT_PRICE} constant. */
        PROMPT_PRICE,
        /** The {@code COMPLETION_PRICE} constant. */
        COMPLETION_PRICE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MODEL} constant. */
        MODEL,
        /** The {@code CONTEXT_LENGTH} constant. */
        CONTEXT_LENGTH,
        /** The {@code PROMPT_PRICE} constant. */
        PROMPT_PRICE,
        /** The {@code COMPLETION_PRICE} constant. */
        COMPLETION_PRICE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
