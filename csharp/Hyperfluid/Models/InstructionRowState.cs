// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where an instruction stands, as its row says.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InstructionRowState>))]
public readonly partial record struct InstructionRowState(string Value) : IStringEnum<InstructionRowState>
{
    /// <summary><c>reading</c></summary>
    public static InstructionRowState Reading { get; } = new("reading");

    /// <summary><c>building</c></summary>
    public static InstructionRowState Building { get; } = new("building");

    /// <summary><c>proposed</c></summary>
    public static InstructionRowState Proposed { get; } = new("proposed");

    /// <summary><c>needs_choice</c></summary>
    public static InstructionRowState NeedsChoice { get; } = new("needs_choice");

    /// <summary><c>failed</c></summary>
    public static InstructionRowState Failed { get; } = new("failed");

    /// <summary><c>answered</c></summary>
    public static InstructionRowState Answered { get; } = new("answered");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "reading" or "building" or "proposed" or "needs_choice" or "failed" or "answered";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>reading</c></summary>
        public const string Reading = "reading";

        /// <summary><c>building</c></summary>
        public const string Building = "building";

        /// <summary><c>proposed</c></summary>
        public const string Proposed = "proposed";

        /// <summary><c>needs_choice</c></summary>
        public const string NeedsChoice = "needs_choice";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>answered</c></summary>
        public const string Answered = "answered";
    }

    static InstructionRowState IStringEnum<InstructionRowState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InstructionRowState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
