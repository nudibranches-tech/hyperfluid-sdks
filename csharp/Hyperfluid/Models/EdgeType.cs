// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EdgeType>))]
public readonly partial record struct EdgeType(string Value) : IStringEnum<EdgeType>
{
    /// <summary><c>provides</c></summary>
    public static EdgeType Provides { get; } = new("provides");

    /// <summary><c>uses</c></summary>
    public static EdgeType Uses { get; } = new("uses");

    /// <summary><c>stores_in</c></summary>
    public static EdgeType StoresIn { get; } = new("stores_in");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "provides" or "uses" or "stores_in";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>provides</c></summary>
        public const string Provides = "provides";

        /// <summary><c>uses</c></summary>
        public const string Uses = "uses";

        /// <summary><c>stores_in</c></summary>
        public const string StoresIn = "stores_in";
    }

    static EdgeType IStringEnum<EdgeType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EdgeType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
