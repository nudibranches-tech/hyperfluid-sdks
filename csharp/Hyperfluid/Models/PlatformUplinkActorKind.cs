// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who wrote a [<c>PlatformUplinkEventLog</c>].
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PlatformUplinkActorKind>))]
public readonly partial record struct PlatformUplinkActorKind(string Value) : IStringEnum<PlatformUplinkActorKind>
{
    /// <summary><c>platform_admin</c></summary>
    public static PlatformUplinkActorKind PlatformAdmin { get; } = new("platform_admin");

    /// <summary><c>uplink</c></summary>
    public static PlatformUplinkActorKind Uplink { get; } = new("uplink");

    /// <summary><c>console</c></summary>
    public static PlatformUplinkActorKind Console { get; } = new("console");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "platform_admin" or "uplink" or "console";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>platform_admin</c></summary>
        public const string PlatformAdmin = "platform_admin";

        /// <summary><c>uplink</c></summary>
        public const string Uplink = "uplink";

        /// <summary><c>console</c></summary>
        public const string Console = "console";
    }

    static PlatformUplinkActorKind IStringEnum<PlatformUplinkActorKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PlatformUplinkActorKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
