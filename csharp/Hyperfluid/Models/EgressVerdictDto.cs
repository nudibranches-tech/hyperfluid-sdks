// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressVerdictDto>))]
public readonly partial record struct EgressVerdictDto(string Value) : IStringEnum<EgressVerdictDto>
{
    /// <summary><c>forwarded</c></summary>
    public static EgressVerdictDto Forwarded { get; } = new("forwarded");

    /// <summary><c>dropped</c></summary>
    public static EgressVerdictDto Dropped { get; } = new("dropped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "forwarded" or "dropped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>forwarded</c></summary>
        public const string Forwarded = "forwarded";

        /// <summary><c>dropped</c></summary>
        public const string Dropped = "dropped";
    }

    static EgressVerdictDto IStringEnum<EgressVerdictDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressVerdictDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
