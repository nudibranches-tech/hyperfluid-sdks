// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// vLLM runner for a decision serving.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DecisionRunner>))]
public readonly partial record struct DecisionRunner(string Value) : IStringEnum<DecisionRunner>
{
    /// <summary><c>generate</c></summary>
    public static DecisionRunner Generate { get; } = new("generate");

    /// <summary><c>pooling</c></summary>
    public static DecisionRunner Pooling { get; } = new("pooling");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "generate" or "pooling";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>generate</c></summary>
        public const string Generate = "generate";

        /// <summary><c>pooling</c></summary>
        public const string Pooling = "pooling";
    }

    static DecisionRunner IStringEnum<DecisionRunner>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DecisionRunner(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
