// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the availability chart has anything to show.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AvailabilityState>))]
public readonly partial record struct AvailabilityState(string Value) : IStringEnum<AvailabilityState>
{
    /// <summary><c>ok</c></summary>
    public static AvailabilityState Ok { get; } = new("ok");

    /// <summary><c>no_capacity_data</c></summary>
    public static AvailabilityState NoCapacityData { get; } = new("no_capacity_data");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ok" or "no_capacity_data";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ok</c></summary>
        public const string Ok = "ok";

        /// <summary><c>no_capacity_data</c></summary>
        public const string NoCapacityData = "no_capacity_data";
    }

    static AvailabilityState IStringEnum<AvailabilityState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AvailabilityState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
