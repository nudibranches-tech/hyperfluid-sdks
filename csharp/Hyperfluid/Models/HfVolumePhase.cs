// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the operator last reported of an <c>HfVolume</c>'s phase, as the console
/// serves it: a closed list, so the generated TypeScript type is an exhaustive
/// union. The operator's open phase enum folds a phase this build does not
/// know into <c>Pending</c> before it reaches the wire.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HfVolumePhase>))]
public readonly partial record struct HfVolumePhase(string Value) : IStringEnum<HfVolumePhase>
{
    /// <summary><c>Pending</c></summary>
    public static HfVolumePhase Pending { get; } = new("Pending");

    /// <summary><c>Provisioning</c></summary>
    public static HfVolumePhase Provisioning { get; } = new("Provisioning");

    /// <summary><c>Available</c></summary>
    public static HfVolumePhase Available { get; } = new("Available");

    /// <summary><c>Attached</c></summary>
    public static HfVolumePhase Attached { get; } = new("Attached");

    /// <summary><c>Lost</c></summary>
    public static HfVolumePhase Lost { get; } = new("Lost");

    /// <summary><c>Failed</c></summary>
    public static HfVolumePhase Failed { get; } = new("Failed");

    /// <summary><c>Deleting</c></summary>
    public static HfVolumePhase Deleting { get; } = new("Deleting");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "Pending" or "Provisioning" or "Available" or "Attached" or "Lost" or "Failed" or "Deleting";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Pending</c></summary>
        public const string Pending = "Pending";

        /// <summary><c>Provisioning</c></summary>
        public const string Provisioning = "Provisioning";

        /// <summary><c>Available</c></summary>
        public const string Available = "Available";

        /// <summary><c>Attached</c></summary>
        public const string Attached = "Attached";

        /// <summary><c>Lost</c></summary>
        public const string Lost = "Lost";

        /// <summary><c>Failed</c></summary>
        public const string Failed = "Failed";

        /// <summary><c>Deleting</c></summary>
        public const string Deleting = "Deleting";
    }

    static HfVolumePhase IStringEnum<HfVolumePhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HfVolumePhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
