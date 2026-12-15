// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The step a Build failed at: making the image ("Building app") or its tests ("Running tests").
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BuildStep>))]
public readonly partial record struct BuildStep(string Value) : IStringEnum<BuildStep>
{
    /// <summary><c>image</c></summary>
    public static BuildStep Image { get; } = new("image");

    /// <summary><c>tests</c></summary>
    public static BuildStep Tests { get; } = new("tests");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "image" or "tests";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>image</c></summary>
        public const string Image = "image";

        /// <summary><c>tests</c></summary>
        public const string Tests = "tests";
    }

    static BuildStep IStringEnum<BuildStep>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BuildStep(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
