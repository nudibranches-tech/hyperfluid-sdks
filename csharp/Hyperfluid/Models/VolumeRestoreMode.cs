// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the volume comes back.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeRestoreMode>))]
public readonly partial record struct VolumeRestoreMode(string Value) : IStringEnum<VolumeRestoreMode>
{
    /// <summary><c>InPlace</c></summary>
    public static VolumeRestoreMode InPlace { get; } = new("InPlace");

    /// <summary><c>NewClaim</c></summary>
    public static VolumeRestoreMode NewClaim { get; } = new("NewClaim");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "InPlace" or "NewClaim";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>InPlace</c></summary>
        public const string InPlace = "InPlace";

        /// <summary><c>NewClaim</c></summary>
        public const string NewClaim = "NewClaim";
    }

    static VolumeRestoreMode IStringEnum<VolumeRestoreMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeRestoreMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
