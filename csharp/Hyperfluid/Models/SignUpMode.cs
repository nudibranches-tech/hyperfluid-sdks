// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SignUpMode>))]
public readonly partial record struct SignUpMode(string Value) : IStringEnum<SignUpMode>
{
    /// <summary><c>Open</c></summary>
    public static SignUpMode Open { get; } = new("Open");

    /// <summary><c>InviteOnly</c></summary>
    public static SignUpMode InviteOnly { get; } = new("InviteOnly");

    /// <summary><c>Disabled</c></summary>
    public static SignUpMode Disabled { get; } = new("Disabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Open" or "InviteOnly" or "Disabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Open</c></summary>
        public const string Open = "Open";

        /// <summary><c>InviteOnly</c></summary>
        public const string InviteOnly = "InviteOnly";

        /// <summary><c>Disabled</c></summary>
        public const string Disabled = "Disabled";
    }

    static SignUpMode IStringEnum<SignUpMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SignUpMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
