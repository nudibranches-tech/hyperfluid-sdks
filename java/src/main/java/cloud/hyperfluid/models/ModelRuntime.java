// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Runtime engine for serving the model.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ModelRuntime implements ToQueryParam {
    /** The value {@code "vllm"}. */
    public static final ModelRuntime VLLM = new ModelRuntime("vllm", Value.VLLM);

    /** The value {@code "tgi"}. */
    public static final ModelRuntime TGI = new ModelRuntime("tgi", Value.TGI);

    /** The value {@code "external"}. */
    public static final ModelRuntime EXTERNAL = new ModelRuntime("external", Value.EXTERNAL);

    /** The value {@code "encoder"}. */
    public static final ModelRuntime ENCODER = new ModelRuntime("encoder", Value.ENCODER);

    private static final Map<String, ModelRuntime> constants =
            Map.ofEntries(
                    Map.entry("vllm", VLLM),
                    Map.entry("tgi", TGI),
                    Map.entry("external", EXTERNAL),
                    Map.entry("encoder", ENCODER));

    private final String value;
    private final Value variant;

    private ModelRuntime(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ModelRuntime holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ModelRuntime of(String value) {
        ModelRuntime constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ModelRuntime(value, Value._UNKNOWN);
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
                    "unknown ModelRuntime: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ModelRuntime && Objects.equals(value, ((ModelRuntime) o).value);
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
        /** The {@code VLLM} constant. */
        VLLM,
        /** The {@code TGI} constant. */
        TGI,
        /** The {@code EXTERNAL} constant. */
        EXTERNAL,
        /** The {@code ENCODER} constant. */
        ENCODER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VLLM} constant. */
        VLLM,
        /** The {@code TGI} constant. */
        TGI,
        /** The {@code EXTERNAL} constant. */
        EXTERNAL,
        /** The {@code ENCODER} constant. */
        ENCODER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
