// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DataOp>))]
public readonly partial record struct DataOp(string Value) : IStringEnum<DataOp>
{
    /// <summary><c>add_entity</c></summary>
    public static DataOp AddEntity { get; } = new("add_entity");

    /// <summary><c>add_field</c></summary>
    public static DataOp AddField { get; } = new("add_field");

    /// <summary><c>remove_field</c></summary>
    public static DataOp RemoveField { get; } = new("remove_field");

    /// <summary><c>retype_field</c></summary>
    public static DataOp RetypeField { get; } = new("retype_field");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "add_entity" or "add_field" or "remove_field" or "retype_field";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>add_entity</c></summary>
        public const string AddEntity = "add_entity";

        /// <summary><c>add_field</c></summary>
        public const string AddField = "add_field";

        /// <summary><c>remove_field</c></summary>
        public const string RemoveField = "remove_field";

        /// <summary><c>retype_field</c></summary>
        public const string RetypeField = "retype_field";
    }

    static DataOp IStringEnum<DataOp>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DataOp(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
