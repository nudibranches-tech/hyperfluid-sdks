// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaTimestampType>))]
public readonly partial record struct KafkaTimestampType(string Value) : IStringEnum<KafkaTimestampType>
{
    /// <summary><c>create_time</c></summary>
    public static KafkaTimestampType CreateTime { get; } = new("create_time");

    /// <summary><c>log_append_time</c></summary>
    public static KafkaTimestampType LogAppendTime { get; } = new("log_append_time");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "create_time" or "log_append_time";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>create_time</c></summary>
        public const string CreateTime = "create_time";

        /// <summary><c>log_append_time</c></summary>
        public const string LogAppendTime = "log_append_time";
    }

    static KafkaTimestampType IStringEnum<KafkaTimestampType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaTimestampType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
