// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How to interpret the free-text <c>search</c> term (logs explorer).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SearchMode>))]
public readonly partial record struct SearchMode(string Value) : IStringEnum<SearchMode>
{
    /// <summary><c>text</c></summary>
    public static SearchMode Text { get; } = new("text");

    /// <summary><c>regex</c></summary>
    public static SearchMode Regex { get; } = new("regex");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "text" or "regex";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>text</c></summary>
        public const string Text = "text";

        /// <summary><c>regex</c></summary>
        public const string Regex = "regex";
    }

    static SearchMode IStringEnum<SearchMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SearchMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
