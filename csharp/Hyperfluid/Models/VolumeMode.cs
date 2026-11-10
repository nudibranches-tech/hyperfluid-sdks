// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A volume mode a StorageClass's driver serves, Kubernetes spelling on the
/// wire.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeMode>))]
public readonly partial record struct VolumeMode(string Value) : IStringEnum<VolumeMode>
{
    /// <summary><c>Filesystem</c></summary>
    public static VolumeMode Filesystem { get; } = new("Filesystem");

    /// <summary><c>Block</c></summary>
    public static VolumeMode Block { get; } = new("Block");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Filesystem" or "Block";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Filesystem</c></summary>
        public const string Filesystem = "Filesystem";

        /// <summary><c>Block</c></summary>
        public const string Block = "Block";
    }

    static VolumeMode IStringEnum<VolumeMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
