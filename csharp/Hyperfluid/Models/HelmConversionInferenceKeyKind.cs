// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a run's model comes from: an OpenRouter key, sent as a bearer token
/// by the key proxy, or a model the organization serves on Hyperfluid, reached
/// through its LLM gateway with a key minted for the run. The kind is
/// declared, never sniffed from the value.
/// </summary>
/// <remarks>
/// The two Anthropic kinds served the retired <c>claudeCode</c> engine. Like it,
/// they are read and never written: settings naming one are refused, and a
/// CR or a row an earlier release stored still parses.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HelmConversionInferenceKeyKind>))]
public readonly partial record struct HelmConversionInferenceKeyKind(string Value)
    : IStringEnum<HelmConversionInferenceKeyKind>
{
    /// <summary><c>openRouterKey</c></summary>
    public static HelmConversionInferenceKeyKind OpenRouterKey { get; } = new("openRouterKey");

    /// <summary><c>hyperfluidModel</c></summary>
    public static HelmConversionInferenceKeyKind HyperfluidModel { get; } = new("hyperfluidModel");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "openRouterKey" or "hyperfluidModel";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>openRouterKey</c></summary>
        public const string OpenRouterKey = "openRouterKey";

        /// <summary><c>hyperfluidModel</c></summary>
        public const string HyperfluidModel = "hyperfluidModel";
    }

    static HelmConversionInferenceKeyKind IStringEnum<HelmConversionInferenceKeyKind>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HelmConversionInferenceKeyKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
