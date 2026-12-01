// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which step of a virtual desktop session a [<c>VirtualDesktopSessionLog</c>]
/// records.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualDesktopSessionPhase>))]
public readonly partial record struct VirtualDesktopSessionPhase(string Value) : IStringEnum<VirtualDesktopSessionPhase>
{
    /// <summary><c>authorized</c></summary>
    public static VirtualDesktopSessionPhase Authorized { get; } = new("authorized");

    /// <summary><c>started</c></summary>
    public static VirtualDesktopSessionPhase Started { get; } = new("started");

    /// <summary><c>ended</c></summary>
    public static VirtualDesktopSessionPhase Ended { get; } = new("ended");

    /// <summary><c>break_glass</c></summary>
    public static VirtualDesktopSessionPhase BreakGlass { get; } = new("break_glass");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "authorized" or "started" or "ended" or "break_glass";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>authorized</c></summary>
        public const string Authorized = "authorized";

        /// <summary><c>started</c></summary>
        public const string Started = "started";

        /// <summary><c>ended</c></summary>
        public const string Ended = "ended";

        /// <summary><c>break_glass</c></summary>
        public const string BreakGlass = "break_glass";
    }

    static VirtualDesktopSessionPhase IStringEnum<VirtualDesktopSessionPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualDesktopSessionPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
