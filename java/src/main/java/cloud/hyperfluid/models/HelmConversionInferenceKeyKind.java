// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a run's model comes from: an OpenRouter key, sent as a bearer token by the key proxy, or a
 * model the organization serves on Hyperfluid, reached through its LLM gateway with a key minted
 * for the run. The kind is declared, never sniffed from the value.
 *
 * <p>The two Anthropic kinds served the retired <code>claudeCode</code> engine. Like it, they are
 * read and never written: settings naming one are refused, and a CR or a row an earlier release
 * stored still parses.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class HelmConversionInferenceKeyKind implements ToQueryParam {
    /** The value {@code "openRouterKey"}. */
    public static final HelmConversionInferenceKeyKind OPEN_ROUTER_KEY =
            new HelmConversionInferenceKeyKind("openRouterKey", Value.OPEN_ROUTER_KEY);

    /** The value {@code "hyperfluidModel"}. */
    public static final HelmConversionInferenceKeyKind HYPERFLUID_MODEL =
            new HelmConversionInferenceKeyKind("hyperfluidModel", Value.HYPERFLUID_MODEL);

    private static final Map<String, HelmConversionInferenceKeyKind> constants =
            Map.ofEntries(
                    Map.entry("openRouterKey", OPEN_ROUTER_KEY),
                    Map.entry("hyperfluidModel", HYPERFLUID_MODEL));

    private final String value;
    private final Value variant;

    private HelmConversionInferenceKeyKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown HelmConversionInferenceKeyKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static HelmConversionInferenceKeyKind of(String value) {
        HelmConversionInferenceKeyKind constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new HelmConversionInferenceKeyKind(value, Value._UNKNOWN);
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
                    "unknown HelmConversionInferenceKeyKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof HelmConversionInferenceKeyKind
                && Objects.equals(value, ((HelmConversionInferenceKeyKind) o).value);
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
        /** The {@code OPEN_ROUTER_KEY} constant. */
        OPEN_ROUTER_KEY,
        /** The {@code HYPERFLUID_MODEL} constant. */
        HYPERFLUID_MODEL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OPEN_ROUTER_KEY} constant. */
        OPEN_ROUTER_KEY,
        /** The {@code HYPERFLUID_MODEL} constant. */
        HYPERFLUID_MODEL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
