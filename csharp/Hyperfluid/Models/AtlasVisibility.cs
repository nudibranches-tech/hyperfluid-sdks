// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AtlasVisibility>))]
public readonly partial record struct AtlasVisibility(string Value) : IStringEnum<AtlasVisibility>
{
    /// <summary><c>private</c></summary>
    public static AtlasVisibility Private { get; } = new("private");

    /// <summary><c>organization</c></summary>
    public static AtlasVisibility Organization { get; } = new("organization");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "private" or "organization";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>private</c></summary>
        public const string Private = "private";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";
    }

    static AtlasVisibility IStringEnum<AtlasVisibility>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AtlasVisibility(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
