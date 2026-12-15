// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FieldKind>))]
public readonly partial record struct FieldKind(string Value) : IStringEnum<FieldKind>
{
    /// <summary><c>string</c></summary>
    public static FieldKind String { get; } = new("string");

    /// <summary><c>text</c></summary>
    public static FieldKind Text { get; } = new("text");

    /// <summary><c>integer</c></summary>
    public static FieldKind Integer { get; } = new("integer");

    /// <summary><c>number</c></summary>
    public static FieldKind Number { get; } = new("number");

    /// <summary><c>boolean</c></summary>
    public static FieldKind Boolean { get; } = new("boolean");

    /// <summary><c>date</c></summary>
    public static FieldKind Date { get; } = new("date");

    /// <summary><c>datetime</c></summary>
    public static FieldKind Datetime { get; } = new("datetime");

    /// <summary><c>enum</c></summary>
    public static FieldKind Enum { get; } = new("enum");

    /// <summary><c>ref</c></summary>
    public static FieldKind Ref { get; } = new("ref");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "string" or "text" or "integer" or "number" or "boolean" or "date" or "datetime" or "enum" or "ref";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>string</c></summary>
        public const string String = "string";

        /// <summary><c>text</c></summary>
        public const string Text = "text";

        /// <summary><c>integer</c></summary>
        public const string Integer = "integer";

        /// <summary><c>number</c></summary>
        public const string Number = "number";

        /// <summary><c>boolean</c></summary>
        public const string Boolean = "boolean";

        /// <summary><c>date</c></summary>
        public const string Date = "date";

        /// <summary><c>datetime</c></summary>
        public const string Datetime = "datetime";

        /// <summary><c>enum</c></summary>
        public const string Enum = "enum";

        /// <summary><c>ref</c></summary>
        public const string Ref = "ref";
    }

    static FieldKind IStringEnum<FieldKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FieldKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
