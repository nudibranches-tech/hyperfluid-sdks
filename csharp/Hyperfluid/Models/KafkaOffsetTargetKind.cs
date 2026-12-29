// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a reset moves the offsets to.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaOffsetTargetKind>))]
public readonly partial record struct KafkaOffsetTargetKind(string Value) : IStringEnum<KafkaOffsetTargetKind>
{
    /// <summary><c>earliest</c></summary>
    public static KafkaOffsetTargetKind Earliest { get; } = new("earliest");

    /// <summary><c>latest</c></summary>
    public static KafkaOffsetTargetKind Latest { get; } = new("latest");

    /// <summary><c>timestamp</c></summary>
    public static KafkaOffsetTargetKind Timestamp { get; } = new("timestamp");

    /// <summary><c>offset</c></summary>
    public static KafkaOffsetTargetKind Offset { get; } = new("offset");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "earliest" or "latest" or "timestamp" or "offset";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>earliest</c></summary>
        public const string Earliest = "earliest";

        /// <summary><c>latest</c></summary>
        public const string Latest = "latest";

        /// <summary><c>timestamp</c></summary>
        public const string Timestamp = "timestamp";

        /// <summary><c>offset</c></summary>
        public const string Offset = "offset";
    }

    static KafkaOffsetTargetKind IStringEnum<KafkaOffsetTargetKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaOffsetTargetKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
