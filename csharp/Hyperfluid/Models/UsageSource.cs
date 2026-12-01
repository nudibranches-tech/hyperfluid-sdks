// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which store backs a consumption read.
/// </summary>
/// <remarks>
/// <c>Realtime</c> computes the window live from VictoriaMetrics (fresh to the last
/// scrape, bounded by its retention). <c>History</c> reads the durable Postgres
/// rollup (≤1h latency, survives TSDB eviction), the accounting source the PDF
/// report is pinned to. Unless the caller names one, a read takes the live
/// store when it still holds the whole window.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<UsageSource>))]
public readonly partial record struct UsageSource(string Value) : IStringEnum<UsageSource>
{
    /// <summary><c>realtime</c></summary>
    public static UsageSource Realtime { get; } = new("realtime");

    /// <summary><c>history</c></summary>
    public static UsageSource History { get; } = new("history");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "realtime" or "history";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>realtime</c></summary>
        public const string Realtime = "realtime";

        /// <summary><c>history</c></summary>
        public const string History = "history";
    }

    static UsageSource IStringEnum<UsageSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator UsageSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
