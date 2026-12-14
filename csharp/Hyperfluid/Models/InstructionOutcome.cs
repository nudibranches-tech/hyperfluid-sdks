// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What became of an instruction.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InstructionOutcome>))]
public readonly partial record struct InstructionOutcome(string Value) : IStringEnum<InstructionOutcome>
{
    /// <summary><c>building</c></summary>
    public static InstructionOutcome Building { get; } = new("building");

    /// <summary><c>proposed</c></summary>
    public static InstructionOutcome Proposed { get; } = new("proposed");

    /// <summary><c>needs_choice</c></summary>
    public static InstructionOutcome NeedsChoice { get; } = new("needs_choice");

    /// <summary><c>answered</c></summary>
    public static InstructionOutcome Answered { get; } = new("answered");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "building" or "proposed" or "needs_choice" or "answered";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>building</c></summary>
        public const string Building = "building";

        /// <summary><c>proposed</c></summary>
        public const string Proposed = "proposed";

        /// <summary><c>needs_choice</c></summary>
        public const string NeedsChoice = "needs_choice";

        /// <summary><c>answered</c></summary>
        public const string Answered = "answered";
    }

    static InstructionOutcome IStringEnum<InstructionOutcome>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InstructionOutcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
