// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of an instance's import history. A closed vocabulary:
/// the repository maps each variant to a fixed <c>ORDER BY</c> fragment, so caller
/// input never reaches the SQL. No <c>sort</c> keeps the default, newest import
/// first (<c>created_at</c> descending).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ManagedPostgresqlImportSort>))]
public readonly partial record struct ManagedPostgresqlImportSort(string Value)
    : IStringEnum<ManagedPostgresqlImportSort>
{
    /// <summary><c>file_name</c></summary>
    public static ManagedPostgresqlImportSort FileName { get; } = new("file_name");

    /// <summary><c>format</c></summary>
    public static ManagedPostgresqlImportSort Format { get; } = new("format");

    /// <summary><c>db_username</c></summary>
    public static ManagedPostgresqlImportSort DbUsername { get; } = new("db_username");

    /// <summary><c>phase</c></summary>
    public static ManagedPostgresqlImportSort Phase { get; } = new("phase");

    /// <summary><c>started_at</c></summary>
    public static ManagedPostgresqlImportSort StartedAt { get; } = new("started_at");

    /// <summary><c>duration</c></summary>
    public static ManagedPostgresqlImportSort Duration { get; } = new("duration");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "file_name" or "format" or "db_username" or "phase" or "started_at" or "duration";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>file_name</c></summary>
        public const string FileName = "file_name";

        /// <summary><c>format</c></summary>
        public const string Format = "format";

        /// <summary><c>db_username</c></summary>
        public const string DbUsername = "db_username";

        /// <summary><c>phase</c></summary>
        public const string Phase = "phase";

        /// <summary><c>started_at</c></summary>
        public const string StartedAt = "started_at";

        /// <summary><c>duration</c></summary>
        public const string Duration = "duration";
    }

    static ManagedPostgresqlImportSort IStringEnum<ManagedPostgresqlImportSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ManagedPostgresqlImportSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
