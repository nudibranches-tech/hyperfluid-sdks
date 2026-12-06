// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EligibilityVia>))]
public readonly partial record struct EligibilityVia(string Value) : IStringEnum<EligibilityVia>
{
    /// <summary><c>role</c></summary>
    public static EligibilityVia Role { get; } = new("role");

    /// <summary><c>group</c></summary>
    public static EligibilityVia Group { get; } = new("group");

    /// <summary><c>direct</c></summary>
    public static EligibilityVia Direct { get; } = new("direct");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "role" or "group" or "direct";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>role</c></summary>
        public const string Role = "role";

        /// <summary><c>group</c></summary>
        public const string Group = "group";

        /// <summary><c>direct</c></summary>
        public const string Direct = "direct";
    }

    static EligibilityVia IStringEnum<EligibilityVia>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EligibilityVia(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
