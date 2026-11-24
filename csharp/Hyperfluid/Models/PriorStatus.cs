// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PriorStatus>))]
public readonly partial record struct PriorStatus(string Value) : IStringEnum<PriorStatus>
{
    /// <summary><c>new</c></summary>
    public static PriorStatus New { get; } = new("new");

    /// <summary><c>prior_confirmed_same_source</c></summary>
    public static PriorStatus PriorConfirmedSameSource { get; } = new("prior_confirmed_same_source");

    /// <summary><c>prior_confirmed_changed_source</c></summary>
    public static PriorStatus PriorConfirmedChangedSource { get; } = new("prior_confirmed_changed_source");

    /// <summary><c>prior_needs_validation</c></summary>
    public static PriorStatus PriorNeedsValidation { get; } = new("prior_needs_validation");

    /// <summary><c>prior_deferred</c></summary>
    public static PriorStatus PriorDeferred { get; } = new("prior_deferred");

    /// <summary><c>prior_blocked</c></summary>
    public static PriorStatus PriorBlocked { get; } = new("prior_blocked");

    /// <summary><c>prior_out_of_scope</c></summary>
    public static PriorStatus PriorOutOfScope { get; } = new("prior_out_of_scope");

    /// <summary><c>prior_covered_same_source</c></summary>
    public static PriorStatus PriorCoveredSameSource { get; } = new("prior_covered_same_source");

    /// <summary><c>prior_covered_changed_source</c></summary>
    public static PriorStatus PriorCoveredChangedSource { get; } = new("prior_covered_changed_source");

    /// <summary><c>prior_rejected_claim_changed</c></summary>
    public static PriorStatus PriorRejectedClaimChanged { get; } = new("prior_rejected_claim_changed");

    /// <summary><c>none</c></summary>
    public static PriorStatus None { get; } = new("none");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "new"
                or "prior_confirmed_same_source"
                or "prior_confirmed_changed_source"
                or "prior_needs_validation"
                or "prior_deferred"
                or "prior_blocked"
                or "prior_out_of_scope"
                or "prior_covered_same_source"
                or "prior_covered_changed_source"
                or "prior_rejected_claim_changed"
                or "none";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>new</c></summary>
        public const string New = "new";

        /// <summary><c>prior_confirmed_same_source</c></summary>
        public const string PriorConfirmedSameSource = "prior_confirmed_same_source";

        /// <summary><c>prior_confirmed_changed_source</c></summary>
        public const string PriorConfirmedChangedSource = "prior_confirmed_changed_source";

        /// <summary><c>prior_needs_validation</c></summary>
        public const string PriorNeedsValidation = "prior_needs_validation";

        /// <summary><c>prior_deferred</c></summary>
        public const string PriorDeferred = "prior_deferred";

        /// <summary><c>prior_blocked</c></summary>
        public const string PriorBlocked = "prior_blocked";

        /// <summary><c>prior_out_of_scope</c></summary>
        public const string PriorOutOfScope = "prior_out_of_scope";

        /// <summary><c>prior_covered_same_source</c></summary>
        public const string PriorCoveredSameSource = "prior_covered_same_source";

        /// <summary><c>prior_covered_changed_source</c></summary>
        public const string PriorCoveredChangedSource = "prior_covered_changed_source";

        /// <summary><c>prior_rejected_claim_changed</c></summary>
        public const string PriorRejectedClaimChanged = "prior_rejected_claim_changed";

        /// <summary><c>none</c></summary>
        public const string None = "none";
    }

    static PriorStatus IStringEnum<PriorStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PriorStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
