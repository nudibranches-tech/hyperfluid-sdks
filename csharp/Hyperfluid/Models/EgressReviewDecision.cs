// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a reviewer decided on a proposed item: the organization's reviewers
/// accept, refuse or escalate; the cockpit accepts or refuses an escalated one.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressReviewDecision>))]
public readonly partial record struct EgressReviewDecision(string Value) : IStringEnum<EgressReviewDecision>
{
    /// <summary><c>accepted</c></summary>
    public static EgressReviewDecision Accepted { get; } = new("accepted");

    /// <summary><c>refused</c></summary>
    public static EgressReviewDecision Refused { get; } = new("refused");

    /// <summary><c>escalated</c></summary>
    public static EgressReviewDecision Escalated { get; } = new("escalated");

    /// <summary><c>cockpit_accepted</c></summary>
    public static EgressReviewDecision CockpitAccepted { get; } = new("cockpit_accepted");

    /// <summary><c>cockpit_refused</c></summary>
    public static EgressReviewDecision CockpitRefused { get; } = new("cockpit_refused");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "accepted" or "refused" or "escalated" or "cockpit_accepted" or "cockpit_refused";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>accepted</c></summary>
        public const string Accepted = "accepted";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";

        /// <summary><c>escalated</c></summary>
        public const string Escalated = "escalated";

        /// <summary><c>cockpit_accepted</c></summary>
        public const string CockpitAccepted = "cockpit_accepted";

        /// <summary><c>cockpit_refused</c></summary>
        public const string CockpitRefused = "cockpit_refused";
    }

    static EgressReviewDecision IStringEnum<EgressReviewDecision>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressReviewDecision(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
