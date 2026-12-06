// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The approval rule a request resolves to: how many distinct approvers it
/// needs. One key per family of request, so an organization can ask more of
/// the sensitive ones.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ApprovalRuleKey>))]
public readonly partial record struct ApprovalRuleKey(string Value) : IStringEnum<ApprovalRuleKey>
{
    /// <summary><c>permission</c></summary>
    public static ApprovalRuleKey Permission { get; } = new("permission");

    /// <summary><c>permission_sensitive</c></summary>
    public static ApprovalRuleKey PermissionSensitive { get; } = new("permission_sensitive");

    /// <summary><c>feature</c></summary>
    public static ApprovalRuleKey Feature { get; } = new("feature");

    /// <summary><c>quota</c></summary>
    public static ApprovalRuleKey Quota { get; } = new("quota");

    /// <summary><c>llm_key_limit</c></summary>
    public static ApprovalRuleKey LlmKeyLimit { get; } = new("llm_key_limit");

    /// <summary><c>service_account</c></summary>
    public static ApprovalRuleKey ServiceAccount { get; } = new("service_account");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "permission" or "permission_sensitive" or "feature" or "quota" or "llm_key_limit" or "service_account";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>permission</c></summary>
        public const string Permission = "permission";

        /// <summary><c>permission_sensitive</c></summary>
        public const string PermissionSensitive = "permission_sensitive";

        /// <summary><c>feature</c></summary>
        public const string Feature = "feature";

        /// <summary><c>quota</c></summary>
        public const string Quota = "quota";

        /// <summary><c>llm_key_limit</c></summary>
        public const string LlmKeyLimit = "llm_key_limit";

        /// <summary><c>service_account</c></summary>
        public const string ServiceAccount = "service_account";
    }

    static ApprovalRuleKey IStringEnum<ApprovalRuleKey>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ApprovalRuleKey(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
