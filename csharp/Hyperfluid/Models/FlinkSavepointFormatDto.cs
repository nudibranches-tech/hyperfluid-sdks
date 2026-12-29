// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>canonical</c> is portable across Flink versions, <c>native</c> is faster and version-bound.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FlinkSavepointFormatDto>))]
public readonly partial record struct FlinkSavepointFormatDto(string Value) : IStringEnum<FlinkSavepointFormatDto>
{
    /// <summary><c>canonical</c></summary>
    public static FlinkSavepointFormatDto Canonical { get; } = new("canonical");

    /// <summary><c>native</c></summary>
    public static FlinkSavepointFormatDto Native { get; } = new("native");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "canonical" or "native";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>canonical</c></summary>
        public const string Canonical = "canonical";

        /// <summary><c>native</c></summary>
        public const string Native = "native";
    }

    static FlinkSavepointFormatDto IStringEnum<FlinkSavepointFormatDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FlinkSavepointFormatDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
