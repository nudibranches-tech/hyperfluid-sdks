// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScopeKind>))]
public readonly partial record struct ScopeKind(string Value) : IStringEnum<ScopeKind>
{
    /// <summary><c>organization</c></summary>
    public static ScopeKind Organization { get; } = new("organization");

    /// <summary><c>environments</c></summary>
    public static ScopeKind Environments { get; } = new("environments");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "organization" or "environments";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";

        /// <summary><c>environments</c></summary>
        public const string Environments = "environments";
    }

    static ScopeKind IStringEnum<ScopeKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScopeKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
