// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a database cannot offer the feature now.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<IdentityLoginUnavailableReason>))]
public readonly partial record struct IdentityLoginUnavailableReason(string Value)
    : IStringEnum<IdentityLoginUnavailableReason>
{
    /// <summary><c>unsupported_version</c></summary>
    public static IdentityLoginUnavailableReason UnsupportedVersion { get; } = new("unsupported_version");

    /// <summary><c>unsupported_engine</c></summary>
    public static IdentityLoginUnavailableReason UnsupportedEngine { get; } = new("unsupported_engine");

    /// <summary><c>kill_switch_off</c></summary>
    public static IdentityLoginUnavailableReason KillSwitchOff { get; } = new("kill_switch_off");

    /// <summary><c>rule_forbids</c></summary>
    public static IdentityLoginUnavailableReason RuleForbids { get; } = new("rule_forbids");

    /// <summary><c>role_conflict</c></summary>
    public static IdentityLoginUnavailableReason RoleConflict { get; } = new("role_conflict");

    /// <summary><c>preflight_failed</c></summary>
    public static IdentityLoginUnavailableReason PreflightFailed { get; } = new("preflight_failed");

    /// <summary><c>client_id_taken</c></summary>
    public static IdentityLoginUnavailableReason ClientIdTaken { get; } = new("client_id_taken");

    /// <summary><c>unsupported_database_name</c></summary>
    public static IdentityLoginUnavailableReason UnsupportedDatabaseName { get; } = new("unsupported_database_name");

    /// <summary><c>scope_not_ready</c></summary>
    public static IdentityLoginUnavailableReason ScopeNotReady { get; } = new("scope_not_ready");

    /// <summary><c>setting_not_applied</c></summary>
    public static IdentityLoginUnavailableReason SettingNotApplied { get; } = new("setting_not_applied");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "unsupported_version"
                or "unsupported_engine"
                or "kill_switch_off"
                or "rule_forbids"
                or "role_conflict"
                or "preflight_failed"
                or "client_id_taken"
                or "unsupported_database_name"
                or "scope_not_ready"
                or "setting_not_applied";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>unsupported_version</c></summary>
        public const string UnsupportedVersion = "unsupported_version";

        /// <summary><c>unsupported_engine</c></summary>
        public const string UnsupportedEngine = "unsupported_engine";

        /// <summary><c>kill_switch_off</c></summary>
        public const string KillSwitchOff = "kill_switch_off";

        /// <summary><c>rule_forbids</c></summary>
        public const string RuleForbids = "rule_forbids";

        /// <summary><c>role_conflict</c></summary>
        public const string RoleConflict = "role_conflict";

        /// <summary><c>preflight_failed</c></summary>
        public const string PreflightFailed = "preflight_failed";

        /// <summary><c>client_id_taken</c></summary>
        public const string ClientIdTaken = "client_id_taken";

        /// <summary><c>unsupported_database_name</c></summary>
        public const string UnsupportedDatabaseName = "unsupported_database_name";

        /// <summary><c>scope_not_ready</c></summary>
        public const string ScopeNotReady = "scope_not_ready";

        /// <summary><c>setting_not_applied</c></summary>
        public const string SettingNotApplied = "setting_not_applied";
    }

    static IdentityLoginUnavailableReason IStringEnum<IdentityLoginUnavailableReason>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator IdentityLoginUnavailableReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
