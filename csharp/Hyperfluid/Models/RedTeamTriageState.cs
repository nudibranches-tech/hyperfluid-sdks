// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamTriageState>))]
public readonly partial record struct RedTeamTriageState(string Value) : IStringEnum<RedTeamTriageState>
{
    /// <summary><c>open</c></summary>
    public static RedTeamTriageState Open { get; } = new("open");

    /// <summary><c>accepted_risk</c></summary>
    public static RedTeamTriageState AcceptedRisk { get; } = new("accepted_risk");

    /// <summary><c>fixed</c></summary>
    public static RedTeamTriageState Fixed { get; } = new("fixed");

    /// <summary><c>false_positive</c></summary>
    public static RedTeamTriageState FalsePositive { get; } = new("false_positive");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "open" or "accepted_risk" or "fixed" or "false_positive";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>open</c></summary>
        public const string Open = "open";

        /// <summary><c>accepted_risk</c></summary>
        public const string AcceptedRisk = "accepted_risk";

        /// <summary><c>fixed</c></summary>
        public const string Fixed = "fixed";

        /// <summary><c>false_positive</c></summary>
        public const string FalsePositive = "false_positive";
    }

    static RedTeamTriageState IStringEnum<RedTeamTriageState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamTriageState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
