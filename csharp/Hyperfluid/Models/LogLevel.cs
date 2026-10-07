// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Log severity filter (ADR-0020, Decision 3).
/// </summary>
/// <remarks>
/// Maps to a STATIC LogsQL clause (see <c>logsql::level_clause</c>) — it never
/// interpolates user text, so it adds zero injection surface. The mapping is a
/// case-insensitive prefix-token heuristic over the unstructured message text
/// (platform binaries do not emit structured levels — see the ADR non-goals),
/// so false positives (a line merely containing the word "error") are accepted.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LogLevel>))]
public readonly partial record struct LogLevel(string Value) : IStringEnum<LogLevel>
{
    /// <summary><c>error</c></summary>
    public static LogLevel Error { get; } = new("error");

    /// <summary><c>warn</c></summary>
    public static LogLevel Warn { get; } = new("warn");

    /// <summary><c>info</c></summary>
    public static LogLevel Info { get; } = new("info");

    /// <summary><c>debug</c></summary>
    public static LogLevel Debug { get; } = new("debug");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "error" or "warn" or "info" or "debug";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>error</c></summary>
        public const string Error = "error";

        /// <summary><c>warn</c></summary>
        public const string Warn = "warn";

        /// <summary><c>info</c></summary>
        public const string Info = "info";

        /// <summary><c>debug</c></summary>
        public const string Debug = "debug";
    }

    static LogLevel IStringEnum<LogLevel>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LogLevel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
