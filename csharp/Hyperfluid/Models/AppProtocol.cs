// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// L7 protocol of a <c>ContainerApp</c> port, mapping to <c>ServicePort.appProtocol</c>
/// using the values gateways recognise.
/// </summary>
/// <remarks>
/// Only HTTP for now: the platform ingress terminates HTTP(S) and there is no
/// listener for anything else. <c>TCPRoute</c>/<c>UDPRoute</c> exposure arrives with the
/// Cilium 1.20 upgrade (#3769), which is when this enum grows.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AppProtocol>))]
public readonly partial record struct AppProtocol(string Value) : IStringEnum<AppProtocol>
{
    /// <summary><c>http</c></summary>
    public static AppProtocol Http { get; } = new("http");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "http";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>http</c></summary>
        public const string Http = "http";
    }

    static AppProtocol IStringEnum<AppProtocol>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AppProtocol(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
