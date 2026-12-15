// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a run failed, as a code the console translates and a plain sentence.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RunErrorCode>))]
public readonly partial record struct RunErrorCode(string Value) : IStringEnum<RunErrorCode>
{
    /// <summary><c>workstation_unavailable</c></summary>
    public static RunErrorCode WorkstationUnavailable { get; } = new("workstation_unavailable");

    /// <summary><c>no_room</c></summary>
    public static RunErrorCode NoRoom { get; } = new("no_room");

    /// <summary><c>owner_lost_access</c></summary>
    public static RunErrorCode OwnerLostAccess { get; } = new("owner_lost_access");

    /// <summary><c>turn_failed</c></summary>
    public static RunErrorCode TurnFailed { get; } = new("turn_failed");

    /// <summary><c>timeout</c></summary>
    public static RunErrorCode Timeout { get; } = new("timeout");

    /// <summary><c>no_push</c></summary>
    public static RunErrorCode NoPush { get; } = new("no_push");

    /// <summary><c>model_auth_failed</c></summary>
    public static RunErrorCode ModelAuthFailed { get; } = new("model_auth_failed");

    /// <summary><c>builder_replaced</c></summary>
    public static RunErrorCode BuilderReplaced { get; } = new("builder_replaced");

    /// <summary><c>model_provider_unsupported</c></summary>
    public static RunErrorCode ModelProviderUnsupported { get; } = new("model_provider_unsupported");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "workstation_unavailable"
                or "no_room"
                or "owner_lost_access"
                or "turn_failed"
                or "timeout"
                or "no_push"
                or "model_auth_failed"
                or "builder_replaced"
                or "model_provider_unsupported";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>workstation_unavailable</c></summary>
        public const string WorkstationUnavailable = "workstation_unavailable";

        /// <summary><c>no_room</c></summary>
        public const string NoRoom = "no_room";

        /// <summary><c>owner_lost_access</c></summary>
        public const string OwnerLostAccess = "owner_lost_access";

        /// <summary><c>turn_failed</c></summary>
        public const string TurnFailed = "turn_failed";

        /// <summary><c>timeout</c></summary>
        public const string Timeout = "timeout";

        /// <summary><c>no_push</c></summary>
        public const string NoPush = "no_push";

        /// <summary><c>model_auth_failed</c></summary>
        public const string ModelAuthFailed = "model_auth_failed";

        /// <summary><c>builder_replaced</c></summary>
        public const string BuilderReplaced = "builder_replaced";

        /// <summary><c>model_provider_unsupported</c></summary>
        public const string ModelProviderUnsupported = "model_provider_unsupported";
    }

    static RunErrorCode IStringEnum<RunErrorCode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RunErrorCode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
