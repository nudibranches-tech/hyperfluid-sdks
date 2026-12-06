// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a decision came out as it did, as far as the caller may be told: the
/// layer of the policy that decided, never what it read.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ExplainReason>))]
public readonly partial record struct ExplainReason(string Value) : IStringEnum<ExplainReason>
{
    /// <summary><c>allowed</c></summary>
    public static ExplainReason Allowed { get; } = new("allowed");

    /// <summary><c>no_grant</c></summary>
    public static ExplainReason NoGrant { get; } = new("no_grant");

    /// <summary><c>explicit_deny</c></summary>
    public static ExplainReason ExplicitDeny { get; } = new("explicit_deny");

    /// <summary><c>guardrail_blocked</c></summary>
    public static ExplainReason GuardrailBlocked { get; } = new("guardrail_blocked");

    /// <summary><c>unavailable</c></summary>
    public static ExplainReason Unavailable { get; } = new("unavailable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "allowed" or "no_grant" or "explicit_deny" or "guardrail_blocked" or "unavailable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>allowed</c></summary>
        public const string Allowed = "allowed";

        /// <summary><c>no_grant</c></summary>
        public const string NoGrant = "no_grant";

        /// <summary><c>explicit_deny</c></summary>
        public const string ExplicitDeny = "explicit_deny";

        /// <summary><c>guardrail_blocked</c></summary>
        public const string GuardrailBlocked = "guardrail_blocked";

        /// <summary><c>unavailable</c></summary>
        public const string Unavailable = "unavailable";
    }

    static ExplainReason IStringEnum<ExplainReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ExplainReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
