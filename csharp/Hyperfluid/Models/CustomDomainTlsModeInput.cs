// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CustomDomainTlsModeInput>))]
public readonly partial record struct CustomDomainTlsModeInput(string Value) : IStringEnum<CustomDomainTlsModeInput>
{
    /// <summary><c>acme</c></summary>
    public static CustomDomainTlsModeInput Acme { get; } = new("acme");

    /// <summary><c>secret</c></summary>
    public static CustomDomainTlsModeInput Secret { get; } = new("secret");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "acme" or "secret";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>acme</c></summary>
        public const string Acme = "acme";

        /// <summary><c>secret</c></summary>
        public const string Secret = "secret";
    }

    static CustomDomainTlsModeInput IStringEnum<CustomDomainTlsModeInput>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CustomDomainTlsModeInput(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
