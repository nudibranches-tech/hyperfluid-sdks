// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who created a secret, as a list filter. Separates the credentials the
/// operator provisions for platform services (DBaaS users, Ceph keys, KV cache,
/// mail accounts) from the ones people add, which <c>secret_type</c> cannot: both
/// are <c>plaintext</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecretOrigin>))]
public readonly partial record struct SecretOrigin(string Value) : IStringEnum<SecretOrigin>
{
    /// <summary><c>user</c></summary>
    public static SecretOrigin User { get; } = new("user");

    /// <summary><c>platform</c></summary>
    public static SecretOrigin Platform { get; } = new("platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "user" or "platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>user</c></summary>
        public const string User = "user";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";
    }

    static SecretOrigin IStringEnum<SecretOrigin>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecretOrigin(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
