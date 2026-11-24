// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Confidence>))]
public readonly partial record struct Confidence(string Value) : IStringEnum<Confidence>
{
    /// <summary><c>low</c></summary>
    public static Confidence Low { get; } = new("low");

    /// <summary><c>medium</c></summary>
    public static Confidence Medium { get; } = new("medium");

    /// <summary><c>high</c></summary>
    public static Confidence High { get; } = new("high");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "low" or "medium" or "high";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>low</c></summary>
        public const string Low = "low";

        /// <summary><c>medium</c></summary>
        public const string Medium = "medium";

        /// <summary><c>high</c></summary>
        public const string High = "high";
    }

    static Confidence IStringEnum<Confidence>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Confidence(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
