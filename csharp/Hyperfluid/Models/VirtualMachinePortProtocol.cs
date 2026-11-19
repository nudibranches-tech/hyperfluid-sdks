// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// L4 protocol of a VM port, mapping 1:1 to <c>ServicePort.protocol</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualMachinePortProtocol>))]
public readonly partial record struct VirtualMachinePortProtocol(string Value) : IStringEnum<VirtualMachinePortProtocol>
{
    /// <summary><c>TCP</c></summary>
    public static VirtualMachinePortProtocol Tcp { get; } = new("TCP");

    /// <summary><c>UDP</c></summary>
    public static VirtualMachinePortProtocol Udp { get; } = new("UDP");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "TCP" or "UDP";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>TCP</c></summary>
        public const string Tcp = "TCP";

        /// <summary><c>UDP</c></summary>
        public const string Udp = "UDP";
    }

    static VirtualMachinePortProtocol IStringEnum<VirtualMachinePortProtocol>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualMachinePortProtocol(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
