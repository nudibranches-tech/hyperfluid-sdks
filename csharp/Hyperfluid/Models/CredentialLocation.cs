// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a credential a detail row describes actually lives — the three forms
/// <c>hf_lib_domain_pipeline::models::api_key::ApiKey</c> can take in the document.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CredentialLocation>))]
public readonly partial record struct CredentialLocation(string Value) : IStringEnum<CredentialLocation>
{
    /// <summary><c>secret</c></summary>
    public static CredentialLocation Secret { get; } = new("secret");

    /// <summary><c>env</c></summary>
    public static CredentialLocation Env { get; } = new("env");

    /// <summary><c>literal</c></summary>
    public static CredentialLocation Literal { get; } = new("literal");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "secret" or "env" or "literal";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>secret</c></summary>
        public const string Secret = "secret";

        /// <summary><c>env</c></summary>
        public const string Env = "env";

        /// <summary><c>literal</c></summary>
        public const string Literal = "literal";
    }

    static CredentialLocation IStringEnum<CredentialLocation>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CredentialLocation(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
