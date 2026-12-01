// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a run failed: the operator's reason, or the console's own.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamRunFailure>))]
public readonly partial record struct RedTeamRunFailure(string Value) : IStringEnum<RedTeamRunFailure>
{
    /// <summary><c>invalid_ref</c></summary>
    public static RedTeamRunFailure InvalidRef { get; } = new("invalid_ref");

    /// <summary><c>repository_refused</c></summary>
    public static RedTeamRunFailure RepositoryRefused { get; } = new("repository_refused");

    /// <summary><c>credential_refused</c></summary>
    public static RedTeamRunFailure CredentialRefused { get; } = new("credential_refused");

    /// <summary><c>clone_failed</c></summary>
    public static RedTeamRunFailure CloneFailed { get; } = new("clone_failed");

    /// <summary><c>repository_too_large</c></summary>
    public static RedTeamRunFailure RepositoryTooLarge { get; } = new("repository_too_large");

    /// <summary><c>policy_apply_failed</c></summary>
    public static RedTeamRunFailure PolicyApplyFailed { get; } = new("policy_apply_failed");

    /// <summary><c>model_unresolved</c></summary>
    public static RedTeamRunFailure ModelUnresolved { get; } = new("model_unresolved");

    /// <summary><c>key_mint_failed</c></summary>
    public static RedTeamRunFailure KeyMintFailed { get; } = new("key_mint_failed");

    /// <summary><c>model_refused</c></summary>
    public static RedTeamRunFailure ModelRefused { get; } = new("model_refused");

    /// <summary><c>prior_context_undelivered</c></summary>
    public static RedTeamRunFailure PriorContextUndelivered { get; } = new("prior_context_undelivered");

    /// <summary><c>deadline_exceeded</c></summary>
    public static RedTeamRunFailure DeadlineExceeded { get; } = new("deadline_exceeded");

    /// <summary><c>pod_failed</c></summary>
    public static RedTeamRunFailure PodFailed { get; } = new("pod_failed");

    /// <summary><c>runner_missing</c></summary>
    public static RedTeamRunFailure RunnerMissing { get; } = new("runner_missing");

    /// <summary><c>budget_exceeded</c></summary>
    public static RedTeamRunFailure BudgetExceeded { get; } = new("budget_exceeded");

    /// <summary><c>bundle_missing</c></summary>
    public static RedTeamRunFailure BundleMissing { get; } = new("bundle_missing");

    /// <summary><c>bundle_too_large</c></summary>
    public static RedTeamRunFailure BundleTooLarge { get; } = new("bundle_too_large");

    /// <summary><c>bundle_rejected</c></summary>
    public static RedTeamRunFailure BundleRejected { get; } = new("bundle_rejected");

    /// <summary><c>organization_suspended</c></summary>
    public static RedTeamRunFailure OrganizationSuspended { get; } = new("organization_suspended");

    /// <summary><c>cr_create_failed</c></summary>
    public static RedTeamRunFailure CrCreateFailed { get; } = new("cr_create_failed");

    /// <summary><c>run_lost</c></summary>
    public static RedTeamRunFailure RunLost { get; } = new("run_lost");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "invalid_ref"
                or "repository_refused"
                or "credential_refused"
                or "clone_failed"
                or "repository_too_large"
                or "policy_apply_failed"
                or "model_unresolved"
                or "key_mint_failed"
                or "model_refused"
                or "prior_context_undelivered"
                or "deadline_exceeded"
                or "pod_failed"
                or "runner_missing"
                or "budget_exceeded"
                or "bundle_missing"
                or "bundle_too_large"
                or "bundle_rejected"
                or "organization_suspended"
                or "cr_create_failed"
                or "run_lost";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>invalid_ref</c></summary>
        public const string InvalidRef = "invalid_ref";

        /// <summary><c>repository_refused</c></summary>
        public const string RepositoryRefused = "repository_refused";

        /// <summary><c>credential_refused</c></summary>
        public const string CredentialRefused = "credential_refused";

        /// <summary><c>clone_failed</c></summary>
        public const string CloneFailed = "clone_failed";

        /// <summary><c>repository_too_large</c></summary>
        public const string RepositoryTooLarge = "repository_too_large";

        /// <summary><c>policy_apply_failed</c></summary>
        public const string PolicyApplyFailed = "policy_apply_failed";

        /// <summary><c>model_unresolved</c></summary>
        public const string ModelUnresolved = "model_unresolved";

        /// <summary><c>key_mint_failed</c></summary>
        public const string KeyMintFailed = "key_mint_failed";

        /// <summary><c>model_refused</c></summary>
        public const string ModelRefused = "model_refused";

        /// <summary><c>prior_context_undelivered</c></summary>
        public const string PriorContextUndelivered = "prior_context_undelivered";

        /// <summary><c>deadline_exceeded</c></summary>
        public const string DeadlineExceeded = "deadline_exceeded";

        /// <summary><c>pod_failed</c></summary>
        public const string PodFailed = "pod_failed";

        /// <summary><c>runner_missing</c></summary>
        public const string RunnerMissing = "runner_missing";

        /// <summary><c>budget_exceeded</c></summary>
        public const string BudgetExceeded = "budget_exceeded";

        /// <summary><c>bundle_missing</c></summary>
        public const string BundleMissing = "bundle_missing";

        /// <summary><c>bundle_too_large</c></summary>
        public const string BundleTooLarge = "bundle_too_large";

        /// <summary><c>bundle_rejected</c></summary>
        public const string BundleRejected = "bundle_rejected";

        /// <summary><c>organization_suspended</c></summary>
        public const string OrganizationSuspended = "organization_suspended";

        /// <summary><c>cr_create_failed</c></summary>
        public const string CrCreateFailed = "cr_create_failed";

        /// <summary><c>run_lost</c></summary>
        public const string RunLost = "run_lost";
    }

    static RedTeamRunFailure IStringEnum<RedTeamRunFailure>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamRunFailure(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
