// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the model read the instruction as.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InstructionKind>))]
public readonly partial record struct InstructionKind(string Value) : IStringEnum<InstructionKind>
{
    /// <summary><c>code</c></summary>
    public static InstructionKind Code { get; } = new("code");

    /// <summary><c>spec</c></summary>
    public static InstructionKind Spec { get; } = new("spec");

    /// <summary><c>screen</c></summary>
    public static InstructionKind Screen { get; } = new("screen");

    /// <summary><c>question</c></summary>
    public static InstructionKind Question { get; } = new("question");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "code" or "spec" or "screen" or "question";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>code</c></summary>
        public const string Code = "code";

        /// <summary><c>spec</c></summary>
        public const string Spec = "spec";

        /// <summary><c>screen</c></summary>
        public const string Screen = "screen";

        /// <summary><c>question</c></summary>
        public const string Question = "question";
    }

    static InstructionKind IStringEnum<InstructionKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InstructionKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
