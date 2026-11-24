// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where points are kept: the environment's own object storage, the platform's external
/// backup target, or the backup target the app or workstation picked.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeBackupLocationKind>))]
public readonly partial record struct VolumeBackupLocationKind(string Value) : IStringEnum<VolumeBackupLocationKind>
{
    /// <summary><c>InCluster</c></summary>
    public static VolumeBackupLocationKind InCluster { get; } = new("InCluster");

    /// <summary><c>External</c></summary>
    public static VolumeBackupLocationKind External { get; } = new("External");

    /// <summary><c>Target</c></summary>
    public static VolumeBackupLocationKind Target { get; } = new("Target");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "InCluster" or "External" or "Target";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>InCluster</c></summary>
        public const string InCluster = "InCluster";

        /// <summary><c>External</c></summary>
        public const string External = "External";

        /// <summary><c>Target</c></summary>
        public const string Target = "Target";
    }

    static VolumeBackupLocationKind IStringEnum<VolumeBackupLocationKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeBackupLocationKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
