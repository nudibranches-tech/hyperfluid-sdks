// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// An access mode a StorageClass's driver serves, Kubernetes spelling on the
/// wire.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeAccessMode>))]
public readonly partial record struct VolumeAccessMode(string Value) : IStringEnum<VolumeAccessMode>
{
    /// <summary><c>ReadWriteOnce</c></summary>
    public static VolumeAccessMode ReadWriteOnce { get; } = new("ReadWriteOnce");

    /// <summary><c>ReadWriteOncePod</c></summary>
    public static VolumeAccessMode ReadWriteOncePod { get; } = new("ReadWriteOncePod");

    /// <summary><c>ReadWriteMany</c></summary>
    public static VolumeAccessMode ReadWriteMany { get; } = new("ReadWriteMany");

    /// <summary><c>ReadOnlyMany</c></summary>
    public static VolumeAccessMode ReadOnlyMany { get; } = new("ReadOnlyMany");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ReadWriteOnce" or "ReadWriteOncePod" or "ReadWriteMany" or "ReadOnlyMany";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ReadWriteOnce</c></summary>
        public const string ReadWriteOnce = "ReadWriteOnce";

        /// <summary><c>ReadWriteOncePod</c></summary>
        public const string ReadWriteOncePod = "ReadWriteOncePod";

        /// <summary><c>ReadWriteMany</c></summary>
        public const string ReadWriteMany = "ReadWriteMany";

        /// <summary><c>ReadOnlyMany</c></summary>
        public const string ReadOnlyMany = "ReadOnlyMany";
    }

    static VolumeAccessMode IStringEnum<VolumeAccessMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeAccessMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
