// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which moment of a port-forward session a [<c>PortForwardLog</c>] records.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PortForwardPhase>))]
public readonly partial record struct PortForwardPhase(string Value) : IStringEnum<PortForwardPhase>
{
    /// <summary><c>opened</c></summary>
    public static PortForwardPhase Opened { get; } = new("opened");

    /// <summary><c>active</c></summary>
    public static PortForwardPhase Active { get; } = new("active");

    /// <summary><c>closed</c></summary>
    public static PortForwardPhase Closed { get; } = new("closed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "opened" or "active" or "closed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>opened</c></summary>
        public const string Opened = "opened";

        /// <summary><c>active</c></summary>
        public const string Active = "active";

        /// <summary><c>closed</c></summary>
        public const string Closed = "closed";
    }

    static PortForwardPhase IStringEnum<PortForwardPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PortForwardPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
