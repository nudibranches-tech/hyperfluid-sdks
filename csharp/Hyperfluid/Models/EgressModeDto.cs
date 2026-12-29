// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressModeDto>))]
public readonly partial record struct EgressModeDto(string Value) : IStringEnum<EgressModeDto>
{
    /// <summary><c>Off</c></summary>
    public static EgressModeDto Off { get; } = new("Off");

    /// <summary><c>Audit</c></summary>
    public static EgressModeDto Audit { get; } = new("Audit");

    /// <summary><c>Enforced</c></summary>
    public static EgressModeDto Enforced { get; } = new("Enforced");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Off" or "Audit" or "Enforced";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Off</c></summary>
        public const string Off = "Off";

        /// <summary><c>Audit</c></summary>
        public const string Audit = "Audit";

        /// <summary><c>Enforced</c></summary>
        public const string Enforced = "Enforced";
    }

    static EgressModeDto IStringEnum<EgressModeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressModeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
