// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The type of model being served.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ModelType>))]
public readonly partial record struct ModelType(string Value) : IStringEnum<ModelType>
{
    /// <summary><c>generation</c></summary>
    public static ModelType Generation { get; } = new("generation");

    /// <summary><c>embedding</c></summary>
    public static ModelType Embedding { get; } = new("embedding");

    /// <summary><c>ocr</c></summary>
    public static ModelType Ocr { get; } = new("ocr");

    /// <summary><c>decision</c></summary>
    public static ModelType Decision { get; } = new("decision");

    /// <summary><c>transcription</c></summary>
    public static ModelType Transcription { get; } = new("transcription");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "generation" or "embedding" or "ocr" or "decision" or "transcription";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>generation</c></summary>
        public const string Generation = "generation";

        /// <summary><c>embedding</c></summary>
        public const string Embedding = "embedding";

        /// <summary><c>ocr</c></summary>
        public const string Ocr = "ocr";

        /// <summary><c>decision</c></summary>
        public const string Decision = "decision";

        /// <summary><c>transcription</c></summary>
        public const string Transcription = "transcription";
    }

    static ModelType IStringEnum<ModelType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ModelType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
