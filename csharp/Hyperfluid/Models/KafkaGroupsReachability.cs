// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the brokers answered. A list answers 200 with it set, instead of failing.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaGroupsReachability>))]
public readonly partial record struct KafkaGroupsReachability(string Value) : IStringEnum<KafkaGroupsReachability>
{
    /// <summary><c>reachable</c></summary>
    public static KafkaGroupsReachability Reachable { get; } = new("reachable");

    /// <summary><c>unreachable</c></summary>
    public static KafkaGroupsReachability Unreachable { get; } = new("unreachable");

    /// <summary><c>sleeping</c></summary>
    public static KafkaGroupsReachability Sleeping { get; } = new("sleeping");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "reachable" or "unreachable" or "sleeping";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>reachable</c></summary>
        public const string Reachable = "reachable";

        /// <summary><c>unreachable</c></summary>
        public const string Unreachable = "unreachable";

        /// <summary><c>sleeping</c></summary>
        public const string Sleeping = "sleeping";
    }

    static KafkaGroupsReachability IStringEnum<KafkaGroupsReachability>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaGroupsReachability(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
