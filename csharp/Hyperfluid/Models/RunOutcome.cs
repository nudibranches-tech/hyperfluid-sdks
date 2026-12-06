// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RunOutcome>))]
public readonly partial record struct RunOutcome(string Value) : IStringEnum<RunOutcome>
{
    /// <summary><c>found</c></summary>
    public static RunOutcome Found { get; } = new("found");

    /// <summary><c>inconclusive</c></summary>
    public static RunOutcome Inconclusive { get; } = new("inconclusive");

    /// <summary><c>stopped</c></summary>
    public static RunOutcome Stopped { get; } = new("stopped");

    /// <summary><c>out_of_credits</c></summary>
    public static RunOutcome OutOfCredits { get; } = new("out_of_credits");

    /// <summary><c>spend_ceiling</c></summary>
    public static RunOutcome SpendCeiling { get; } = new("spend_ceiling");

    /// <summary><c>model_not_allowed</c></summary>
    public static RunOutcome ModelNotAllowed { get; } = new("model_not_allowed");

    /// <summary><c>policy_disabled</c></summary>
    public static RunOutcome PolicyDisabled { get; } = new("policy_disabled");

    /// <summary><c>permission_revoked</c></summary>
    public static RunOutcome PermissionRevoked { get; } = new("permission_revoked");

    /// <summary><c>interrupted</c></summary>
    public static RunOutcome Interrupted { get; } = new("interrupted");

    /// <summary><c>failed</c></summary>
    public static RunOutcome Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "found"
                or "inconclusive"
                or "stopped"
                or "out_of_credits"
                or "spend_ceiling"
                or "model_not_allowed"
                or "policy_disabled"
                or "permission_revoked"
                or "interrupted"
                or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>found</c></summary>
        public const string Found = "found";

        /// <summary><c>inconclusive</c></summary>
        public const string Inconclusive = "inconclusive";

        /// <summary><c>stopped</c></summary>
        public const string Stopped = "stopped";

        /// <summary><c>out_of_credits</c></summary>
        public const string OutOfCredits = "out_of_credits";

        /// <summary><c>spend_ceiling</c></summary>
        public const string SpendCeiling = "spend_ceiling";

        /// <summary><c>model_not_allowed</c></summary>
        public const string ModelNotAllowed = "model_not_allowed";

        /// <summary><c>policy_disabled</c></summary>
        public const string PolicyDisabled = "policy_disabled";

        /// <summary><c>permission_revoked</c></summary>
        public const string PermissionRevoked = "permission_revoked";

        /// <summary><c>interrupted</c></summary>
        public const string Interrupted = "interrupted";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static RunOutcome IStringEnum<RunOutcome>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RunOutcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
