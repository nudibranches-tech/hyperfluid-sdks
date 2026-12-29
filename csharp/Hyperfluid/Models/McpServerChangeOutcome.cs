// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which of the two records of a change this is.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpServerChangeOutcome>))]
public readonly partial record struct McpServerChangeOutcome(string Value) : IStringEnum<McpServerChangeOutcome>
{
    /// <summary><c>attempted</c></summary>
    public static McpServerChangeOutcome Attempted { get; } = new("attempted");

    /// <summary><c>failed</c></summary>
    public static McpServerChangeOutcome Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "attempted" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>attempted</c></summary>
        public const string Attempted = "attempted";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static McpServerChangeOutcome IStringEnum<McpServerChangeOutcome>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpServerChangeOutcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
