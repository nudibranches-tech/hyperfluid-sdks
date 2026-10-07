// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of the saved-queries list. A closed vocabulary rather
/// than a free-text column name: the repository maps each variant to a fixed
/// <c>ORDER BY</c> fragment, so caller input never reaches the SQL string.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SavedQuerySort>))]
public readonly partial record struct SavedQuerySort(string Value) : IStringEnum<SavedQuerySort>
{
    /// <summary><c>next_run</c></summary>
    public static SavedQuerySort NextRun { get; } = new("next_run");

    /// <summary><c>last_run</c></summary>
    public static SavedQuerySort LastRun { get; } = new("last_run");

    /// <summary><c>title</c></summary>
    public static SavedQuerySort Title { get; } = new("title");

    /// <summary><c>failures</c></summary>
    public static SavedQuerySort Failures { get; } = new("failures");

    /// <summary><c>updated_at</c></summary>
    public static SavedQuerySort UpdatedAt { get; } = new("updated_at");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "next_run" or "last_run" or "title" or "failures" or "updated_at";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>next_run</c></summary>
        public const string NextRun = "next_run";

        /// <summary><c>last_run</c></summary>
        public const string LastRun = "last_run";

        /// <summary><c>title</c></summary>
        public const string Title = "title";

        /// <summary><c>failures</c></summary>
        public const string Failures = "failures";

        /// <summary><c>updated_at</c></summary>
        public const string UpdatedAt = "updated_at";
    }

    static SavedQuerySort IStringEnum<SavedQuerySort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SavedQuerySort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
