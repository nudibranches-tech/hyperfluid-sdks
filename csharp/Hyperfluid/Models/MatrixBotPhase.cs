// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a bot's notifier stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MatrixBotPhase>))]
public readonly partial record struct MatrixBotPhase(string Value) : IStringEnum<MatrixBotPhase>
{
    /// <summary><c>pending</c></summary>
    public static MatrixBotPhase Pending { get; } = new("pending");

    /// <summary><c>connecting</c></summary>
    public static MatrixBotPhase Connecting { get; } = new("connecting");

    /// <summary><c>connected</c></summary>
    public static MatrixBotPhase Connected { get; } = new("connected");

    /// <summary><c>needs_login</c></summary>
    public static MatrixBotPhase NeedsLogin { get; } = new("needs_login");

    /// <summary><c>degraded</c></summary>
    public static MatrixBotPhase Degraded { get; } = new("degraded");

    /// <summary><c>disabled</c></summary>
    public static MatrixBotPhase Disabled { get; } = new("disabled");

    /// <summary><c>unknown</c></summary>
    public static MatrixBotPhase Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "pending" or "connecting" or "connected" or "needs_login" or "degraded" or "disabled" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>connecting</c></summary>
        public const string Connecting = "connecting";

        /// <summary><c>connected</c></summary>
        public const string Connected = "connected";

        /// <summary><c>needs_login</c></summary>
        public const string NeedsLogin = "needs_login";

        /// <summary><c>degraded</c></summary>
        public const string Degraded = "degraded";

        /// <summary><c>disabled</c></summary>
        public const string Disabled = "disabled";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static MatrixBotPhase IStringEnum<MatrixBotPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MatrixBotPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
