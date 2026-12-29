// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The schema languages, lowercase on this API (the registry's own spelling is uppercase).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaSchemaType>))]
public readonly partial record struct KafkaSchemaType(string Value) : IStringEnum<KafkaSchemaType>
{
    /// <summary><c>avro</c></summary>
    public static KafkaSchemaType Avro { get; } = new("avro");

    /// <summary><c>protobuf</c></summary>
    public static KafkaSchemaType Protobuf { get; } = new("protobuf");

    /// <summary><c>json</c></summary>
    public static KafkaSchemaType Json { get; } = new("json");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "avro" or "protobuf" or "json";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>avro</c></summary>
        public const string Avro = "avro";

        /// <summary><c>protobuf</c></summary>
        public const string Protobuf = "protobuf";

        /// <summary><c>json</c></summary>
        public const string Json = "json";
    }

    static KafkaSchemaType IStringEnum<KafkaSchemaType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaSchemaType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
