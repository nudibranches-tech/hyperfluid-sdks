// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who wrote a message of the session.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TranscriptRole>))]
public readonly partial record struct TranscriptRole(string Value) : IStringEnum<TranscriptRole>
{
    /// <summary><c>prompt</c></summary>
    public static TranscriptRole Prompt { get; } = new("prompt");

    /// <summary><c>builder</c></summary>
    public static TranscriptRole Builder { get; } = new("builder");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "prompt" or "builder";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>prompt</c></summary>
        public const string Prompt = "prompt";

        /// <summary><c>builder</c></summary>
        public const string Builder = "builder";
    }

    static TranscriptRole IStringEnum<TranscriptRole>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TranscriptRole(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
