// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which side of the threshold is the bad side.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Comparator>))]
public readonly partial record struct Comparator(string Value) : IStringEnum<Comparator>
{
    /// <summary><c>gt</c></summary>
    public static Comparator Gt { get; } = new("gt");

    /// <summary><c>lt</c></summary>
    public static Comparator Lt { get; } = new("lt");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "gt" or "lt";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>gt</c></summary>
        public const string Gt = "gt";

        /// <summary><c>lt</c></summary>
        public const string Lt = "lt";
    }

    static Comparator IStringEnum<Comparator>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Comparator(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
