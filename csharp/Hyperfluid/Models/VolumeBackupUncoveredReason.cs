// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a volume is not backed up, in the tenant's terms: every reason the platform has to fix
/// is <c>PausedByPlatform</c>, so no operator detail (classes, repositories) leaks.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeBackupUncoveredReason>))]
public readonly partial record struct VolumeBackupUncoveredReason(string Value)
    : IStringEnum<VolumeBackupUncoveredReason>
{
    /// <summary><c>NotEnabled</c></summary>
    public static VolumeBackupUncoveredReason NotEnabled { get; } = new("NotEnabled");

    /// <summary><c>DatabaseVolume</c></summary>
    public static VolumeBackupUncoveredReason DatabaseVolume { get; } = new("DatabaseVolume");

    /// <summary><c>BlockVolume</c></summary>
    public static VolumeBackupUncoveredReason BlockVolume { get; } = new("BlockVolume");

    /// <summary><c>PausedByPlatform</c></summary>
    public static VolumeBackupUncoveredReason PausedByPlatform { get; } = new("PausedByPlatform");

    /// <summary><c>BackupTargetUnavailable</c></summary>
    public static VolumeBackupUncoveredReason BackupTargetUnavailable { get; } = new("BackupTargetUnavailable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "NotEnabled" or "DatabaseVolume" or "BlockVolume" or "PausedByPlatform" or "BackupTargetUnavailable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>NotEnabled</c></summary>
        public const string NotEnabled = "NotEnabled";

        /// <summary><c>DatabaseVolume</c></summary>
        public const string DatabaseVolume = "DatabaseVolume";

        /// <summary><c>BlockVolume</c></summary>
        public const string BlockVolume = "BlockVolume";

        /// <summary><c>PausedByPlatform</c></summary>
        public const string PausedByPlatform = "PausedByPlatform";

        /// <summary><c>BackupTargetUnavailable</c></summary>
        public const string BackupTargetUnavailable = "BackupTargetUnavailable";
    }

    static VolumeBackupUncoveredReason IStringEnum<VolumeBackupUncoveredReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeBackupUncoveredReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
