// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Dump format. Declared by the caller rather than sniffed server-side; the
/// Job's pre-flight still checks the magic bytes and fails fast on a mismatch.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ManagedPostgresqlImportFormat>))]
public readonly partial record struct ManagedPostgresqlImportFormat(string Value)
    : IStringEnum<ManagedPostgresqlImportFormat>
{
    /// <summary><c>plain</c></summary>
    public static ManagedPostgresqlImportFormat Plain { get; } = new("plain");

    /// <summary><c>custom</c></summary>
    public static ManagedPostgresqlImportFormat Custom { get; } = new("custom");

    /// <summary><c>tar</c></summary>
    public static ManagedPostgresqlImportFormat Tar { get; } = new("tar");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "plain" or "custom" or "tar";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>plain</c></summary>
        public const string Plain = "plain";

        /// <summary><c>custom</c></summary>
        public const string Custom = "custom";

        /// <summary><c>tar</c></summary>
        public const string Tar = "tar";
    }

    static ManagedPostgresqlImportFormat IStringEnum<ManagedPostgresqlImportFormat>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ManagedPostgresqlImportFormat(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
