// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Bounded chart vocabulary, kept close to Vega-Lite mark semantics so the
/// renderer can be swapped without respecifying every dashboard.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ChartType>))]
public readonly partial record struct ChartType(string Value) : IStringEnum<ChartType>
{
    /// <summary><c>bar</c></summary>
    public static ChartType Bar { get; } = new("bar");

    /// <summary><c>line</c></summary>
    public static ChartType Line { get; } = new("line");

    /// <summary><c>area</c></summary>
    public static ChartType Area { get; } = new("area");

    /// <summary><c>pie</c></summary>
    public static ChartType Pie { get; } = new("pie");

    /// <summary><c>scatter</c></summary>
    public static ChartType Scatter { get; } = new("scatter");

    /// <summary><c>table</c></summary>
    public static ChartType Table { get; } = new("table");

    /// <summary><c>stat</c></summary>
    public static ChartType Stat { get; } = new("stat");

    /// <summary><c>text</c></summary>
    public static ChartType Text { get; } = new("text");

    /// <summary><c>combo</c></summary>
    public static ChartType Combo { get; } = new("combo");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "bar" or "line" or "area" or "pie" or "scatter" or "table" or "stat" or "text" or "combo";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>bar</c></summary>
        public const string Bar = "bar";

        /// <summary><c>line</c></summary>
        public const string Line = "line";

        /// <summary><c>area</c></summary>
        public const string Area = "area";

        /// <summary><c>pie</c></summary>
        public const string Pie = "pie";

        /// <summary><c>scatter</c></summary>
        public const string Scatter = "scatter";

        /// <summary><c>table</c></summary>
        public const string Table = "table";

        /// <summary><c>stat</c></summary>
        public const string Stat = "stat";

        /// <summary><c>text</c></summary>
        public const string Text = "text";

        /// <summary><c>combo</c></summary>
        public const string Combo = "combo";
    }

    static ChartType IStringEnum<ChartType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ChartType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
