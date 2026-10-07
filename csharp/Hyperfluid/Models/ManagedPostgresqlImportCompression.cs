// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Compression wrapped around the dump. Absent means <c>none</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ManagedPostgresqlImportCompression>))]
public readonly partial record struct ManagedPostgresqlImportCompression(string Value)
    : IStringEnum<ManagedPostgresqlImportCompression>
{
    /// <summary><c>none</c></summary>
    public static ManagedPostgresqlImportCompression None { get; } = new("none");

    /// <summary><c>gzip</c></summary>
    public static ManagedPostgresqlImportCompression Gzip { get; } = new("gzip");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "gzip";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>gzip</c></summary>
        public const string Gzip = "gzip";
    }

    static ManagedPostgresqlImportCompression IStringEnum<ManagedPostgresqlImportCompression>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ManagedPostgresqlImportCompression(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
