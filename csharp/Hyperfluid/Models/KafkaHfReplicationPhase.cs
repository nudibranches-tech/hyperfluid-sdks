// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The phase of a replication, as the platform reports it. The row is <c>deleting</c> from the user
/// DELETE until the platform's cleanup removes it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaHfReplicationPhase>))]
public readonly partial record struct KafkaHfReplicationPhase(string Value) : IStringEnum<KafkaHfReplicationPhase>
{
    /// <summary><c>pending</c></summary>
    public static KafkaHfReplicationPhase Pending { get; } = new("pending");

    /// <summary><c>running</c></summary>
    public static KafkaHfReplicationPhase Running { get; } = new("running");

    /// <summary><c>failed</c></summary>
    public static KafkaHfReplicationPhase Failed { get; } = new("failed");

    /// <summary><c>deleting</c></summary>
    public static KafkaHfReplicationPhase Deleting { get; } = new("deleting");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "running" or "failed" or "deleting";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>deleting</c></summary>
        public const string Deleting = "deleting";
    }

    static KafkaHfReplicationPhase IStringEnum<KafkaHfReplicationPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaHfReplicationPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
