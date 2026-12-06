// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a pipeline relates to the platform's off-peak windows (ADR-0084 D17).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<OffPeakMode>))]
public readonly partial record struct OffPeakMode(string Value) : IStringEnum<OffPeakMode>
{
    /// <summary><c>only</c></summary>
    public static OffPeakMode Only { get; } = new("only");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "only";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>only</c></summary>
        public const string Only = "only";
    }

    static OffPeakMode IStringEnum<OffPeakMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator OffPeakMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
