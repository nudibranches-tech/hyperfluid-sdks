// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The two presets of a catalog: they choose its default approval rules and release mode.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Preset>))]
public readonly partial record struct Preset(string Value) : IStringEnum<Preset>
{
    /// <summary><c>organisation</c></summary>
    public static Preset Organisation { get; } = new("organisation");

    /// <summary><c>solo</c></summary>
    public static Preset Solo { get; } = new("solo");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "organisation" or "solo";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>organisation</c></summary>
        public const string Organisation = "organisation";

        /// <summary><c>solo</c></summary>
        public const string Solo = "solo";
    }

    static Preset IStringEnum<Preset>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Preset(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
