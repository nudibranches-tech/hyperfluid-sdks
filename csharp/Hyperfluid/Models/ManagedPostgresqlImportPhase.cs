// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Lifecycle phase of an import. <c>Downloading</c> / <c>Restoring</c> are read off the
/// Job pod's init (<c>fetch</c>) vs main (<c>restore</c>) container state.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ManagedPostgresqlImportPhase>))]
public readonly partial record struct ManagedPostgresqlImportPhase(string Value)
    : IStringEnum<ManagedPostgresqlImportPhase>
{
    /// <summary><c>Pending</c></summary>
    public static ManagedPostgresqlImportPhase Pending { get; } = new("Pending");

    /// <summary><c>Downloading</c></summary>
    public static ManagedPostgresqlImportPhase Downloading { get; } = new("Downloading");

    /// <summary><c>Restoring</c></summary>
    public static ManagedPostgresqlImportPhase Restoring { get; } = new("Restoring");

    /// <summary><c>Completed</c></summary>
    public static ManagedPostgresqlImportPhase Completed { get; } = new("Completed");

    /// <summary><c>Failed</c></summary>
    public static ManagedPostgresqlImportPhase Failed { get; } = new("Failed");

    /// <summary><c>Deleting</c></summary>
    public static ManagedPostgresqlImportPhase Deleting { get; } = new("Deleting");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Pending" or "Downloading" or "Restoring" or "Completed" or "Failed" or "Deleting";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Pending</c></summary>
        public const string Pending = "Pending";

        /// <summary><c>Downloading</c></summary>
        public const string Downloading = "Downloading";

        /// <summary><c>Restoring</c></summary>
        public const string Restoring = "Restoring";

        /// <summary><c>Completed</c></summary>
        public const string Completed = "Completed";

        /// <summary><c>Failed</c></summary>
        public const string Failed = "Failed";

        /// <summary><c>Deleting</c></summary>
        public const string Deleting = "Deleting";
    }

    static ManagedPostgresqlImportPhase IStringEnum<ManagedPostgresqlImportPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ManagedPostgresqlImportPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
