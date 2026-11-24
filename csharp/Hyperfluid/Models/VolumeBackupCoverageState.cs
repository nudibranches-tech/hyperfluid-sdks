// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeBackupCoverageState>))]
public readonly partial record struct VolumeBackupCoverageState(string Value) : IStringEnum<VolumeBackupCoverageState>
{
    /// <summary><c>Covered</c></summary>
    public static VolumeBackupCoverageState Covered { get; } = new("Covered");

    /// <summary><c>Uncovered</c></summary>
    public static VolumeBackupCoverageState Uncovered { get; } = new("Uncovered");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Covered" or "Uncovered";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Covered</c></summary>
        public const string Covered = "Covered";

        /// <summary><c>Uncovered</c></summary>
        public const string Uncovered = "Uncovered";
    }

    static VolumeBackupCoverageState IStringEnum<VolumeBackupCoverageState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeBackupCoverageState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
