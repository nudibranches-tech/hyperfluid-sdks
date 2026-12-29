// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaPatternTypeDto>))]
public readonly partial record struct KafkaPatternTypeDto(string Value) : IStringEnum<KafkaPatternTypeDto>
{
    /// <summary><c>literal</c></summary>
    public static KafkaPatternTypeDto Literal { get; } = new("literal");

    /// <summary><c>prefixed</c></summary>
    public static KafkaPatternTypeDto Prefixed { get; } = new("prefixed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "literal" or "prefixed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>literal</c></summary>
        public const string Literal = "literal";

        /// <summary><c>prefixed</c></summary>
        public const string Prefixed = "prefixed";
    }

    static KafkaPatternTypeDto IStringEnum<KafkaPatternTypeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaPatternTypeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
