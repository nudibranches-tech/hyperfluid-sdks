// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a file's text is not shown.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeUnreadable>))]
public readonly partial record struct CodeUnreadable(string Value) : IStringEnum<CodeUnreadable>
{
    /// <summary><c>binary</c></summary>
    public static CodeUnreadable Binary { get; } = new("binary");

    /// <summary><c>too_large</c></summary>
    public static CodeUnreadable TooLarge { get; } = new("too_large");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "binary" or "too_large";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>binary</c></summary>
        public const string Binary = "binary";

        /// <summary><c>too_large</c></summary>
        public const string TooLarge = "too_large";
    }

    static CodeUnreadable IStringEnum<CodeUnreadable>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeUnreadable(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
