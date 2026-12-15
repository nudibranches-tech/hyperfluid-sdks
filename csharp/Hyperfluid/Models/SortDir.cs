// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Direction of a list's <c>sort</c> column, sent as the <c>dir</c> query parameter.
/// A list ignores it when no <c>sort</c> is given.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SortDir>))]
public readonly partial record struct SortDir(string Value) : IStringEnum<SortDir>
{
    /// <summary><c>asc</c></summary>
    public static SortDir Asc { get; } = new("asc");

    /// <summary><c>desc</c></summary>
    public static SortDir Desc { get; } = new("desc");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "asc" or "desc";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>asc</c></summary>
        public const string Asc = "asc";

        /// <summary><c>desc</c></summary>
        public const string Desc = "desc";
    }

    static SortDir IStringEnum<SortDir>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SortDir(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
