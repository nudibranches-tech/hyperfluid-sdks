// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>key_algorithm</c> of the mint body: the algorithm of the key the client
/// generated (WebCrypto, non-extractable).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BluewarpKeyAlgorithm>))]
public readonly partial record struct BluewarpKeyAlgorithm(string Value) : IStringEnum<BluewarpKeyAlgorithm>
{
    /// <summary><c>Ed25519</c></summary>
    public static BluewarpKeyAlgorithm Ed25519 { get; } = new("Ed25519");

    /// <summary><c>ES256</c></summary>
    public static BluewarpKeyAlgorithm Es256 { get; } = new("ES256");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Ed25519" or "ES256";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Ed25519</c></summary>
        public const string Ed25519 = "Ed25519";

        /// <summary><c>ES256</c></summary>
        public const string Es256 = "ES256";
    }

    static BluewarpKeyAlgorithm IStringEnum<BluewarpKeyAlgorithm>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BluewarpKeyAlgorithm(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
