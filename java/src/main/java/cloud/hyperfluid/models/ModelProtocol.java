// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The wire protocol a serving actually speaks.
 *
 * <p>The platform's whole inference surface — the LLM gateway's OpenAI routes, the console
 * playground, agents and workstations — talks OpenAI. A model that only speaks KServe's native v2
 * predict protocol (Triton, most notably) is a running, GPU-holding serving that none of that can
 * call, and before this type existed nothing in the catalog said so: the model was listed as <code>
 * Ready</code>, offered in every picker, and every call to it failed somewhere downstream.
 *
 * <p>[<code>Default</code>] is [<code>ModelProtocol::OpenAi</code>] on purpose. The vast majority
 * of servings are OpenAI-capable, and the absence of Triton evidence must not black-hole a working
 * model — a wrong <code>Unknown</code> would refuse traffic that works today, which is strictly
 * worse than a wrong <code>OpenAi</code> that fails the same way it does now.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ModelProtocol implements ToQueryParam {
    /** The value {@code "openai"}. */
    public static final ModelProtocol OPENAI = new ModelProtocol("openai", Value.OPENAI);

    /** The value {@code "kserve-v2"}. */
    public static final ModelProtocol KSERVE_V2 = new ModelProtocol("kserve-v2", Value.KSERVE_V2);

    /** The value {@code "unknown"}. */
    public static final ModelProtocol UNKNOWN = new ModelProtocol("unknown", Value.UNKNOWN);

    private static final Map<String, ModelProtocol> constants =
            Map.ofEntries(
                    Map.entry("openai", OPENAI),
                    Map.entry("kserve-v2", KSERVE_V2),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private ModelProtocol(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ModelProtocol holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ModelProtocol of(String value) {
        ModelProtocol constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ModelProtocol(value, Value._UNKNOWN);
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
                    "unknown ModelProtocol: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ModelProtocol && Objects.equals(value, ((ModelProtocol) o).value);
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
        /** The {@code OPENAI} constant. */
        OPENAI,
        /** The {@code KSERVE_V2} constant. */
        KSERVE_V2,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OPENAI} constant. */
        OPENAI,
        /** The {@code KSERVE_V2} constant. */
        KSERVE_V2,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
