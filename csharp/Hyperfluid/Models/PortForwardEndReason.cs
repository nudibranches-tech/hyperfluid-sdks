// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a port-forward session ended.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PortForwardEndReason>))]
public readonly partial record struct PortForwardEndReason(string Value) : IStringEnum<PortForwardEndReason>
{
    /// <summary><c>client</c></summary>
    public static PortForwardEndReason Client { get; } = new("client");

    /// <summary><c>upstream</c></summary>
    public static PortForwardEndReason Upstream { get; } = new("upstream");

    /// <summary><c>token_expired</c></summary>
    public static PortForwardEndReason TokenExpired { get; } = new("token_expired");

    /// <summary><c>access_revoked</c></summary>
    public static PortForwardEndReason AccessRevoked { get; } = new("access_revoked");

    /// <summary><c>quarantined</c></summary>
    public static PortForwardEndReason Quarantined { get; } = new("quarantined");

    /// <summary><c>target_gone</c></summary>
    public static PortForwardEndReason TargetGone { get; } = new("target_gone");

    /// <summary><c>idle</c></summary>
    public static PortForwardEndReason Idle { get; } = new("idle");

    /// <summary><c>max_duration</c></summary>
    public static PortForwardEndReason MaxDuration { get; } = new("max_duration");

    /// <summary><c>shutdown</c></summary>
    public static PortForwardEndReason Shutdown { get; } = new("shutdown");

    /// <summary><c>dial_failed</c></summary>
    public static PortForwardEndReason DialFailed { get; } = new("dial_failed");

    /// <summary><c>lost</c></summary>
    public static PortForwardEndReason Lost { get; } = new("lost");

    /// <summary><c>error</c></summary>
    public static PortForwardEndReason Error { get; } = new("error");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "client"
                or "upstream"
                or "token_expired"
                or "access_revoked"
                or "quarantined"
                or "target_gone"
                or "idle"
                or "max_duration"
                or "shutdown"
                or "dial_failed"
                or "lost"
                or "error";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>client</c></summary>
        public const string Client = "client";

        /// <summary><c>upstream</c></summary>
        public const string Upstream = "upstream";

        /// <summary><c>token_expired</c></summary>
        public const string TokenExpired = "token_expired";

        /// <summary><c>access_revoked</c></summary>
        public const string AccessRevoked = "access_revoked";

        /// <summary><c>quarantined</c></summary>
        public const string Quarantined = "quarantined";

        /// <summary><c>target_gone</c></summary>
        public const string TargetGone = "target_gone";

        /// <summary><c>idle</c></summary>
        public const string Idle = "idle";

        /// <summary><c>max_duration</c></summary>
        public const string MaxDuration = "max_duration";

        /// <summary><c>shutdown</c></summary>
        public const string Shutdown = "shutdown";

        /// <summary><c>dial_failed</c></summary>
        public const string DialFailed = "dial_failed";

        /// <summary><c>lost</c></summary>
        public const string Lost = "lost";

        /// <summary><c>error</c></summary>
        public const string Error = "error";
    }

    static PortForwardEndReason IStringEnum<PortForwardEndReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PortForwardEndReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
