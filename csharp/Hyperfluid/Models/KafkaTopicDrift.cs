// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaTopicDrift>))]
public readonly partial record struct KafkaTopicDrift(string Value) : IStringEnum<KafkaTopicDrift>
{
    /// <summary><c>in_sync</c></summary>
    public static KafkaTopicDrift InSync { get; } = new("in_sync");

    /// <summary><c>unmanaged</c></summary>
    public static KafkaTopicDrift Unmanaged { get; } = new("unmanaged");

    /// <summary><c>missing_on_broker</c></summary>
    public static KafkaTopicDrift MissingOnBroker { get; } = new("missing_on_broker");

    /// <summary><c>unknown</c></summary>
    public static KafkaTopicDrift Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "in_sync" or "unmanaged" or "missing_on_broker" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>in_sync</c></summary>
        public const string InSync = "in_sync";

        /// <summary><c>unmanaged</c></summary>
        public const string Unmanaged = "unmanaged";

        /// <summary><c>missing_on_broker</c></summary>
        public const string MissingOnBroker = "missing_on_broker";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static KafkaTopicDrift IStringEnum<KafkaTopicDrift>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaTopicDrift(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
