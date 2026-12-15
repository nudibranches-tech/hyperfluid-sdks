// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of the query history list (a scheduled query's runs, or a
/// user's own history). A closed vocabulary: the repository maps each variant
/// to a fixed <c>ORDER BY</c> fragment, so caller input never reaches the SQL.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<QueryHistorySort>))]
public readonly partial record struct QueryHistorySort(string Value) : IStringEnum<QueryHistorySort>
{
    /// <summary><c>created_at</c></summary>
    public static QueryHistorySort CreatedAt { get; } = new("created_at");

    /// <summary><c>status</c></summary>
    public static QueryHistorySort Status { get; } = new("status");

    /// <summary><c>execution_time_ms</c></summary>
    public static QueryHistorySort ExecutionTimeMs { get; } = new("execution_time_ms");

    /// <summary><c>rows_returned</c></summary>
    public static QueryHistorySort RowsReturned { get; } = new("rows_returned");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created_at" or "status" or "execution_time_ms" or "rows_returned";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";

        /// <summary><c>status</c></summary>
        public const string Status = "status";

        /// <summary><c>execution_time_ms</c></summary>
        public const string ExecutionTimeMs = "execution_time_ms";

        /// <summary><c>rows_returned</c></summary>
        public const string RowsReturned = "rows_returned";
    }

    static QueryHistorySort IStringEnum<QueryHistorySort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator QueryHistorySort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
