// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether an installer VM still has its installation media.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InstallMedia>))]
public readonly partial record struct InstallMedia(string Value) : IStringEnum<InstallMedia>
{
    /// <summary><c>Attached</c></summary>
    public static InstallMedia Attached { get; } = new("Attached");

    /// <summary><c>Removed</c></summary>
    public static InstallMedia Removed { get; } = new("Removed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Attached" or "Removed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Attached</c></summary>
        public const string Attached = "Attached";

        /// <summary><c>Removed</c></summary>
        public const string Removed = "Removed";
    }

    static InstallMedia IStringEnum<InstallMedia>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InstallMedia(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
