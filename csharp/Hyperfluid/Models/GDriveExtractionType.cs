// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Extraction step type for the GDrive connector
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<GDriveExtractionType>))]
public readonly partial record struct GDriveExtractionType(string Value) : IStringEnum<GDriveExtractionType>
{
    /// <summary><c>omnifeed</c></summary>
    public static GDriveExtractionType Omnifeed { get; } = new("omnifeed");

    /// <summary><c>pdfeed</c></summary>
    public static GDriveExtractionType Pdfeed { get; } = new("pdfeed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "omnifeed" or "pdfeed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>omnifeed</c></summary>
        public const string Omnifeed = "omnifeed";

        /// <summary><c>pdfeed</c></summary>
        public const string Pdfeed = "pdfeed";
    }

    static GDriveExtractionType IStringEnum<GDriveExtractionType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator GDriveExtractionType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
