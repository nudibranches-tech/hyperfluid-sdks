// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a desktop is reached. One per desktop per boot: the other stack is
/// installed and masked, and its network path is closed (C-BW-MODE-1).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DesktopTransport>))]
public readonly partial record struct DesktopTransport(string Value) : IStringEnum<DesktopTransport>
{
    /// <summary><c>bluewarp</c></summary>
    public static DesktopTransport Bluewarp { get; } = new("bluewarp");

    /// <summary><c>rdp</c></summary>
    public static DesktopTransport Rdp { get; } = new("rdp");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "bluewarp" or "rdp";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>bluewarp</c></summary>
        public const string Bluewarp = "bluewarp";

        /// <summary><c>rdp</c></summary>
        public const string Rdp = "rdp";
    }

    static DesktopTransport IStringEnum<DesktopTransport>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DesktopTransport(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
