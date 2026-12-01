// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The type of model being served.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ModelType implements ToQueryParam {
    /** The value {@code "generation"}. */
    public static final ModelType GENERATION = new ModelType("generation", Value.GENERATION);

    /** The value {@code "embedding"}. */
    public static final ModelType EMBEDDING = new ModelType("embedding", Value.EMBEDDING);

    /** The value {@code "ocr"}. */
    public static final ModelType OCR = new ModelType("ocr", Value.OCR);

    /** The value {@code "decision"}. */
    public static final ModelType DECISION = new ModelType("decision", Value.DECISION);

    /** The value {@code "transcription"}. */
    public static final ModelType TRANSCRIPTION =
            new ModelType("transcription", Value.TRANSCRIPTION);

    private static final Map<String, ModelType> constants =
            Map.ofEntries(
                    Map.entry("generation", GENERATION),
                    Map.entry("embedding", EMBEDDING),
                    Map.entry("ocr", OCR),
                    Map.entry("decision", DECISION),
                    Map.entry("transcription", TRANSCRIPTION));

    private final String value;
    private final Value variant;

    private ModelType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ModelType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ModelType of(String value) {
        ModelType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ModelType(value, Value._UNKNOWN);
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
                    "unknown ModelType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ModelType && Objects.equals(value, ((ModelType) o).value);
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
        /** The {@code GENERATION} constant. */
        GENERATION,
        /** The {@code EMBEDDING} constant. */
        EMBEDDING,
        /** The {@code OCR} constant. */
        OCR,
        /** The {@code DECISION} constant. */
        DECISION,
        /** The {@code TRANSCRIPTION} constant. */
        TRANSCRIPTION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GENERATION} constant. */
        GENERATION,
        /** The {@code EMBEDDING} constant. */
        EMBEDDING,
        /** The {@code OCR} constant. */
        OCR,
        /** The {@code DECISION} constant. */
        DECISION,
        /** The {@code TRANSCRIPTION} constant. */
        TRANSCRIPTION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
