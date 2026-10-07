// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How to interpret the free-text <c>search</c> term (logs explorer).
/// </summary>
/// <remarks>
/// <para>
/// - <c>Text</c> (default): a case-insensitive SUBSTRING match. The term is
///   RE2-escaped so every metacharacter is literal — <c>health</c> matches
///   <c>GET /healthz</c>, <c>a.b</c> matches only a literal <c>a.b</c>.
/// - <c>Regex</c>: the term is a user-authored RE2 pattern, validated to compile
///   before it is embedded. Still forced case-insensitive (a power user can
///   override with an inline <c>(?-i)</c>).
/// </para>
/// <para>
/// Both modes render to the same <c>~"(?i)…"</c> LogsQL regex filter on <c>_msg</c>; the
/// only difference is whether the term is escaped (Text) or passed through
/// (Regex). The term is always wrapped in a length-capped, quote/backslash
/// escaped LogsQL string — never raw query syntax.
/// </para>
/// </remarks>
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
