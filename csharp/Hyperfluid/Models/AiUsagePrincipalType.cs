// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Principal kinds the gateway attributes usage to.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AiUsagePrincipalType>))]
public readonly partial record struct AiUsagePrincipalType(string Value) : IStringEnum<AiUsagePrincipalType>
{
    /// <summary><c>api_key</c></summary>
    public static AiUsagePrincipalType ApiKey { get; } = new("api_key");

    /// <summary><c>service_account</c></summary>
    public static AiUsagePrincipalType ServiceAccount { get; } = new("service_account");

    /// <summary><c>user</c></summary>
    public static AiUsagePrincipalType User { get; } = new("user");

    /// <summary><c>peer</c></summary>
    public static AiUsagePrincipalType Peer { get; } = new("peer");

    /// <summary><c>unknown</c></summary>
    public static AiUsagePrincipalType Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "api_key" or "service_account" or "user" or "peer" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>api_key</c></summary>
        public const string ApiKey = "api_key";

        /// <summary><c>service_account</c></summary>
        public const string ServiceAccount = "service_account";

        /// <summary><c>user</c></summary>
        public const string User = "user";

        /// <summary><c>peer</c></summary>
        public const string Peer = "peer";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static AiUsagePrincipalType IStringEnum<AiUsagePrincipalType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AiUsagePrincipalType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
