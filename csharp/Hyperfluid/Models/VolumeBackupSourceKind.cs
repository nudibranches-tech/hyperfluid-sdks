// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a volume belongs to.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeBackupSourceKind>))]
public readonly partial record struct VolumeBackupSourceKind(string Value) : IStringEnum<VolumeBackupSourceKind>
{
    /// <summary><c>ContainerApp</c></summary>
    public static VolumeBackupSourceKind ContainerApp { get; } = new("ContainerApp");

    /// <summary><c>DevWorkstation</c></summary>
    public static VolumeBackupSourceKind DevWorkstation { get; } = new("DevWorkstation");

    /// <summary><c>ComputeDock</c></summary>
    public static VolumeBackupSourceKind ComputeDock { get; } = new("ComputeDock");

    /// <summary><c>HfVirtualMachine</c></summary>
    public static VolumeBackupSourceKind HfVirtualMachine { get; } = new("HfVirtualMachine");

    /// <summary><c>HfVolume</c></summary>
    public static VolumeBackupSourceKind HfVolume { get; } = new("HfVolume");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "ContainerApp" or "DevWorkstation" or "ComputeDock" or "HfVirtualMachine" or "HfVolume";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ContainerApp</c></summary>
        public const string ContainerApp = "ContainerApp";

        /// <summary><c>DevWorkstation</c></summary>
        public const string DevWorkstation = "DevWorkstation";

        /// <summary><c>ComputeDock</c></summary>
        public const string ComputeDock = "ComputeDock";

        /// <summary><c>HfVirtualMachine</c></summary>
        public const string HfVirtualMachine = "HfVirtualMachine";

        /// <summary><c>HfVolume</c></summary>
        public const string HfVolume = "HfVolume";
    }

    static VolumeBackupSourceKind IStringEnum<VolumeBackupSourceKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeBackupSourceKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
