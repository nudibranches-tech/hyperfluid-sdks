// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeBackupPointPhase>))]
public readonly partial record struct VolumeBackupPointPhase(string Value) : IStringEnum<VolumeBackupPointPhase>
{
    /// <summary><c>Pending</c></summary>
    public static VolumeBackupPointPhase Pending { get; } = new("Pending");

    /// <summary><c>Snapshotting</c></summary>
    public static VolumeBackupPointPhase Snapshotting { get; } = new("Snapshotting");

    /// <summary><c>Uploading</c></summary>
    public static VolumeBackupPointPhase Uploading { get; } = new("Uploading");

    /// <summary><c>Completed</c></summary>
    public static VolumeBackupPointPhase Completed { get; } = new("Completed");

    /// <summary><c>Failed</c></summary>
    public static VolumeBackupPointPhase Failed { get; } = new("Failed");

    /// <summary><c>Expired</c></summary>
    public static VolumeBackupPointPhase Expired { get; } = new("Expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Pending" or "Snapshotting" or "Uploading" or "Completed" or "Failed" or "Expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Pending</c></summary>
        public const string Pending = "Pending";

        /// <summary><c>Snapshotting</c></summary>
        public const string Snapshotting = "Snapshotting";

        /// <summary><c>Uploading</c></summary>
        public const string Uploading = "Uploading";

        /// <summary><c>Completed</c></summary>
        public const string Completed = "Completed";

        /// <summary><c>Failed</c></summary>
        public const string Failed = "Failed";

        /// <summary><c>Expired</c></summary>
        public const string Expired = "Expired";
    }

    static VolumeBackupPointPhase IStringEnum<VolumeBackupPointPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeBackupPointPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
