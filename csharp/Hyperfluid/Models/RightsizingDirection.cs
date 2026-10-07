// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which way (if any) this app's measured CPU usage diverges from its
/// current plan — the banner variant for #3636's advisory surface.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RightsizingDirection>))]
public readonly partial record struct RightsizingDirection(string Value) : IStringEnum<RightsizingDirection>
{
    /// <summary><c>underSized</c></summary>
    public static RightsizingDirection UnderSized { get; } = new("underSized");

    /// <summary><c>overSized</c></summary>
    public static RightsizingDirection OverSized { get; } = new("overSized");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "underSized" or "overSized";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>underSized</c></summary>
        public const string UnderSized = "underSized";

        /// <summary><c>overSized</c></summary>
        public const string OverSized = "overSized";
    }

    static RightsizingDirection IStringEnum<RightsizingDirection>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RightsizingDirection(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
