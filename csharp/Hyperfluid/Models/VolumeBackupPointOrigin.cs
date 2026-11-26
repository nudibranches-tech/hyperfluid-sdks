// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a restore point exists.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeBackupPointOrigin>))]
public readonly partial record struct VolumeBackupPointOrigin(string Value) : IStringEnum<VolumeBackupPointOrigin>
{
    /// <summary><c>Scheduled</c></summary>
    public static VolumeBackupPointOrigin Scheduled { get; } = new("Scheduled");

    /// <summary><c>Manual</c></summary>
    public static VolumeBackupPointOrigin Manual { get; } = new("Manual");

    /// <summary><c>PreRestore</c></summary>
    public static VolumeBackupPointOrigin PreRestore { get; } = new("PreRestore");

    /// <summary><c>Final</c></summary>
    public static VolumeBackupPointOrigin Final { get; } = new("Final");

    /// <summary><c>PreUpdate</c></summary>
    public static VolumeBackupPointOrigin PreUpdate { get; } = new("PreUpdate");

    /// <summary><c>Stopped</c></summary>
    public static VolumeBackupPointOrigin Stopped { get; } = new("Stopped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Scheduled" or "Manual" or "PreRestore" or "Final" or "PreUpdate" or "Stopped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Scheduled</c></summary>
        public const string Scheduled = "Scheduled";

        /// <summary><c>Manual</c></summary>
        public const string Manual = "Manual";

        /// <summary><c>PreRestore</c></summary>
        public const string PreRestore = "PreRestore";

        /// <summary><c>Final</c></summary>
        public const string Final = "Final";

        /// <summary><c>PreUpdate</c></summary>
        public const string PreUpdate = "PreUpdate";

        /// <summary><c>Stopped</c></summary>
        public const string Stopped = "Stopped";
    }

    static VolumeBackupPointOrigin IStringEnum<VolumeBackupPointOrigin>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeBackupPointOrigin(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
