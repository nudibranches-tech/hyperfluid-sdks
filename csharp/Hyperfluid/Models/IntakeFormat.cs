// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The kind of file read.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<IntakeFormat>))]
public readonly partial record struct IntakeFormat(string Value) : IStringEnum<IntakeFormat>
{
    /// <summary><c>csv</c></summary>
    public static IntakeFormat Csv { get; } = new("csv");

    /// <summary><c>xlsx</c></summary>
    public static IntakeFormat Xlsx { get; } = new("xlsx");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "csv" or "xlsx";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>csv</c></summary>
        public const string Csv = "csv";

        /// <summary><c>xlsx</c></summary>
        public const string Xlsx = "xlsx";
    }

    static IntakeFormat IStringEnum<IntakeFormat>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator IntakeFormat(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
