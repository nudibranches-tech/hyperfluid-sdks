// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The type of value stored in the secret.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecretType>))]
public readonly partial record struct SecretType(string Value) : IStringEnum<SecretType>
{
    /// <summary><c>plaintext</c></summary>
    public static SecretType Plaintext { get; } = new("plaintext");

    /// <summary><c>json</c></summary>
    public static SecretType Json { get; } = new("json");

    /// <summary><c>oci_registry_config</c></summary>
    public static SecretType OciRegistryConfig { get; } = new("oci_registry_config");

    /// <summary><c>scm_credential</c></summary>
    public static SecretType ScmCredential { get; } = new("scm_credential");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "plaintext" or "json" or "oci_registry_config" or "scm_credential";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>plaintext</c></summary>
        public const string Plaintext = "plaintext";

        /// <summary><c>json</c></summary>
        public const string Json = "json";

        /// <summary><c>oci_registry_config</c></summary>
        public const string OciRegistryConfig = "oci_registry_config";

        /// <summary><c>scm_credential</c></summary>
        public const string ScmCredential = "scm_credential";
    }

    static SecretType IStringEnum<SecretType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecretType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
