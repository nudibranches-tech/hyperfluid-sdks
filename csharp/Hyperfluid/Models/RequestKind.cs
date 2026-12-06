// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RequestKind>))]
public readonly partial record struct RequestKind(string Value) : IStringEnum<RequestKind>
{
    /// <summary><c>permission</c></summary>
    public static RequestKind Permission { get; } = new("permission");

    /// <summary><c>feature</c></summary>
    public static RequestKind Feature { get; } = new("feature");

    /// <summary><c>quota</c></summary>
    public static RequestKind Quota { get; } = new("quota");

    /// <summary><c>llm_key_limit</c></summary>
    public static RequestKind LlmKeyLimit { get; } = new("llm_key_limit");

    /// <summary><c>approval_rule_change</c></summary>
    public static RequestKind ApprovalRuleChange { get; } = new("approval_rule_change");

    /// <summary><c>role_change</c></summary>
    public static RequestKind RoleChange { get; } = new("role_change");

    /// <summary><c>service_account_access</c></summary>
    public static RequestKind ServiceAccountAccess { get; } = new("service_account_access");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "permission"
                or "feature"
                or "quota"
                or "llm_key_limit"
                or "approval_rule_change"
                or "role_change"
                or "service_account_access";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>permission</c></summary>
        public const string Permission = "permission";

        /// <summary><c>feature</c></summary>
        public const string Feature = "feature";

        /// <summary><c>quota</c></summary>
        public const string Quota = "quota";

        /// <summary><c>llm_key_limit</c></summary>
        public const string LlmKeyLimit = "llm_key_limit";

        /// <summary><c>approval_rule_change</c></summary>
        public const string ApprovalRuleChange = "approval_rule_change";

        /// <summary><c>role_change</c></summary>
        public const string RoleChange = "role_change";

        /// <summary><c>service_account_access</c></summary>
        public const string ServiceAccountAccess = "service_account_access";
    }

    static RequestKind IStringEnum<RequestKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RequestKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
