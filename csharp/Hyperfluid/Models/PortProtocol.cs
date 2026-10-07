// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// L4 protocol of a <c>ContainerApp</c> port, mapping 1:1 to <c>ServicePort.protocol</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PortProtocol>))]
public readonly partial record struct PortProtocol(string Value) : IStringEnum<PortProtocol>
{
    /// <summary><c>TCP</c></summary>
    public static PortProtocol Tcp { get; } = new("TCP");

    /// <summary><c>UDP</c></summary>
    public static PortProtocol Udp { get; } = new("UDP");

    /// <summary><c>SCTP</c></summary>
    public static PortProtocol Sctp { get; } = new("SCTP");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "TCP" or "UDP" or "SCTP";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>TCP</c></summary>
        public const string Tcp = "TCP";

        /// <summary><c>UDP</c></summary>
        public const string Udp = "UDP";

        /// <summary><c>SCTP</c></summary>
        public const string Sctp = "SCTP";
    }

    static PortProtocol IStringEnum<PortProtocol>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PortProtocol(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
