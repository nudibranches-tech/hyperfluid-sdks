// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a [<c>PlatformUplinkEventLog</c>] records. Closed: each writer accepts
/// one subset ([<c>Self::subset</c>]) and refuses the others.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PlatformUplinkAction>))]
public readonly partial record struct PlatformUplinkAction(string Value) : IStringEnum<PlatformUplinkAction>
{
    /// <summary><c>uplink_read</c></summary>
    public static PlatformUplinkAction UplinkRead { get; } = new("uplink_read");

    /// <summary><c>created</c></summary>
    public static PlatformUplinkAction Created { get; } = new("created");

    /// <summary><c>updated</c></summary>
    public static PlatformUplinkAction Updated { get; } = new("updated");

    /// <summary><c>paused</c></summary>
    public static PlatformUplinkAction Paused { get; } = new("paused");

    /// <summary><c>resumed</c></summary>
    public static PlatformUplinkAction Resumed { get; } = new("resumed");

    /// <summary><c>deleted</c></summary>
    public static PlatformUplinkAction Deleted { get; } = new("deleted");

    /// <summary><c>key_rotation_requested</c></summary>
    public static PlatformUplinkAction KeyRotationRequested { get; } = new("key_rotation_requested");

    /// <summary><c>key_promotion_requested</c></summary>
    public static PlatformUplinkAction KeyPromotionRequested { get; } = new("key_promotion_requested");

    /// <summary><c>spec_observed</c></summary>
    public static PlatformUplinkAction SpecObserved { get; } = new("spec_observed");

    /// <summary><c>key_created</c></summary>
    public static PlatformUplinkAction KeyCreated { get; } = new("key_created");

    /// <summary><c>key_staged</c></summary>
    public static PlatformUplinkAction KeyStaged { get; } = new("key_staged");

    /// <summary><c>key_rotation_ignored_pending</c></summary>
    public static PlatformUplinkAction KeyRotationIgnoredPending { get; } = new("key_rotation_ignored_pending");

    /// <summary><c>key_promoted</c></summary>
    public static PlatformUplinkAction KeyPromoted { get; } = new("key_promoted");

    /// <summary><c>key_promotion_rolled_back</c></summary>
    public static PlatformUplinkAction KeyPromotionRolledBack { get; } = new("key_promotion_rolled_back");

    /// <summary><c>key_promotion_ignored</c></summary>
    public static PlatformUplinkAction KeyPromotionIgnored { get; } = new("key_promotion_ignored");

    /// <summary><c>key_deleted</c></summary>
    public static PlatformUplinkAction KeyDeleted { get; } = new("key_deleted");

    /// <summary><c>connected</c></summary>
    public static PlatformUplinkAction Connected { get; } = new("connected");

    /// <summary><c>disconnected</c></summary>
    public static PlatformUplinkAction Disconnected { get; } = new("disconnected");

    /// <summary><c>rejected</c></summary>
    public static PlatformUplinkAction Rejected { get; } = new("rejected");

    /// <summary><c>paired</c></summary>
    public static PlatformUplinkAction Paired { get; } = new("paired");

    /// <summary><c>classes_accepted</c></summary>
    public static PlatformUplinkAction ClassesAccepted { get; } = new("classes_accepted");

    /// <summary><c>resync_received</c></summary>
    public static PlatformUplinkAction ResyncReceived { get; } = new("resync_received");

    /// <summary><c>protocol_violation</c></summary>
    public static PlatformUplinkAction ProtocolViolation { get; } = new("protocol_violation");

    /// <summary><c>day_sent</c></summary>
    public static PlatformUplinkAction DaySent { get; } = new("day_sent");

    /// <summary><c>quotas_sent</c></summary>
    public static PlatformUplinkAction QuotasSent { get; } = new("quotas_sent");

    /// <summary><c>organizations_sent</c></summary>
    public static PlatformUplinkAction OrganizationsSent { get; } = new("organizations_sent");

    /// <summary><c>capacity_sent</c></summary>
    public static PlatformUplinkAction CapacitySent { get; } = new("capacity_sent");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "uplink_read"
                or "created"
                or "updated"
                or "paused"
                or "resumed"
                or "deleted"
                or "key_rotation_requested"
                or "key_promotion_requested"
                or "spec_observed"
                or "key_created"
                or "key_staged"
                or "key_rotation_ignored_pending"
                or "key_promoted"
                or "key_promotion_rolled_back"
                or "key_promotion_ignored"
                or "key_deleted"
                or "connected"
                or "disconnected"
                or "rejected"
                or "paired"
                or "classes_accepted"
                or "resync_received"
                or "protocol_violation"
                or "day_sent"
                or "quotas_sent"
                or "organizations_sent"
                or "capacity_sent";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>uplink_read</c></summary>
        public const string UplinkRead = "uplink_read";

        /// <summary><c>created</c></summary>
        public const string Created = "created";

        /// <summary><c>updated</c></summary>
        public const string Updated = "updated";

        /// <summary><c>paused</c></summary>
        public const string Paused = "paused";

        /// <summary><c>resumed</c></summary>
        public const string Resumed = "resumed";

        /// <summary><c>deleted</c></summary>
        public const string Deleted = "deleted";

        /// <summary><c>key_rotation_requested</c></summary>
        public const string KeyRotationRequested = "key_rotation_requested";

        /// <summary><c>key_promotion_requested</c></summary>
        public const string KeyPromotionRequested = "key_promotion_requested";

        /// <summary><c>spec_observed</c></summary>
        public const string SpecObserved = "spec_observed";

        /// <summary><c>key_created</c></summary>
        public const string KeyCreated = "key_created";

        /// <summary><c>key_staged</c></summary>
        public const string KeyStaged = "key_staged";

        /// <summary><c>key_rotation_ignored_pending</c></summary>
        public const string KeyRotationIgnoredPending = "key_rotation_ignored_pending";

        /// <summary><c>key_promoted</c></summary>
        public const string KeyPromoted = "key_promoted";

        /// <summary><c>key_promotion_rolled_back</c></summary>
        public const string KeyPromotionRolledBack = "key_promotion_rolled_back";

        /// <summary><c>key_promotion_ignored</c></summary>
        public const string KeyPromotionIgnored = "key_promotion_ignored";

        /// <summary><c>key_deleted</c></summary>
        public const string KeyDeleted = "key_deleted";

        /// <summary><c>connected</c></summary>
        public const string Connected = "connected";

        /// <summary><c>disconnected</c></summary>
        public const string Disconnected = "disconnected";

        /// <summary><c>rejected</c></summary>
        public const string Rejected = "rejected";

        /// <summary><c>paired</c></summary>
        public const string Paired = "paired";

        /// <summary><c>classes_accepted</c></summary>
        public const string ClassesAccepted = "classes_accepted";

        /// <summary><c>resync_received</c></summary>
        public const string ResyncReceived = "resync_received";

        /// <summary><c>protocol_violation</c></summary>
        public const string ProtocolViolation = "protocol_violation";

        /// <summary><c>day_sent</c></summary>
        public const string DaySent = "day_sent";

        /// <summary><c>quotas_sent</c></summary>
        public const string QuotasSent = "quotas_sent";

        /// <summary><c>organizations_sent</c></summary>
        public const string OrganizationsSent = "organizations_sent";

        /// <summary><c>capacity_sent</c></summary>
        public const string CapacitySent = "capacity_sent";
    }

    static PlatformUplinkAction IStringEnum<PlatformUplinkAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PlatformUplinkAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
