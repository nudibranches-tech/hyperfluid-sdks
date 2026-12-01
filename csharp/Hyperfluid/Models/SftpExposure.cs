// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where an organization's SFTP front is reachable from.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SftpExposure>))]
public readonly partial record struct SftpExposure(string Value) : IStringEnum<SftpExposure>
{
    /// <summary><c>none</c></summary>
    public static SftpExposure None { get; } = new("none");

    /// <summary><c>tcp_route</c></summary>
    public static SftpExposure TcpRoute { get; } = new("tcp_route");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "tcp_route";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>tcp_route</c></summary>
        public const string TcpRoute = "tcp_route";
    }

    static SftpExposure IStringEnum<SftpExposure>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SftpExposure(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
