// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a fire did not start a run: a closed code, stored as is and served.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamScheduleRefusal>))]
public readonly partial record struct RedTeamScheduleRefusal(string Value) : IStringEnum<RedTeamScheduleRefusal>
{
    /// <summary><c>owner_lost_permission</c></summary>
    public static RedTeamScheduleRefusal OwnerLostPermission { get; } = new("owner_lost_permission");

    /// <summary><c>feature_disabled</c></summary>
    public static RedTeamScheduleRefusal FeatureDisabled { get; } = new("feature_disabled");

    /// <summary><c>rule_refused</c></summary>
    public static RedTeamScheduleRefusal RuleRefused { get; } = new("rule_refused");

    /// <summary><c>quota_exceeded</c></summary>
    public static RedTeamScheduleRefusal QuotaExceeded { get; } = new("quota_exceeded");

    /// <summary><c>concurrency_limit</c></summary>
    public static RedTeamScheduleRefusal ConcurrencyLimit { get; } = new("concurrency_limit");

    /// <summary><c>run_in_flight</c></summary>
    public static RedTeamScheduleRefusal RunInFlight { get; } = new("run_in_flight");

    /// <summary><c>invalid_request</c></summary>
    public static RedTeamScheduleRefusal InvalidRequest { get; } = new("invalid_request");

    /// <summary><c>repository_missing</c></summary>
    public static RedTeamScheduleRefusal RepositoryMissing { get; } = new("repository_missing");

    /// <summary><c>internal_error</c></summary>
    public static RedTeamScheduleRefusal InternalError { get; } = new("internal_error");

    /// <summary><c>organization_suspended</c></summary>
    public static RedTeamScheduleRefusal OrganizationSuspended { get; } = new("organization_suspended");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "owner_lost_permission"
                or "feature_disabled"
                or "rule_refused"
                or "quota_exceeded"
                or "concurrency_limit"
                or "run_in_flight"
                or "invalid_request"
                or "repository_missing"
                or "internal_error"
                or "organization_suspended";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>owner_lost_permission</c></summary>
        public const string OwnerLostPermission = "owner_lost_permission";

        /// <summary><c>feature_disabled</c></summary>
        public const string FeatureDisabled = "feature_disabled";

        /// <summary><c>rule_refused</c></summary>
        public const string RuleRefused = "rule_refused";

        /// <summary><c>quota_exceeded</c></summary>
        public const string QuotaExceeded = "quota_exceeded";

        /// <summary><c>concurrency_limit</c></summary>
        public const string ConcurrencyLimit = "concurrency_limit";

        /// <summary><c>run_in_flight</c></summary>
        public const string RunInFlight = "run_in_flight";

        /// <summary><c>invalid_request</c></summary>
        public const string InvalidRequest = "invalid_request";

        /// <summary><c>repository_missing</c></summary>
        public const string RepositoryMissing = "repository_missing";

        /// <summary><c>internal_error</c></summary>
        public const string InternalError = "internal_error";

        /// <summary><c>organization_suspended</c></summary>
        public const string OrganizationSuspended = "organization_suspended";
    }

    static RedTeamScheduleRefusal IStringEnum<RedTeamScheduleRefusal>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamScheduleRefusal(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
