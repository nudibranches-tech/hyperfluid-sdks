// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a capture renders: the Screens of the Spec, or the pages a crawl from <c>/</c> finds
/// (Describe what's built, UX revision 9.8).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CaptureMode>))]
public readonly partial record struct CaptureMode(string Value) : IStringEnum<CaptureMode>
{
    /// <summary><c>screens</c></summary>
    public static CaptureMode Screens { get; } = new("screens");

    /// <summary><c>discover</c></summary>
    public static CaptureMode Discover { get; } = new("discover");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "screens" or "discover";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>screens</c></summary>
        public const string Screens = "screens";

        /// <summary><c>discover</c></summary>
        public const string Discover = "discover";
    }

    static CaptureMode IStringEnum<CaptureMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CaptureMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
