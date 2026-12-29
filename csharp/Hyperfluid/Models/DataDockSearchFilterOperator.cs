// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a filter compares a column to its value.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DataDockSearchFilterOperator>))]
public readonly partial record struct DataDockSearchFilterOperator(string Value)
    : IStringEnum<DataDockSearchFilterOperator>
{
    /// <summary><c>contains</c></summary>
    public static DataDockSearchFilterOperator Contains { get; } = new("contains");

    /// <summary><c>equals</c></summary>
    public static DataDockSearchFilterOperator EqualsValue { get; } = new("equals");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "contains" or "equals";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>contains</c></summary>
        public const string Contains = "contains";

        /// <summary><c>equals</c></summary>
        public const string EqualsValue = "equals";
    }

    static DataDockSearchFilterOperator IStringEnum<DataDockSearchFilterOperator>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DataDockSearchFilterOperator(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
