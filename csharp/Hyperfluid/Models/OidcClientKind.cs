// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// OIDC client kind for a container app's auth integration.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<OidcClientKind>))]
public readonly partial record struct OidcClientKind(string Value) : IStringEnum<OidcClientKind>
{
    /// <summary><c>Confidential</c></summary>
    public static OidcClientKind Confidential { get; } = new("Confidential");

    /// <summary><c>Public</c></summary>
    public static OidcClientKind Public { get; } = new("Public");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Confidential" or "Public";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Confidential</c></summary>
        public const string Confidential = "Confidential";

        /// <summary><c>Public</c></summary>
        public const string Public = "Public";
    }

    static OidcClientKind IStringEnum<OidcClientKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator OidcClientKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
