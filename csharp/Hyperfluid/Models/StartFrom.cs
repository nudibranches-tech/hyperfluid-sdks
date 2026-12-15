// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<StartFrom>))]
public readonly partial record struct StartFrom(string Value) : IStringEnum<StartFrom>
{
    /// <summary><c>current</c></summary>
    public static StartFrom Current { get; } = new("current");

    /// <summary><c>assist</c></summary>
    public static StartFrom Assist { get; } = new("assist");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "current" or "assist";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>current</c></summary>
        public const string Current = "current";

        /// <summary><c>assist</c></summary>
        public const string Assist = "assist";
    }

    static StartFrom IStringEnum<StartFrom>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator StartFrom(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
