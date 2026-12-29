// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpCallerKind>))]
public readonly partial record struct McpCallerKind(string Value) : IStringEnum<McpCallerKind>
{
    /// <summary><c>api_key</c></summary>
    public static McpCallerKind ApiKey { get; } = new("api_key");

    /// <summary><c>service_account</c></summary>
    public static McpCallerKind ServiceAccount { get; } = new("service_account");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "api_key" or "service_account";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>api_key</c></summary>
        public const string ApiKey = "api_key";

        /// <summary><c>service_account</c></summary>
        public const string ServiceAccount = "service_account";
    }

    static McpCallerKind IStringEnum<McpCallerKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpCallerKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
