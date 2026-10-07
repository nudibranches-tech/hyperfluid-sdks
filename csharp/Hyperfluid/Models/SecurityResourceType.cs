// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Type of resource being accessed.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecurityResourceType>))]
public readonly partial record struct SecurityResourceType(string Value) : IStringEnum<SecurityResourceType>
{
    /// <summary><c>catalog</c></summary>
    public static SecurityResourceType Catalog { get; } = new("catalog");

    /// <summary><c>schema</c></summary>
    public static SecurityResourceType Schema { get; } = new("schema");

    /// <summary><c>table</c></summary>
    public static SecurityResourceType Table { get; } = new("table");

    /// <summary><c>column</c></summary>
    public static SecurityResourceType Column { get; } = new("column");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "catalog" or "schema" or "table" or "column";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>catalog</c></summary>
        public const string Catalog = "catalog";

        /// <summary><c>schema</c></summary>
        public const string Schema = "schema";

        /// <summary><c>table</c></summary>
        public const string Table = "table";

        /// <summary><c>column</c></summary>
        public const string Column = "column";
    }

    static SecurityResourceType IStringEnum<SecurityResourceType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecurityResourceType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
