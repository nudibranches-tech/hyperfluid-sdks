// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeRestorePhase>))]
public readonly partial record struct VolumeRestorePhase(string Value) : IStringEnum<VolumeRestorePhase>
{
    /// <summary><c>Pending</c></summary>
    public static VolumeRestorePhase Pending { get; } = new("Pending");

    /// <summary><c>SafetyBackup</c></summary>
    public static VolumeRestorePhase SafetyBackup { get; } = new("SafetyBackup");

    /// <summary><c>Restoring</c></summary>
    public static VolumeRestorePhase Restoring { get; } = new("Restoring");

    /// <summary><c>Database</c></summary>
    public static VolumeRestorePhase Database { get; } = new("Database");

    /// <summary><c>Binding</c></summary>
    public static VolumeRestorePhase Binding { get; } = new("Binding");

    /// <summary><c>Verifying</c></summary>
    public static VolumeRestorePhase Verifying { get; } = new("Verifying");

    /// <summary><c>Completed</c></summary>
    public static VolumeRestorePhase Completed { get; } = new("Completed");

    /// <summary><c>Failed</c></summary>
    public static VolumeRestorePhase Failed { get; } = new("Failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "Pending"
                or "SafetyBackup"
                or "Restoring"
                or "Database"
                or "Binding"
                or "Verifying"
                or "Completed"
                or "Failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Pending</c></summary>
        public const string Pending = "Pending";

        /// <summary><c>SafetyBackup</c></summary>
        public const string SafetyBackup = "SafetyBackup";

        /// <summary><c>Restoring</c></summary>
        public const string Restoring = "Restoring";

        /// <summary><c>Database</c></summary>
        public const string Database = "Database";

        /// <summary><c>Binding</c></summary>
        public const string Binding = "Binding";

        /// <summary><c>Verifying</c></summary>
        public const string Verifying = "Verifying";

        /// <summary><c>Completed</c></summary>
        public const string Completed = "Completed";

        /// <summary><c>Failed</c></summary>
        public const string Failed = "Failed";
    }

    static VolumeRestorePhase IStringEnum<VolumeRestorePhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeRestorePhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
