// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MfaMode>))]
public readonly partial record struct MfaMode(string Value) : IStringEnum<MfaMode>
{
    /// <summary><c>Off</c></summary>
    public static MfaMode Off { get; } = new("Off");

    /// <summary><c>Optional</c></summary>
    public static MfaMode Optional { get; } = new("Optional");

    /// <summary><c>Required</c></summary>
    public static MfaMode Required { get; } = new("Required");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Off" or "Optional" or "Required";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Off</c></summary>
        public const string Off = "Off";

        /// <summary><c>Optional</c></summary>
        public const string Optional = "Optional";

        /// <summary><c>Required</c></summary>
        public const string Required = "Required";
    }

    static MfaMode IStringEnum<MfaMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MfaMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
