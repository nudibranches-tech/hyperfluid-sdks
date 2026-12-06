// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How sure the agent is of the cause it found.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InvestigationConfidence>))]
public readonly partial record struct InvestigationConfidence(string Value) : IStringEnum<InvestigationConfidence>
{
    /// <summary><c>high</c></summary>
    public static InvestigationConfidence High { get; } = new("high");

    /// <summary><c>medium</c></summary>
    public static InvestigationConfidence Medium { get; } = new("medium");

    /// <summary><c>low</c></summary>
    public static InvestigationConfidence Low { get; } = new("low");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "high" or "medium" or "low";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>high</c></summary>
        public const string High = "high";

        /// <summary><c>medium</c></summary>
        public const string Medium = "medium";

        /// <summary><c>low</c></summary>
        public const string Low = "low";
    }

    static InvestigationConfidence IStringEnum<InvestigationConfidence>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InvestigationConfidence(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
