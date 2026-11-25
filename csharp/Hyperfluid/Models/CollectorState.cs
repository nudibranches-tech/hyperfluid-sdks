// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the map can be trusted to be complete.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CollectorState>))]
public readonly partial record struct CollectorState(string Value) : IStringEnum<CollectorState>
{
    /// <summary><c>healthy</c></summary>
    public static CollectorState Healthy { get; } = new("healthy");

    /// <summary><c>disabled</c></summary>
    public static CollectorState Disabled { get; } = new("disabled");

    /// <summary><c>pending</c></summary>
    public static CollectorState Pending { get; } = new("pending");

    /// <summary><c>unavailable</c></summary>
    public static CollectorState Unavailable { get; } = new("unavailable");

    /// <summary><c>stale</c></summary>
    public static CollectorState Stale { get; } = new("stale");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "healthy" or "disabled" or "pending" or "unavailable" or "stale";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>healthy</c></summary>
        public const string Healthy = "healthy";

        /// <summary><c>disabled</c></summary>
        public const string Disabled = "disabled";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>unavailable</c></summary>
        public const string Unavailable = "unavailable";

        /// <summary><c>stale</c></summary>
        public const string Stale = "stale";
    }

    static CollectorState IStringEnum<CollectorState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CollectorState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
