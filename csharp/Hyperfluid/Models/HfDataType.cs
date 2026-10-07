// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HfDataType>))]
public readonly partial record struct HfDataType(string Value) : IStringEnum<HfDataType>
{
    /// <summary><c>Int</c></summary>
    public static HfDataType Int { get; } = new("Int");

    /// <summary><c>String</c></summary>
    public static HfDataType String { get; } = new("String");

    /// <summary><c>Float</c></summary>
    public static HfDataType Float { get; } = new("Float");

    /// <summary><c>Double</c></summary>
    public static HfDataType Double { get; } = new("Double");

    /// <summary><c>Boolean</c></summary>
    public static HfDataType Boolean { get; } = new("Boolean");

    /// <summary><c>Date</c></summary>
    public static HfDataType Date { get; } = new("Date");

    /// <summary><c>Timestamp</c></summary>
    public static HfDataType Timestamp { get; } = new("Timestamp");

    /// <summary><c>StringArray</c></summary>
    public static HfDataType StringArray { get; } = new("StringArray");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "Int" or "String" or "Float" or "Double" or "Boolean" or "Date" or "Timestamp" or "StringArray";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Int</c></summary>
        public const string Int = "Int";

        /// <summary><c>String</c></summary>
        public const string String = "String";

        /// <summary><c>Float</c></summary>
        public const string Float = "Float";

        /// <summary><c>Double</c></summary>
        public const string Double = "Double";

        /// <summary><c>Boolean</c></summary>
        public const string Boolean = "Boolean";

        /// <summary><c>Date</c></summary>
        public const string Date = "Date";

        /// <summary><c>Timestamp</c></summary>
        public const string Timestamp = "Timestamp";

        /// <summary><c>StringArray</c></summary>
        public const string StringArray = "StringArray";
    }

    static HfDataType IStringEnum<HfDataType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HfDataType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
