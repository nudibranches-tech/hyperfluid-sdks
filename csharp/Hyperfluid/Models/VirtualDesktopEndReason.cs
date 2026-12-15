// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a virtual desktop session ended.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualDesktopEndReason>))]
public readonly partial record struct VirtualDesktopEndReason(string Value) : IStringEnum<VirtualDesktopEndReason>
{
    /// <summary><c>gateway_ended</c></summary>
    public static VirtualDesktopEndReason GatewayEnded { get; } = new("gateway_ended");

    /// <summary><c>gateway_lost</c></summary>
    public static VirtualDesktopEndReason GatewayLost { get; } = new("gateway_lost");

    /// <summary><c>never_started</c></summary>
    public static VirtualDesktopEndReason NeverStarted { get; } = new("never_started");

    /// <summary><c>concurrent_start</c></summary>
    public static VirtualDesktopEndReason ConcurrentStart { get; } = new("concurrent_start");

    /// <summary><c>revoked</c></summary>
    public static VirtualDesktopEndReason Revoked { get; } = new("revoked");

    /// <summary><c>host_ended</c></summary>
    public static VirtualDesktopEndReason HostEnded { get; } = new("host_ended");

    /// <summary><c>host_lost</c></summary>
    public static VirtualDesktopEndReason HostLost { get; } = new("host_lost");

    /// <summary><c>taken_over</c></summary>
    public static VirtualDesktopEndReason TakenOver { get; } = new("taken_over");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "gateway_ended"
                or "gateway_lost"
                or "never_started"
                or "concurrent_start"
                or "revoked"
                or "host_ended"
                or "host_lost"
                or "taken_over";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>gateway_ended</c></summary>
        public const string GatewayEnded = "gateway_ended";

        /// <summary><c>gateway_lost</c></summary>
        public const string GatewayLost = "gateway_lost";

        /// <summary><c>never_started</c></summary>
        public const string NeverStarted = "never_started";

        /// <summary><c>concurrent_start</c></summary>
        public const string ConcurrentStart = "concurrent_start";

        /// <summary><c>revoked</c></summary>
        public const string Revoked = "revoked";

        /// <summary><c>host_ended</c></summary>
        public const string HostEnded = "host_ended";

        /// <summary><c>host_lost</c></summary>
        public const string HostLost = "host_lost";

        /// <summary><c>taken_over</c></summary>
        public const string TakenOver = "taken_over";
    }

    static VirtualDesktopEndReason IStringEnum<VirtualDesktopEndReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualDesktopEndReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
