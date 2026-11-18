// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which parts of a logs answer the caller wants computed (ADR-0064 §4.1).
/// </summary>
/// <remarks>
/// <c>all</c> (default) is the historical behaviour: entries, sources and
/// histogram in one answer. <c>entries</c> sends one query, <c>facets</c> sends the two
/// facet queries and never the entries query.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LogsInclude>))]
public readonly partial record struct LogsInclude(string Value) : IStringEnum<LogsInclude>
{
    /// <summary><c>all</c></summary>
    public static LogsInclude All { get; } = new("all");

    /// <summary><c>entries</c></summary>
    public static LogsInclude Entries { get; } = new("entries");

    /// <summary><c>facets</c></summary>
    public static LogsInclude Facets { get; } = new("facets");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "all" or "entries" or "facets";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>all</c></summary>
        public const string All = "all";

        /// <summary><c>entries</c></summary>
        public const string Entries = "entries";

        /// <summary><c>facets</c></summary>
        public const string Facets = "facets";
    }

    static LogsInclude IStringEnum<LogsInclude>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LogsInclude(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
