// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which counter <c>GET .../bifrost/timeseries</c> buckets over time.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TimeseriesMetric>))]
public readonly partial record struct TimeseriesMetric(string Value) : IStringEnum<TimeseriesMetric>
{
    /// <summary><c>queries</c></summary>
    public static TimeseriesMetric Queries { get; } = new("queries");

    /// <summary><c>rows</c></summary>
    public static TimeseriesMetric Rows { get; } = new("rows");

    /// <summary><c>bytes</c></summary>
    public static TimeseriesMetric Bytes { get; } = new("bytes");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "queries" or "rows" or "bytes";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>queries</c></summary>
        public const string Queries = "queries";

        /// <summary><c>rows</c></summary>
        public const string Rows = "rows";

        /// <summary><c>bytes</c></summary>
        public const string Bytes = "bytes";
    }

    static TimeseriesMetric IStringEnum<TimeseriesMetric>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TimeseriesMetric(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
