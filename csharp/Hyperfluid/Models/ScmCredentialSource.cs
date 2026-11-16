// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScmCredentialSource>))]
public readonly partial record struct ScmCredentialSource(string Value) : IStringEnum<ScmCredentialSource>
{
    /// <summary><c>secret</c></summary>
    public static ScmCredentialSource Secret { get; } = new("secret");

    /// <summary><c>minted</c></summary>
    public static ScmCredentialSource Minted { get; } = new("minted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "secret" or "minted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>secret</c></summary>
        public const string Secret = "secret";

        /// <summary><c>minted</c></summary>
        public const string Minted = "minted";
    }

    static ScmCredentialSource IStringEnum<ScmCredentialSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScmCredentialSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
