// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaValueEncoding>))]
public readonly partial record struct KafkaValueEncoding(string Value) : IStringEnum<KafkaValueEncoding>
{
    /// <summary><c>utf8</c></summary>
    public static KafkaValueEncoding Utf8 { get; } = new("utf8");

    /// <summary><c>json</c></summary>
    public static KafkaValueEncoding Json { get; } = new("json");

    /// <summary><c>base64</c></summary>
    public static KafkaValueEncoding Base64 { get; } = new("base64");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "utf8" or "json" or "base64";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>utf8</c></summary>
        public const string Utf8 = "utf8";

        /// <summary><c>json</c></summary>
        public const string Json = "json";

        /// <summary><c>base64</c></summary>
        public const string Base64 = "base64";
    }

    static KafkaValueEncoding IStringEnum<KafkaValueEncoding>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaValueEncoding(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
