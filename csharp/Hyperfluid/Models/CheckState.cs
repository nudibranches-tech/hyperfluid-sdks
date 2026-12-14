// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CheckState>))]
public readonly partial record struct CheckState(string Value) : IStringEnum<CheckState>
{
    /// <summary><c>described</c></summary>
    public static CheckState Described { get; } = new("described");

    /// <summary><c>checked</c></summary>
    public static CheckState Checked { get; } = new("checked");

    /// <summary><c>failing</c></summary>
    public static CheckState Failing { get; } = new("failing");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "described" or "checked" or "failing";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>described</c></summary>
        public const string Described = "described";

        /// <summary><c>checked</c></summary>
        public const string Checked = "checked";

        /// <summary><c>failing</c></summary>
        public const string Failing = "failing";
    }

    static CheckState IStringEnum<CheckState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CheckState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
