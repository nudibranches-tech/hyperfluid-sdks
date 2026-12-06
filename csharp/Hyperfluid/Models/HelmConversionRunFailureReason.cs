// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a run ended <c>Failed</c> (§1.9). Stored on the console row as
/// <c>failure_reason</c>, and the key of the console's <c>failure.&lt;reason&gt;</c> copy.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HelmConversionRunFailureReason>))]
public readonly partial record struct HelmConversionRunFailureReason(string Value)
    : IStringEnum<HelmConversionRunFailureReason>
{
    /// <summary><c>invalid_ref</c></summary>
    public static HelmConversionRunFailureReason InvalidRef { get; } = new("invalid_ref");

    /// <summary><c>invalid_chart_path</c></summary>
    public static HelmConversionRunFailureReason InvalidChartPath { get; } = new("invalid_chart_path");

    /// <summary><c>clone_failed</c></summary>
    public static HelmConversionRunFailureReason CloneFailed { get; } = new("clone_failed");

    /// <summary><c>clone_auth_failed</c></summary>
    public static HelmConversionRunFailureReason CloneAuthFailed { get; } = new("clone_auth_failed");

    /// <summary><c>repository_too_large</c></summary>
    public static HelmConversionRunFailureReason RepositoryTooLarge { get; } = new("repository_too_large");

    /// <summary><c>chart_not_found</c></summary>
    public static HelmConversionRunFailureReason ChartNotFound { get; } = new("chart_not_found");

    /// <summary><c>chart_dependencies_missing</c></summary>
    public static HelmConversionRunFailureReason ChartDependenciesMissing { get; } = new("chart_dependencies_missing");

    /// <summary><c>render_failed</c></summary>
    public static HelmConversionRunFailureReason RenderFailed { get; } = new("render_failed");

    /// <summary><c>model_unresolved</c></summary>
    public static HelmConversionRunFailureReason ModelUnresolved { get; } = new("model_unresolved");

    /// <summary><c>model_refused</c></summary>
    public static HelmConversionRunFailureReason ModelRefused { get; } = new("model_refused");

    /// <summary><c>inference_key_unreadable</c></summary>
    public static HelmConversionRunFailureReason InferenceKeyUnreadable { get; } = new("inference_key_unreadable");

    /// <summary><c>key_mint_failed</c></summary>
    public static HelmConversionRunFailureReason KeyMintFailed { get; } = new("key_mint_failed");

    /// <summary><c>policy_apply_failed</c></summary>
    public static HelmConversionRunFailureReason PolicyApplyFailed { get; } = new("policy_apply_failed");

    /// <summary><c>engine_failed</c></summary>
    public static HelmConversionRunFailureReason EngineFailed { get; } = new("engine_failed");

    /// <summary><c>token_budget_exhausted</c></summary>
    public static HelmConversionRunFailureReason TokenBudgetExhausted { get; } = new("token_budget_exhausted");

    /// <summary><c>deadline_exceeded</c></summary>
    public static HelmConversionRunFailureReason DeadlineExceeded { get; } = new("deadline_exceeded");

    /// <summary><c>bundle_missing</c></summary>
    public static HelmConversionRunFailureReason BundleMissing { get; } = new("bundle_missing");

    /// <summary><c>bundle_invalid</c></summary>
    public static HelmConversionRunFailureReason BundleInvalid { get; } = new("bundle_invalid");

    /// <summary><c>validation_failed</c></summary>
    public static HelmConversionRunFailureReason ValidationFailed { get; } = new("validation_failed");

    /// <summary><c>consent_withdrawn</c></summary>
    public static HelmConversionRunFailureReason ConsentWithdrawn { get; } = new("consent_withdrawn");

    /// <summary><c>swept</c></summary>
    public static HelmConversionRunFailureReason Swept { get; } = new("swept");

    /// <summary><c>organization_suspended</c></summary>
    public static HelmConversionRunFailureReason OrganizationSuspended { get; } = new("organization_suspended");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "invalid_ref"
                or "invalid_chart_path"
                or "clone_failed"
                or "clone_auth_failed"
                or "repository_too_large"
                or "chart_not_found"
                or "chart_dependencies_missing"
                or "render_failed"
                or "model_unresolved"
                or "model_refused"
                or "inference_key_unreadable"
                or "key_mint_failed"
                or "policy_apply_failed"
                or "engine_failed"
                or "token_budget_exhausted"
                or "deadline_exceeded"
                or "bundle_missing"
                or "bundle_invalid"
                or "validation_failed"
                or "consent_withdrawn"
                or "swept"
                or "organization_suspended";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>invalid_ref</c></summary>
        public const string InvalidRef = "invalid_ref";

        /// <summary><c>invalid_chart_path</c></summary>
        public const string InvalidChartPath = "invalid_chart_path";

        /// <summary><c>clone_failed</c></summary>
        public const string CloneFailed = "clone_failed";

        /// <summary><c>clone_auth_failed</c></summary>
        public const string CloneAuthFailed = "clone_auth_failed";

        /// <summary><c>repository_too_large</c></summary>
        public const string RepositoryTooLarge = "repository_too_large";

        /// <summary><c>chart_not_found</c></summary>
        public const string ChartNotFound = "chart_not_found";

        /// <summary><c>chart_dependencies_missing</c></summary>
        public const string ChartDependenciesMissing = "chart_dependencies_missing";

        /// <summary><c>render_failed</c></summary>
        public const string RenderFailed = "render_failed";

        /// <summary><c>model_unresolved</c></summary>
        public const string ModelUnresolved = "model_unresolved";

        /// <summary><c>model_refused</c></summary>
        public const string ModelRefused = "model_refused";

        /// <summary><c>inference_key_unreadable</c></summary>
        public const string InferenceKeyUnreadable = "inference_key_unreadable";

        /// <summary><c>key_mint_failed</c></summary>
        public const string KeyMintFailed = "key_mint_failed";

        /// <summary><c>policy_apply_failed</c></summary>
        public const string PolicyApplyFailed = "policy_apply_failed";

        /// <summary><c>engine_failed</c></summary>
        public const string EngineFailed = "engine_failed";

        /// <summary><c>token_budget_exhausted</c></summary>
        public const string TokenBudgetExhausted = "token_budget_exhausted";

        /// <summary><c>deadline_exceeded</c></summary>
        public const string DeadlineExceeded = "deadline_exceeded";

        /// <summary><c>bundle_missing</c></summary>
        public const string BundleMissing = "bundle_missing";

        /// <summary><c>bundle_invalid</c></summary>
        public const string BundleInvalid = "bundle_invalid";

        /// <summary><c>validation_failed</c></summary>
        public const string ValidationFailed = "validation_failed";

        /// <summary><c>consent_withdrawn</c></summary>
        public const string ConsentWithdrawn = "consent_withdrawn";

        /// <summary><c>swept</c></summary>
        public const string Swept = "swept";

        /// <summary><c>organization_suspended</c></summary>
        public const string OrganizationSuspended = "organization_suspended";
    }

    static HelmConversionRunFailureReason IStringEnum<HelmConversionRunFailureReason>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HelmConversionRunFailureReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
