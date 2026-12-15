// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where an instruction stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InstructionState>))]
public readonly partial record struct InstructionState(string Value) : IStringEnum<InstructionState>
{
    /// <summary><c>reading</c></summary>
    public static InstructionState Reading { get; } = new("reading");

    /// <summary><c>needs_choice</c></summary>
    public static InstructionState NeedsChoice { get; } = new("needs_choice");

    /// <summary><c>proposed</c></summary>
    public static InstructionState Proposed { get; } = new("proposed");

    /// <summary><c>kept</c></summary>
    public static InstructionState Kept { get; } = new("kept");

    /// <summary><c>dropped</c></summary>
    public static InstructionState Dropped { get; } = new("dropped");

    /// <summary><c>working</c></summary>
    public static InstructionState Working { get; } = new("working");

    /// <summary><c>done</c></summary>
    public static InstructionState Done { get; } = new("done");

    /// <summary><c>failed</c></summary>
    public static InstructionState Failed { get; } = new("failed");

    /// <summary><c>stopped</c></summary>
    public static InstructionState Stopped { get; } = new("stopped");

    /// <summary><c>answered</c></summary>
    public static InstructionState Answered { get; } = new("answered");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "reading"
                or "needs_choice"
                or "proposed"
                or "kept"
                or "dropped"
                or "working"
                or "done"
                or "failed"
                or "stopped"
                or "answered";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>reading</c></summary>
        public const string Reading = "reading";

        /// <summary><c>needs_choice</c></summary>
        public const string NeedsChoice = "needs_choice";

        /// <summary><c>proposed</c></summary>
        public const string Proposed = "proposed";

        /// <summary><c>kept</c></summary>
        public const string Kept = "kept";

        /// <summary><c>dropped</c></summary>
        public const string Dropped = "dropped";

        /// <summary><c>working</c></summary>
        public const string Working = "working";

        /// <summary><c>done</c></summary>
        public const string Done = "done";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>stopped</c></summary>
        public const string Stopped = "stopped";

        /// <summary><c>answered</c></summary>
        public const string Answered = "answered";
    }

    static InstructionState IStringEnum<InstructionState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InstructionState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
