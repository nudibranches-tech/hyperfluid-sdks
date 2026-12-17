// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What an edit can change on a pipeline.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PipelineEditScope>))]
public readonly partial record struct PipelineEditScope(string Value) : IStringEnum<PipelineEditScope>
{
    /// <summary><c>full</c></summary>
    public static PipelineEditScope Full { get; } = new("full");

    /// <summary><c>schedule_only</c></summary>
    public static PipelineEditScope ScheduleOnly { get; } = new("schedule_only");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "full" or "schedule_only";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>full</c></summary>
        public const string Full = "full";

        /// <summary><c>schedule_only</c></summary>
        public const string ScheduleOnly = "schedule_only";
    }

    static PipelineEditScope IStringEnum<PipelineEditScope>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PipelineEditScope(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
