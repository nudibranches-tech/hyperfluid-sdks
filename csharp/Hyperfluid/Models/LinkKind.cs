// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LinkKind>))]
public readonly partial record struct LinkKind(string Value) : IStringEnum<LinkKind>
{
    /// <summary><c>serves</c></summary>
    public static LinkKind Serves { get; } = new("serves");

    /// <summary><c>stores_in</c></summary>
    public static LinkKind StoresIn { get; } = new("stores_in");

    /// <summary><c>uses</c></summary>
    public static LinkKind Uses { get; } = new("uses");

    /// <summary><c>provides</c></summary>
    public static LinkKind Provides { get; } = new("provides");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "serves" or "stores_in" or "uses" or "provides";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>serves</c></summary>
        public const string Serves = "serves";

        /// <summary><c>stores_in</c></summary>
        public const string StoresIn = "stores_in";

        /// <summary><c>uses</c></summary>
        public const string Uses = "uses";

        /// <summary><c>provides</c></summary>
        public const string Provides = "provides";
    }

    static LinkKind IStringEnum<LinkKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LinkKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
