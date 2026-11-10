// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A decision API a serving exposes (<c>docs/architecture/decision-models.md</c> §3).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DecisionSurface>))]
public readonly partial record struct DecisionSurface(string Value) : IStringEnum<DecisionSurface>
{
    /// <summary><c>systemone</c></summary>
    public static DecisionSurface Systemone { get; } = new("systemone");

    /// <summary><c>score</c></summary>
    public static DecisionSurface Score { get; } = new("score");

    /// <summary><c>chat-logprobs</c></summary>
    public static DecisionSurface ChatLogprobs { get; } = new("chat-logprobs");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "systemone" or "score" or "chat-logprobs";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>systemone</c></summary>
        public const string Systemone = "systemone";

        /// <summary><c>score</c></summary>
        public const string Score = "score";

        /// <summary><c>chat-logprobs</c></summary>
        public const string ChatLogprobs = "chat-logprobs";
    }

    static DecisionSurface IStringEnum<DecisionSurface>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DecisionSurface(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
