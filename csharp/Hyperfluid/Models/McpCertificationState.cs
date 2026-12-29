// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpCertificationState>))]
public readonly partial record struct McpCertificationState(string Value) : IStringEnum<McpCertificationState>
{
    /// <summary><c>valid</c></summary>
    public static McpCertificationState Valid { get; } = new("valid");

    /// <summary><c>ends_soon</c></summary>
    public static McpCertificationState EndsSoon { get; } = new("ends_soon");

    /// <summary><c>expired</c></summary>
    public static McpCertificationState Expired { get; } = new("expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "valid" or "ends_soon" or "expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>valid</c></summary>
        public const string Valid = "valid";

        /// <summary><c>ends_soon</c></summary>
        public const string EndsSoon = "ends_soon";

        /// <summary><c>expired</c></summary>
        public const string Expired = "expired";
    }

    static McpCertificationState IStringEnum<McpCertificationState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpCertificationState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
