// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Finding severity, ordered so <c>&gt;=</c> means "at least as severe".
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Severity>))]
public readonly partial record struct Severity(string Value) : IStringEnum<Severity>
{
    /// <summary><c>unknown</c></summary>
    public static Severity Unknown { get; } = new("unknown");

    /// <summary><c>low</c></summary>
    public static Severity Low { get; } = new("low");

    /// <summary><c>medium</c></summary>
    public static Severity Medium { get; } = new("medium");

    /// <summary><c>high</c></summary>
    public static Severity High { get; } = new("high");

    /// <summary><c>critical</c></summary>
    public static Severity Critical { get; } = new("critical");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "unknown" or "low" or "medium" or "high" or "critical";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";

        /// <summary><c>low</c></summary>
        public const string Low = "low";

        /// <summary><c>medium</c></summary>
        public const string Medium = "medium";

        /// <summary><c>high</c></summary>
        public const string High = "high";

        /// <summary><c>critical</c></summary>
        public const string Critical = "critical";
    }

    static Severity IStringEnum<Severity>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Severity(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
