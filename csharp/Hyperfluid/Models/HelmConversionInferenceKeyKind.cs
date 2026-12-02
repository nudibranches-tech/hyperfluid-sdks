// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What an inference-key secret holds. The key proxy picks the upstream
/// header from it (<c>x-api-key</c> for an Anthropic API key, <c>Authorization:
/// Bearer</c> plus the OAuth beta header for a Claude subscription token, bearer
/// for OpenRouter), so the kind is declared, never sniffed from the value.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HelmConversionInferenceKeyKind>))]
public readonly partial record struct HelmConversionInferenceKeyKind(string Value)
    : IStringEnum<HelmConversionInferenceKeyKind>
{
    /// <summary><c>anthropicApiKey</c></summary>
    public static HelmConversionInferenceKeyKind AnthropicApiKey { get; } = new("anthropicApiKey");

    /// <summary><c>claudeOauthToken</c></summary>
    public static HelmConversionInferenceKeyKind ClaudeOauthToken { get; } = new("claudeOauthToken");

    /// <summary><c>openRouterKey</c></summary>
    public static HelmConversionInferenceKeyKind OpenRouterKey { get; } = new("openRouterKey");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "anthropicApiKey" or "claudeOauthToken" or "openRouterKey";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>anthropicApiKey</c></summary>
        public const string AnthropicApiKey = "anthropicApiKey";

        /// <summary><c>claudeOauthToken</c></summary>
        public const string ClaudeOauthToken = "claudeOauthToken";

        /// <summary><c>openRouterKey</c></summary>
        public const string OpenRouterKey = "openRouterKey";
    }

    static HelmConversionInferenceKeyKind IStringEnum<HelmConversionInferenceKeyKind>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HelmConversionInferenceKeyKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
