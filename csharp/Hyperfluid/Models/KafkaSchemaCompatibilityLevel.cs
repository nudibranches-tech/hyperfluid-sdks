// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaSchemaCompatibilityLevel>))]
public readonly partial record struct KafkaSchemaCompatibilityLevel(string Value)
    : IStringEnum<KafkaSchemaCompatibilityLevel>
{
    /// <summary><c>BACKWARD</c></summary>
    public static KafkaSchemaCompatibilityLevel Backward { get; } = new("BACKWARD");

    /// <summary><c>BACKWARD_TRANSITIVE</c></summary>
    public static KafkaSchemaCompatibilityLevel BackwardTransitive { get; } = new("BACKWARD_TRANSITIVE");

    /// <summary><c>FORWARD</c></summary>
    public static KafkaSchemaCompatibilityLevel Forward { get; } = new("FORWARD");

    /// <summary><c>FORWARD_TRANSITIVE</c></summary>
    public static KafkaSchemaCompatibilityLevel ForwardTransitive { get; } = new("FORWARD_TRANSITIVE");

    /// <summary><c>FULL</c></summary>
    public static KafkaSchemaCompatibilityLevel Full { get; } = new("FULL");

    /// <summary><c>FULL_TRANSITIVE</c></summary>
    public static KafkaSchemaCompatibilityLevel FullTransitive { get; } = new("FULL_TRANSITIVE");

    /// <summary><c>NONE</c></summary>
    public static KafkaSchemaCompatibilityLevel None { get; } = new("NONE");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "BACKWARD"
                or "BACKWARD_TRANSITIVE"
                or "FORWARD"
                or "FORWARD_TRANSITIVE"
                or "FULL"
                or "FULL_TRANSITIVE"
                or "NONE";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>BACKWARD</c></summary>
        public const string Backward = "BACKWARD";

        /// <summary><c>BACKWARD_TRANSITIVE</c></summary>
        public const string BackwardTransitive = "BACKWARD_TRANSITIVE";

        /// <summary><c>FORWARD</c></summary>
        public const string Forward = "FORWARD";

        /// <summary><c>FORWARD_TRANSITIVE</c></summary>
        public const string ForwardTransitive = "FORWARD_TRANSITIVE";

        /// <summary><c>FULL</c></summary>
        public const string Full = "FULL";

        /// <summary><c>FULL_TRANSITIVE</c></summary>
        public const string FullTransitive = "FULL_TRANSITIVE";

        /// <summary><c>NONE</c></summary>
        public const string None = "NONE";
    }

    static KafkaSchemaCompatibilityLevel IStringEnum<KafkaSchemaCompatibilityLevel>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaSchemaCompatibilityLevel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
