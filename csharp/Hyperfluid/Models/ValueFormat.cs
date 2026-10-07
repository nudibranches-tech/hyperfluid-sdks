// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a numeric cell is displayed (issue #2959).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ValueFormat>))]
public readonly partial record struct ValueFormat(string Value) : IStringEnum<ValueFormat>
{
    /// <summary><c>number</c></summary>
    public static ValueFormat Number { get; } = new("number");

    /// <summary><c>currency</c></summary>
    public static ValueFormat Currency { get; } = new("currency");

    /// <summary><c>percent</c></summary>
    public static ValueFormat Percent { get; } = new("percent");

    /// <summary><c>duration</c></summary>
    public static ValueFormat Duration { get; } = new("duration");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "number" or "currency" or "percent" or "duration";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>number</c></summary>
        public const string Number = "number";

        /// <summary><c>currency</c></summary>
        public const string Currency = "currency";

        /// <summary><c>percent</c></summary>
        public const string Percent = "percent";

        /// <summary><c>duration</c></summary>
        public const string Duration = "duration";
    }

    static ValueFormat IStringEnum<ValueFormat>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ValueFormat(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
