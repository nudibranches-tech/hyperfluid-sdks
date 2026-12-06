// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// vLLM <c>--scheduling-policy</c> values.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SchedulingPolicy>))]
public readonly partial record struct SchedulingPolicy(string Value) : IStringEnum<SchedulingPolicy>
{
    /// <summary><c>fcfs</c></summary>
    public static SchedulingPolicy Fcfs { get; } = new("fcfs");

    /// <summary><c>priority</c></summary>
    public static SchedulingPolicy Priority { get; } = new("priority");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "fcfs" or "priority";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>fcfs</c></summary>
        public const string Fcfs = "fcfs";

        /// <summary><c>priority</c></summary>
        public const string Priority = "priority";
    }

    static SchedulingPolicy IStringEnum<SchedulingPolicy>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SchedulingPolicy(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
