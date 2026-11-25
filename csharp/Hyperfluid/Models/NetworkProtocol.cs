// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NetworkProtocol>))]
public readonly partial record struct NetworkProtocol(string Value) : IStringEnum<NetworkProtocol>
{
    /// <summary><c>TCP</c></summary>
    public static NetworkProtocol Tcp { get; } = new("TCP");

    /// <summary><c>UDP</c></summary>
    public static NetworkProtocol Udp { get; } = new("UDP");

    /// <summary><c>SCTP</c></summary>
    public static NetworkProtocol Sctp { get; } = new("SCTP");

    /// <summary><c>ICMP</c></summary>
    public static NetworkProtocol Icmp { get; } = new("ICMP");

    /// <summary><c>OTHER</c></summary>
    public static NetworkProtocol Other { get; } = new("OTHER");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "TCP" or "UDP" or "SCTP" or "ICMP" or "OTHER";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>TCP</c></summary>
        public const string Tcp = "TCP";

        /// <summary><c>UDP</c></summary>
        public const string Udp = "UDP";

        /// <summary><c>SCTP</c></summary>
        public const string Sctp = "SCTP";

        /// <summary><c>ICMP</c></summary>
        public const string Icmp = "ICMP";

        /// <summary><c>OTHER</c></summary>
        public const string Other = "OTHER";
    }

    static NetworkProtocol IStringEnum<NetworkProtocol>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NetworkProtocol(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
