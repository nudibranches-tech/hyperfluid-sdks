// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The two kinds of pod of a Flink deployment, for narrowing its logs.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FlinkComponent>))]
public readonly partial record struct FlinkComponent(string Value) : IStringEnum<FlinkComponent>
{
    /// <summary><c>jobmanager</c></summary>
    public static FlinkComponent Jobmanager { get; } = new("jobmanager");

    /// <summary><c>taskmanager</c></summary>
    public static FlinkComponent Taskmanager { get; } = new("taskmanager");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "jobmanager" or "taskmanager";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>jobmanager</c></summary>
        public const string Jobmanager = "jobmanager";

        /// <summary><c>taskmanager</c></summary>
        public const string Taskmanager = "taskmanager";
    }

    static FlinkComponent IStringEnum<FlinkComponent>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FlinkComponent(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
