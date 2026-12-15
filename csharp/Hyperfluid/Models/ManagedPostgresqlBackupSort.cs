// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of an instance's backup list. A closed vocabulary: the
/// repository maps each variant to a fixed <c>ORDER BY</c> fragment, so caller
/// input never reaches the SQL. No <c>sort</c> keeps the default, newest backup
/// first (<c>created_at</c> descending).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ManagedPostgresqlBackupSort>))]
public readonly partial record struct ManagedPostgresqlBackupSort(string Value)
    : IStringEnum<ManagedPostgresqlBackupSort>
{
    /// <summary><c>name</c></summary>
    public static ManagedPostgresqlBackupSort Name { get; } = new("name");

    /// <summary><c>phase</c></summary>
    public static ManagedPostgresqlBackupSort Phase { get; } = new("phase");

    /// <summary><c>started_at</c></summary>
    public static ManagedPostgresqlBackupSort StartedAt { get; } = new("started_at");

    /// <summary><c>duration</c></summary>
    public static ManagedPostgresqlBackupSort Duration { get; } = new("duration");

    /// <summary><c>size_bytes</c></summary>
    public static ManagedPostgresqlBackupSort SizeBytes { get; } = new("size_bytes");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "name" or "phase" or "started_at" or "duration" or "size_bytes";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>name</c></summary>
        public const string Name = "name";

        /// <summary><c>phase</c></summary>
        public const string Phase = "phase";

        /// <summary><c>started_at</c></summary>
        public const string StartedAt = "started_at";

        /// <summary><c>duration</c></summary>
        public const string Duration = "duration";

        /// <summary><c>size_bytes</c></summary>
        public const string SizeBytes = "size_bytes";
    }

    static ManagedPostgresqlBackupSort IStringEnum<ManagedPostgresqlBackupSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ManagedPostgresqlBackupSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
