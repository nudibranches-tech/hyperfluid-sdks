// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SessionSharedWith>))]
public readonly partial record struct SessionSharedWith(string Value) : IStringEnum<SessionSharedWith>
{
    /// <summary><c>browser</c></summary>
    public static SessionSharedWith Browser { get; } = new("browser");

    /// <summary><c>app</c></summary>
    public static SessionSharedWith App { get; } = new("app");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "browser" or "app";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>browser</c></summary>
        public const string Browser = "browser";

        /// <summary><c>app</c></summary>
        public const string App = "app";
    }

    static SessionSharedWith IStringEnum<SessionSharedWith>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SessionSharedWith(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
