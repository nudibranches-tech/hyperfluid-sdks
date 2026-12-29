// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who called whom.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PeerCallDirection>))]
public readonly partial record struct PeerCallDirection(string Value) : IStringEnum<PeerCallDirection>
{
    /// <summary><c>inbound</c></summary>
    public static PeerCallDirection Inbound { get; } = new("inbound");

    /// <summary><c>outbound</c></summary>
    public static PeerCallDirection Outbound { get; } = new("outbound");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "inbound" or "outbound";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>inbound</c></summary>
        public const string Inbound = "inbound";

        /// <summary><c>outbound</c></summary>
        public const string Outbound = "outbound";
    }

    static PeerCallDirection IStringEnum<PeerCallDirection>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PeerCallDirection(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
