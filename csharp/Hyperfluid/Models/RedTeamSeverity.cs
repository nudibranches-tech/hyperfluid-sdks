// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The five-step scale of <c>report-schema.json</c>, ordered.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamSeverity>))]
public readonly partial record struct RedTeamSeverity(string Value) : IStringEnum<RedTeamSeverity>
{
    /// <summary><c>informational</c></summary>
    public static RedTeamSeverity Informational { get; } = new("informational");

    /// <summary><c>low</c></summary>
    public static RedTeamSeverity Low { get; } = new("low");

    /// <summary><c>medium</c></summary>
    public static RedTeamSeverity Medium { get; } = new("medium");

    /// <summary><c>high</c></summary>
    public static RedTeamSeverity High { get; } = new("high");

    /// <summary><c>critical</c></summary>
    public static RedTeamSeverity Critical { get; } = new("critical");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "informational" or "low" or "medium" or "high" or "critical";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>informational</c></summary>
        public const string Informational = "informational";

        /// <summary><c>low</c></summary>
        public const string Low = "low";

        /// <summary><c>medium</c></summary>
        public const string Medium = "medium";

        /// <summary><c>high</c></summary>
        public const string High = "high";

        /// <summary><c>critical</c></summary>
        public const string Critical = "critical";
    }

    static RedTeamSeverity IStringEnum<RedTeamSeverity>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamSeverity(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
