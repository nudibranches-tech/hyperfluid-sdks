// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a traffic series of an edge counts.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TrafficScope>))]
public readonly partial record struct TrafficScope(string Value) : IStringEnum<TrafficScope>
{
    /// <summary><c>pair</c></summary>
    public static TrafficScope Pair { get; } = new("pair");

    /// <summary><c>source_to_world</c></summary>
    public static TrafficScope SourceToWorld { get; } = new("source_to_world");

    /// <summary><c>into_destination</c></summary>
    public static TrafficScope IntoDestination { get; } = new("into_destination");

    /// <summary><c>unsupported</c></summary>
    public static TrafficScope Unsupported { get; } = new("unsupported");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pair" or "source_to_world" or "into_destination" or "unsupported";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pair</c></summary>
        public const string Pair = "pair";

        /// <summary><c>source_to_world</c></summary>
        public const string SourceToWorld = "source_to_world";

        /// <summary><c>into_destination</c></summary>
        public const string IntoDestination = "into_destination";

        /// <summary><c>unsupported</c></summary>
        public const string Unsupported = "unsupported";
    }

    static TrafficScope IStringEnum<TrafficScope>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TrafficScope(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
