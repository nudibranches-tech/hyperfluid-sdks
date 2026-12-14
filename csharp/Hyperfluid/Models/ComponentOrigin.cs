// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a component comes from: the design system, or the product's own code.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ComponentOrigin>))]
public readonly partial record struct ComponentOrigin(string Value) : IStringEnum<ComponentOrigin>
{
    /// <summary><c>standard</c></summary>
    public static ComponentOrigin Standard { get; } = new("standard");

    /// <summary><c>custom</c></summary>
    public static ComponentOrigin Custom { get; } = new("custom");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "standard" or "custom";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>standard</c></summary>
        public const string Standard = "standard";

        /// <summary><c>custom</c></summary>
        public const string Custom = "custom";
    }

    static ComponentOrigin IStringEnum<ComponentOrigin>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ComponentOrigin(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
