// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// CRI log stream a line was emitted on. Maps to a STATIC exact <c>stream:="…"</c>
/// LogsQL filter (the value comes from this closed enum, never user text).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LogStream>))]
public readonly partial record struct LogStream(string Value) : IStringEnum<LogStream>
{
    /// <summary><c>stdout</c></summary>
    public static LogStream Stdout { get; } = new("stdout");

    /// <summary><c>stderr</c></summary>
    public static LogStream Stderr { get; } = new("stderr");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "stdout" or "stderr";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>stdout</c></summary>
        public const string Stdout = "stdout";

        /// <summary><c>stderr</c></summary>
        public const string Stderr = "stderr";
    }

    static LogStream IStringEnum<LogStream>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LogStream(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
