// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ObservationState>))]
public readonly partial record struct ObservationState(string Value) : IStringEnum<ObservationState>
{
    /// <summary><c>none</c></summary>
    public static ObservationState None { get; } = new("none");

    /// <summary><c>matches</c></summary>
    public static ObservationState Matches { get; } = new("matches");

    /// <summary><c>drift</c></summary>
    public static ObservationState Drift { get; } = new("drift");

    /// <summary><c>missing</c></summary>
    public static ObservationState Missing { get; } = new("missing");

    /// <summary><c>unreadable</c></summary>
    public static ObservationState Unreadable { get; } = new("unreadable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "matches" or "drift" or "missing" or "unreadable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>matches</c></summary>
        public const string Matches = "matches";

        /// <summary><c>drift</c></summary>
        public const string Drift = "drift";

        /// <summary><c>missing</c></summary>
        public const string Missing = "missing";

        /// <summary><c>unreadable</c></summary>
        public const string Unreadable = "unreadable";
    }

    static ObservationState IStringEnum<ObservationState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ObservationState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
