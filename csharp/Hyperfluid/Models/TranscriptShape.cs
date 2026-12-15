// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which stored shape a transcript has.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TranscriptShape>))]
public readonly partial record struct TranscriptShape(string Value) : IStringEnum<TranscriptShape>
{
    /// <summary><c>parts</c></summary>
    public static TranscriptShape Parts { get; } = new("parts");

    /// <summary><c>code</c></summary>
    public static TranscriptShape Code { get; } = new("code");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "parts" or "code";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>parts</c></summary>
        public const string Parts = "parts";

        /// <summary><c>code</c></summary>
        public const string Code = "code";
    }

    static TranscriptShape IStringEnum<TranscriptShape>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TranscriptShape(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
