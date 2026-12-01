// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the client address reaches the zone's SFTP front, as the operator
/// published it (<c>OrgStorage.status.sftpClientAddress</c>). Source restrictions
/// are checked under <c>preserved</c> and <c>proxy_protocol</c>; under <c>untrusted</c> s0
/// refuses every login of a source-restricted account.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SftpClientAddress>))]
public readonly partial record struct SftpClientAddress(string Value) : IStringEnum<SftpClientAddress>
{
    /// <summary><c>preserved</c></summary>
    public static SftpClientAddress Preserved { get; } = new("preserved");

    /// <summary><c>proxy_protocol</c></summary>
    public static SftpClientAddress ProxyProtocol { get; } = new("proxy_protocol");

    /// <summary><c>untrusted</c></summary>
    public static SftpClientAddress Untrusted { get; } = new("untrusted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "preserved" or "proxy_protocol" or "untrusted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>preserved</c></summary>
        public const string Preserved = "preserved";

        /// <summary><c>proxy_protocol</c></summary>
        public const string ProxyProtocol = "proxy_protocol";

        /// <summary><c>untrusted</c></summary>
        public const string Untrusted = "untrusted";
    }

    static SftpClientAddress IStringEnum<SftpClientAddress>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SftpClientAddress(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
