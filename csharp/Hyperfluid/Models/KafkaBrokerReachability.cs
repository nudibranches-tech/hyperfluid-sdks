// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaBrokerReachability>))]
public readonly partial record struct KafkaBrokerReachability(string Value) : IStringEnum<KafkaBrokerReachability>
{
    /// <summary><c>reachable</c></summary>
    public static KafkaBrokerReachability Reachable { get; } = new("reachable");

    /// <summary><c>unreachable</c></summary>
    public static KafkaBrokerReachability Unreachable { get; } = new("unreachable");

    /// <summary><c>sleeping</c></summary>
    public static KafkaBrokerReachability Sleeping { get; } = new("sleeping");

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

    static KafkaBrokerReachability IStringEnum<KafkaBrokerReachability>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaBrokerReachability(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
