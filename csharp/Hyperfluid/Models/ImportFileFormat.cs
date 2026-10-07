// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The file format, as the API names it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ImportFileFormat>))]
public readonly partial record struct ImportFileFormat(string Value) : IStringEnum<ImportFileFormat>
{
    /// <summary><c>csv</c></summary>
    public static ImportFileFormat Csv { get; } = new("csv");

    /// <summary><c>xlsx</c></summary>
    public static ImportFileFormat Xlsx { get; } = new("xlsx");

    /// <summary><c>xlsb</c></summary>
    public static ImportFileFormat Xlsb { get; } = new("xlsb");

    /// <summary><c>xls</c></summary>
    public static ImportFileFormat Xls { get; } = new("xls");

    /// <summary><c>ods</c></summary>
    public static ImportFileFormat Ods { get; } = new("ods");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "csv" or "xlsx" or "xlsb" or "xls" or "ods";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>csv</c></summary>
        public const string Csv = "csv";

        /// <summary><c>xlsx</c></summary>
        public const string Xlsx = "xlsx";

        /// <summary><c>xlsb</c></summary>
        public const string Xlsb = "xlsb";

        /// <summary><c>xls</c></summary>
        public const string Xls = "xls";

        /// <summary><c>ods</c></summary>
        public const string Ods = "ods";
    }

    static ImportFileFormat IStringEnum<ImportFileFormat>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ImportFileFormat(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
