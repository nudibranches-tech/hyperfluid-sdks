// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The inference providers a model can come from, as the dev workstation and every other
/// surface that picks a model (a Yggdrasil catalog, ADR-0060 D11) name them on the wire.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InferenceProvider>))]
public readonly partial record struct InferenceProvider(string Value) : IStringEnum<InferenceProvider>
{
    /// <summary><c>sapience</c></summary>
    public static InferenceProvider Sapience { get; } = new("sapience");

    /// <summary><c>openrouter</c></summary>
    public static InferenceProvider Openrouter { get; } = new("openrouter");

    /// <summary><c>claude</c></summary>
    public static InferenceProvider Claude { get; } = new("claude");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "sapience" or "openrouter" or "claude";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>sapience</c></summary>
        public const string Sapience = "sapience";

        /// <summary><c>openrouter</c></summary>
        public const string Openrouter = "openrouter";

        /// <summary><c>claude</c></summary>
        public const string Claude = "claude";
    }

    static InferenceProvider IStringEnum<InferenceProvider>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InferenceProvider(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
