// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the backup was user-initiated or produced by a scheduled run that
/// the operator adopted. Mirrored into the DB column <c>origin</c> (VARCHAR(16)
/// with a CHECK constraint on the same vocabulary) and into the OpenAPI spec
/// as an <c>enum</c>, so every consumer (operator via progenitor, frontend via
/// hey-api, SDK users) sees the same closed set.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BackupOrigin>))]
public readonly partial record struct BackupOrigin(string Value) : IStringEnum<BackupOrigin>
{
    /// <summary><c>manual</c></summary>
    public static BackupOrigin Manual { get; } = new("manual");

    /// <summary><c>scheduled</c></summary>
    public static BackupOrigin Scheduled { get; } = new("scheduled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "manual" or "scheduled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>manual</c></summary>
        public const string Manual = "manual";

        /// <summary><c>scheduled</c></summary>
        public const string Scheduled = "scheduled";
    }

    static BackupOrigin IStringEnum<BackupOrigin>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BackupOrigin(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
