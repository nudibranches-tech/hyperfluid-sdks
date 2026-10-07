// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArchiveFileType>))]
public readonly partial record struct ArchiveFileType(string Value) : IStringEnum<ArchiveFileType>
{
    /// <summary><c>application/zip</c></summary>
    public static ArchiveFileType ApplicationZip { get; } = new("application/zip");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "application/zip";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>application/zip</c></summary>
        public const string ApplicationZip = "application/zip";
    }

    static ArchiveFileType IStringEnum<ArchiveFileType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArchiveFileType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
