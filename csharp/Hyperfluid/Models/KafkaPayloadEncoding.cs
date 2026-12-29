// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaPayloadEncoding>))]
public readonly partial record struct KafkaPayloadEncoding(string Value) : IStringEnum<KafkaPayloadEncoding>
{
    /// <summary><c>utf8</c></summary>
    public static KafkaPayloadEncoding Utf8 { get; } = new("utf8");

    /// <summary><c>json</c></summary>
    public static KafkaPayloadEncoding Json { get; } = new("json");

    /// <summary><c>avro</c></summary>
    public static KafkaPayloadEncoding Avro { get; } = new("avro");

    /// <summary><c>protobuf</c></summary>
    public static KafkaPayloadEncoding Protobuf { get; } = new("protobuf");

    /// <summary><c>json_schema</c></summary>
    public static KafkaPayloadEncoding JsonSchema { get; } = new("json_schema");

    /// <summary><c>base64</c></summary>
    public static KafkaPayloadEncoding Base64 { get; } = new("base64");

    /// <summary><c>null</c></summary>
    public static KafkaPayloadEncoding Null { get; } = new("null");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "utf8" or "json" or "avro" or "protobuf" or "json_schema" or "base64" or "null";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>utf8</c></summary>
        public const string Utf8 = "utf8";

        /// <summary><c>json</c></summary>
        public const string Json = "json";

        /// <summary><c>avro</c></summary>
        public const string Avro = "avro";

        /// <summary><c>protobuf</c></summary>
        public const string Protobuf = "protobuf";

        /// <summary><c>json_schema</c></summary>
        public const string JsonSchema = "json_schema";

        /// <summary><c>base64</c></summary>
        public const string Base64 = "base64";

        /// <summary><c>null</c></summary>
        public const string Null = "null";
    }

    static KafkaPayloadEncoding IStringEnum<KafkaPayloadEncoding>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaPayloadEncoding(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
