// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LogoMediaType>))]
public readonly partial record struct LogoMediaType(string Value) : IStringEnum<LogoMediaType>
{
    /// <summary><c>image/svg+xml</c></summary>
    public static LogoMediaType ImageSvgPlusXml { get; } = new("image/svg+xml");

    /// <summary><c>image/png</c></summary>
    public static LogoMediaType ImagePng { get; } = new("image/png");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "image/svg+xml" or "image/png";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>image/svg+xml</c></summary>
        public const string ImageSvgPlusXml = "image/svg+xml";

        /// <summary><c>image/png</c></summary>
        public const string ImagePng = "image/png";
    }

    static LogoMediaType IStringEnum<LogoMediaType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LogoMediaType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
