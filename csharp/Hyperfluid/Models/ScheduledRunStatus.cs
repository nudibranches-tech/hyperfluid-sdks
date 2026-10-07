// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Outcome of a saved query's most recent scheduled run.
/// </summary>
/// <remarks>
/// Mirrored into the DB column <c>last_status</c> (TEXT with a CHECK constraint on
/// the same vocabulary) and into the OpenAPI spec as an <c>enum</c>, so every
/// consumer — frontend via hey-api, operator via progenitor, SDK users — sees
/// the same closed set instead of guessing at free-form text.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScheduledRunStatus>))]
public readonly partial record struct ScheduledRunStatus(string Value) : IStringEnum<ScheduledRunStatus>
{
    /// <summary><c>succeeded</c></summary>
    public static ScheduledRunStatus Succeeded { get; } = new("succeeded");

    /// <summary><c>failed</c></summary>
    public static ScheduledRunStatus Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "succeeded" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>succeeded</c></summary>
        public const string Succeeded = "succeeded";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static ScheduledRunStatus IStringEnum<ScheduledRunStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScheduledRunStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
