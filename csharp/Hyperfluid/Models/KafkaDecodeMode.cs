// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the payloads of a read are decoded.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaDecodeMode>))]
public readonly partial record struct KafkaDecodeMode(string Value) : IStringEnum<KafkaDecodeMode>
{
    /// <summary><c>auto</c></summary>
    public static KafkaDecodeMode Auto { get; } = new("auto");

    /// <summary><c>utf8</c></summary>
    public static KafkaDecodeMode Utf8 { get; } = new("utf8");

    /// <summary><c>json</c></summary>
    public static KafkaDecodeMode Json { get; } = new("json");

    /// <summary><c>schema_registry</c></summary>
    public static KafkaDecodeMode SchemaRegistry { get; } = new("schema_registry");

    /// <summary><c>base64</c></summary>
    public static KafkaDecodeMode Base64 { get; } = new("base64");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "auto" or "utf8" or "json" or "schema_registry" or "base64";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>auto</c></summary>
        public const string Auto = "auto";

        /// <summary><c>utf8</c></summary>
        public const string Utf8 = "utf8";

        /// <summary><c>json</c></summary>
        public const string Json = "json";

        /// <summary><c>schema_registry</c></summary>
        public const string SchemaRegistry = "schema_registry";

        /// <summary><c>base64</c></summary>
        public const string Base64 = "base64";
    }

    static KafkaDecodeMode IStringEnum<KafkaDecodeMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaDecodeMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
