// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>previews:</c> of an attached resource: what a Spec says its Previews get of it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PreviewsChoice>))]
public readonly partial record struct PreviewsChoice(string Value) : IStringEnum<PreviewsChoice>
{
    /// <summary><c>shared</c></summary>
    public static PreviewsChoice Shared { get; } = new("shared");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "shared";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>shared</c></summary>
        public const string Shared = "shared";
    }

    static PreviewsChoice IStringEnum<PreviewsChoice>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PreviewsChoice(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
