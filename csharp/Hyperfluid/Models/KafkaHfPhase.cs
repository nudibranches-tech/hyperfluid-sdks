// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The lifecycle of a client or an access row, as the platform reports it. <c>deleting</c> is also set
/// as soon as a user deletes it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaHfPhase>))]
public readonly partial record struct KafkaHfPhase(string Value) : IStringEnum<KafkaHfPhase>
{
    /// <summary><c>pending</c></summary>
    public static KafkaHfPhase Pending { get; } = new("pending");

    /// <summary><c>ready</c></summary>
    public static KafkaHfPhase Ready { get; } = new("ready");

    /// <summary><c>failed</c></summary>
    public static KafkaHfPhase Failed { get; } = new("failed");

    /// <summary><c>deleting</c></summary>
    public static KafkaHfPhase Deleting { get; } = new("deleting");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "ready" or "failed" or "deleting";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>deleting</c></summary>
        public const string Deleting = "deleting";
    }

    static KafkaHfPhase IStringEnum<KafkaHfPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaHfPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
