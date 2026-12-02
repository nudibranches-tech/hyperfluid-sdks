// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What an inference-key secret holds. The key proxy picks the upstream header from it (<code>
 * x-api-key</code> for an Anthropic API key, <code>Authorization:
 * Bearer</code> plus the OAuth beta header for a Claude subscription token, bearer for OpenRouter),
 * so the kind is declared, never sniffed from the value.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class HelmConversionInferenceKeyKind implements ToQueryParam {
    /** The value {@code "anthropicApiKey"}. */
    public static final HelmConversionInferenceKeyKind ANTHROPIC_API_KEY =
            new HelmConversionInferenceKeyKind("anthropicApiKey", Value.ANTHROPIC_API_KEY);

    /** The value {@code "claudeOauthToken"}. */
    public static final HelmConversionInferenceKeyKind CLAUDE_OAUTH_TOKEN =
            new HelmConversionInferenceKeyKind("claudeOauthToken", Value.CLAUDE_OAUTH_TOKEN);

    /** The value {@code "openRouterKey"}. */
    public static final HelmConversionInferenceKeyKind OPEN_ROUTER_KEY =
            new HelmConversionInferenceKeyKind("openRouterKey", Value.OPEN_ROUTER_KEY);

    private static final Map<String, HelmConversionInferenceKeyKind> constants =
            Map.ofEntries(
                    Map.entry("anthropicApiKey", ANTHROPIC_API_KEY),
                    Map.entry("claudeOauthToken", CLAUDE_OAUTH_TOKEN),
                    Map.entry("openRouterKey", OPEN_ROUTER_KEY));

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
        /** The {@code ANTHROPIC_API_KEY} constant. */
        ANTHROPIC_API_KEY,
        /** The {@code CLAUDE_OAUTH_TOKEN} constant. */
        CLAUDE_OAUTH_TOKEN,
        /** The {@code OPEN_ROUTER_KEY} constant. */
        OPEN_ROUTER_KEY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ANTHROPIC_API_KEY} constant. */
        ANTHROPIC_API_KEY,
        /** The {@code CLAUDE_OAUTH_TOKEN} constant. */
        CLAUDE_OAUTH_TOKEN,
        /** The {@code OPEN_ROUTER_KEY} constant. */
        OPEN_ROUTER_KEY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
