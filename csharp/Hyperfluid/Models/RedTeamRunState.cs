// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>red_team_runs.status</c>. <c>complete</c> and <c>incomplete</c> are the skill's two
/// terminal states; <c>failed</c> and <c>cancelled</c> are the platform's.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamRunState>))]
public readonly partial record struct RedTeamRunState(string Value) : IStringEnum<RedTeamRunState>
{
    /// <summary><c>pending</c></summary>
    public static RedTeamRunState Pending { get; } = new("pending");

    /// <summary><c>running</c></summary>
    public static RedTeamRunState Running { get; } = new("running");

    /// <summary><c>cancelling</c></summary>
    public static RedTeamRunState Cancelling { get; } = new("cancelling");

    /// <summary><c>complete</c></summary>
    public static RedTeamRunState Complete { get; } = new("complete");

    /// <summary><c>incomplete</c></summary>
    public static RedTeamRunState Incomplete { get; } = new("incomplete");

    /// <summary><c>failed</c></summary>
    public static RedTeamRunState Failed { get; } = new("failed");

    /// <summary><c>cancelled</c></summary>
    public static RedTeamRunState Cancelled { get; } = new("cancelled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "pending" or "running" or "cancelling" or "complete" or "incomplete" or "failed" or "cancelled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>cancelling</c></summary>
        public const string Cancelling = "cancelling";

        /// <summary><c>complete</c></summary>
        public const string Complete = "complete";

        /// <summary><c>incomplete</c></summary>
        public const string Incomplete = "incomplete";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>cancelled</c></summary>
        public const string Cancelled = "cancelled";
    }

    static RedTeamRunState IStringEnum<RedTeamRunState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamRunState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
