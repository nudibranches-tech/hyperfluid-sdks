// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The host's video encoder.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BluewarpCodecState>))]
public readonly partial record struct BluewarpCodecState(string Value) : IStringEnum<BluewarpCodecState>
{
    /// <summary><c>available</c></summary>
    public static BluewarpCodecState Available { get; } = new("available");

    /// <summary><c>unavailable</c></summary>
    public static BluewarpCodecState Unavailable { get; } = new("unavailable");

    /// <summary><c>loading</c></summary>
    public static BluewarpCodecState Loading { get; } = new("loading");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "available" or "unavailable" or "loading";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>available</c></summary>
        public const string Available = "available";

        /// <summary><c>unavailable</c></summary>
        public const string Unavailable = "unavailable";

        /// <summary><c>loading</c></summary>
        public const string Loading = "loading";
    }

    static BluewarpCodecState IStringEnum<BluewarpCodecState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BluewarpCodecState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
