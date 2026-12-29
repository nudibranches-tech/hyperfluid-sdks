// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpServerState>))]
public readonly partial record struct McpServerState(string Value) : IStringEnum<McpServerState>
{
    /// <summary><c>ready</c></summary>
    public static McpServerState Ready { get; } = new("ready");

    /// <summary><c>suspended</c></summary>
    public static McpServerState Suspended { get; } = new("suspended");

    /// <summary><c>credential_missing</c></summary>
    public static McpServerState CredentialMissing { get; } = new("credential_missing");

    /// <summary><c>address_changed</c></summary>
    public static McpServerState AddressChanged { get; } = new("address_changed");

    /// <summary><c>no_tool_enabled</c></summary>
    public static McpServerState NoToolEnabled { get; } = new("no_tool_enabled");

    /// <summary><c>platform_not_ready</c></summary>
    public static McpServerState PlatformNotReady { get; } = new("platform_not_ready");

    /// <summary><c>no_longer_offered</c></summary>
    public static McpServerState NoLongerOffered { get; } = new("no_longer_offered");

    /// <summary><c>pending</c></summary>
    public static McpServerState Pending { get; } = new("pending");

    /// <summary><c>deleting</c></summary>
    public static McpServerState Deleting { get; } = new("deleting");

    /// <summary><c>invalid</c></summary>
    public static McpServerState Invalid { get; } = new("invalid");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "ready"
                or "suspended"
                or "credential_missing"
                or "address_changed"
                or "no_tool_enabled"
                or "platform_not_ready"
                or "no_longer_offered"
                or "pending"
                or "deleting"
                or "invalid";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";

        /// <summary><c>credential_missing</c></summary>
        public const string CredentialMissing = "credential_missing";

        /// <summary><c>address_changed</c></summary>
        public const string AddressChanged = "address_changed";

        /// <summary><c>no_tool_enabled</c></summary>
        public const string NoToolEnabled = "no_tool_enabled";

        /// <summary><c>platform_not_ready</c></summary>
        public const string PlatformNotReady = "platform_not_ready";

        /// <summary><c>no_longer_offered</c></summary>
        public const string NoLongerOffered = "no_longer_offered";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>deleting</c></summary>
        public const string Deleting = "deleting";

        /// <summary><c>invalid</c></summary>
        public const string Invalid = "invalid";
    }

    static McpServerState IStringEnum<McpServerState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpServerState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
