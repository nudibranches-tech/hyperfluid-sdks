// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeNetworkAccessDto>))]
public readonly partial record struct CodeNetworkAccessDto(string Value) : IStringEnum<CodeNetworkAccessDto>
{
    /// <summary><c>none</c></summary>
    public static CodeNetworkAccessDto None { get; } = new("none");

    /// <summary><c>limited</c></summary>
    public static CodeNetworkAccessDto Limited { get; } = new("limited");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "limited";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>limited</c></summary>
        public const string Limited = "limited";
    }

    static CodeNetworkAccessDto IStringEnum<CodeNetworkAccessDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeNetworkAccessDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
