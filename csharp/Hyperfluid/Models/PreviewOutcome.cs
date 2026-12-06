// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What creating the request would answer.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PreviewOutcome>))]
public readonly partial record struct PreviewOutcome(string Value) : IStringEnum<PreviewOutcome>
{
    /// <summary><c>ready</c></summary>
    public static PreviewOutcome Ready { get; } = new("ready");

    /// <summary><c>not_enough_approvers</c></summary>
    public static PreviewOutcome NotEnoughApprovers { get; } = new("not_enough_approvers");

    /// <summary><c>already_open</c></summary>
    public static PreviewOutcome AlreadyOpen { get; } = new("already_open");

    /// <summary><c>different_open</c></summary>
    public static PreviewOutcome DifferentOpen { get; } = new("different_open");

    /// <summary><c>too_many_open</c></summary>
    public static PreviewOutcome TooManyOpen { get; } = new("too_many_open");

    /// <summary><c>rate_limited</c></summary>
    public static PreviewOutcome RateLimited { get; } = new("rate_limited");

    /// <summary><c>refused</c></summary>
    public static PreviewOutcome Refused { get; } = new("refused");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "ready"
                or "not_enough_approvers"
                or "already_open"
                or "different_open"
                or "too_many_open"
                or "rate_limited"
                or "refused";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>not_enough_approvers</c></summary>
        public const string NotEnoughApprovers = "not_enough_approvers";

        /// <summary><c>already_open</c></summary>
        public const string AlreadyOpen = "already_open";

        /// <summary><c>different_open</c></summary>
        public const string DifferentOpen = "different_open";

        /// <summary><c>too_many_open</c></summary>
        public const string TooManyOpen = "too_many_open";

        /// <summary><c>rate_limited</c></summary>
        public const string RateLimited = "rate_limited";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";
    }

    static PreviewOutcome IStringEnum<PreviewOutcome>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PreviewOutcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
