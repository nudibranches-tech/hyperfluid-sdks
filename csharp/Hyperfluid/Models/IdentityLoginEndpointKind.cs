// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<IdentityLoginEndpointKind>))]
public readonly partial record struct IdentityLoginEndpointKind(string Value) : IStringEnum<IdentityLoginEndpointKind>
{
    /// <summary><c>internal</c></summary>
    public static IdentityLoginEndpointKind Internal { get; } = new("internal");

    /// <summary><c>internet</c></summary>
    public static IdentityLoginEndpointKind Internet { get; } = new("internet");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "internal" or "internet";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>internal</c></summary>
        public const string Internal = "internal";

        /// <summary><c>internet</c></summary>
        public const string Internet = "internet";
    }

    static IdentityLoginEndpointKind IStringEnum<IdentityLoginEndpointKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator IdentityLoginEndpointKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
