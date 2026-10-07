// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Time range selector for metrics and logs queries.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MetricsRange>))]
public readonly partial record struct MetricsRange(string Value) : IStringEnum<MetricsRange>
{
    /// <summary><c>5m</c></summary>
    public static MetricsRange Value5m { get; } = new("5m");

    /// <summary><c>15m</c></summary>
    public static MetricsRange Value15m { get; } = new("15m");

    /// <summary><c>30m</c></summary>
    public static MetricsRange Value30m { get; } = new("30m");

    /// <summary><c>1h</c></summary>
    public static MetricsRange Value1h { get; } = new("1h");

    /// <summary><c>6h</c></summary>
    public static MetricsRange Value6h { get; } = new("6h");

    /// <summary><c>24h</c></summary>
    public static MetricsRange Value24h { get; } = new("24h");

    /// <summary><c>7d</c></summary>
    public static MetricsRange Value7d { get; } = new("7d");

    /// <summary><c>30d</c></summary>
    public static MetricsRange Value30d { get; } = new("30d");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "5m" or "15m" or "30m" or "1h" or "6h" or "24h" or "7d" or "30d";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>5m</c></summary>
        public const string Value5m = "5m";

        /// <summary><c>15m</c></summary>
        public const string Value15m = "15m";

        /// <summary><c>30m</c></summary>
        public const string Value30m = "30m";

        /// <summary><c>1h</c></summary>
        public const string Value1h = "1h";

        /// <summary><c>6h</c></summary>
        public const string Value6h = "6h";

        /// <summary><c>24h</c></summary>
        public const string Value24h = "24h";

        /// <summary><c>7d</c></summary>
        public const string Value7d = "7d";

        /// <summary><c>30d</c></summary>
        public const string Value30d = "30d";
    }

    static MetricsRange IStringEnum<MetricsRange>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MetricsRange(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
