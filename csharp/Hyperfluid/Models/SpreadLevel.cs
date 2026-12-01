// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How strict spread is on this platform (D12). One setting for the whole
/// platform (chart <c>placement.spread</c>); the wire form is the variant name.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SpreadLevel>))]
public readonly partial record struct SpreadLevel(string Value) : IStringEnum<SpreadLevel>
{
    /// <summary><c>BestEffort</c></summary>
    public static SpreadLevel BestEffort { get; } = new("BestEffort");

    /// <summary><c>Required</c></summary>
    public static SpreadLevel Required { get; } = new("Required");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "BestEffort" or "Required";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>BestEffort</c></summary>
        public const string BestEffort = "BestEffort";

        /// <summary><c>Required</c></summary>
        public const string Required = "Required";
    }

    static SpreadLevel IStringEnum<SpreadLevel>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SpreadLevel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
