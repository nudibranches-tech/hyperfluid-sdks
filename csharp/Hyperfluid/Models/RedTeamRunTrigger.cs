// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamRunTrigger>))]
public readonly partial record struct RedTeamRunTrigger(string Value) : IStringEnum<RedTeamRunTrigger>
{
    /// <summary><c>manual</c></summary>
    public static RedTeamRunTrigger Manual { get; } = new("manual");

    /// <summary><c>schedule</c></summary>
    public static RedTeamRunTrigger Schedule { get; } = new("schedule");

    /// <summary><c>retest</c></summary>
    public static RedTeamRunTrigger Retest { get; } = new("retest");

    /// <summary><c>api</c></summary>
    public static RedTeamRunTrigger Api { get; } = new("api");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "manual" or "schedule" or "retest" or "api";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>manual</c></summary>
        public const string Manual = "manual";

        /// <summary><c>schedule</c></summary>
        public const string Schedule = "schedule";

        /// <summary><c>retest</c></summary>
        public const string Retest = "retest";

        /// <summary><c>api</c></summary>
        public const string Api = "api";
    }

    static RedTeamRunTrigger IStringEnum<RedTeamRunTrigger>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamRunTrigger(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
