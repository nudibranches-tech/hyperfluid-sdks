// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The trial tier requested on the public form; maps to the <c>trial-s</c> /
/// <c>trial-m</c> quota profiles (<c>quota_profile_slug</c>), prefilled as the default
/// in the admin approve dialog.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RequestedSize>))]
public readonly partial record struct RequestedSize(string Value) : IStringEnum<RequestedSize>
{
    /// <summary><c>s</c></summary>
    public static RequestedSize S { get; } = new("s");

    /// <summary><c>m</c></summary>
    public static RequestedSize M { get; } = new("m");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "s" or "m";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>s</c></summary>
        public const string S = "s";

        /// <summary><c>m</c></summary>
        public const string M = "m";
    }

    static RequestedSize IStringEnum<RequestedSize>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RequestedSize(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
