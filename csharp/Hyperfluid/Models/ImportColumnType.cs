// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The Trino type a column is created with.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ImportColumnType>))]
public readonly partial record struct ImportColumnType(string Value) : IStringEnum<ImportColumnType>
{
    /// <summary><c>varchar</c></summary>
    public static ImportColumnType Varchar { get; } = new("varchar");

    /// <summary><c>bigint</c></summary>
    public static ImportColumnType Bigint { get; } = new("bigint");

    /// <summary><c>double</c></summary>
    public static ImportColumnType Double { get; } = new("double");

    /// <summary><c>boolean</c></summary>
    public static ImportColumnType Boolean { get; } = new("boolean");

    /// <summary><c>date</c></summary>
    public static ImportColumnType Date { get; } = new("date");

    /// <summary><c>timestamp</c></summary>
    public static ImportColumnType Timestamp { get; } = new("timestamp");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "varchar" or "bigint" or "double" or "boolean" or "date" or "timestamp";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>varchar</c></summary>
        public const string Varchar = "varchar";

        /// <summary><c>bigint</c></summary>
        public const string Bigint = "bigint";

        /// <summary><c>double</c></summary>
        public const string Double = "double";

        /// <summary><c>boolean</c></summary>
        public const string Boolean = "boolean";

        /// <summary><c>date</c></summary>
        public const string Date = "date";

        /// <summary><c>timestamp</c></summary>
        public const string Timestamp = "timestamp";
    }

    static ImportColumnType IStringEnum<ImportColumnType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ImportColumnType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
