// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Phase of the ModelServing lifecycle.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ModelServingPhase>))]
public readonly partial record struct ModelServingPhase(string Value) : IStringEnum<ModelServingPhase>
{
    /// <summary><c>Pending</c></summary>
    public static ModelServingPhase Pending { get; } = new("Pending");

    /// <summary><c>Provisioning</c></summary>
    public static ModelServingPhase Provisioning { get; } = new("Provisioning");

    /// <summary><c>Ready</c></summary>
    public static ModelServingPhase Ready { get; } = new("Ready");

    /// <summary><c>Failed</c></summary>
    public static ModelServingPhase Failed { get; } = new("Failed");

    /// <summary><c>Terminating</c></summary>
    public static ModelServingPhase Terminating { get; } = new("Terminating");

    /// <summary><c>Disabled</c></summary>
    public static ModelServingPhase Disabled { get; } = new("Disabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Pending" or "Provisioning" or "Ready" or "Failed" or "Terminating" or "Disabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Pending</c></summary>
        public const string Pending = "Pending";

        /// <summary><c>Provisioning</c></summary>
        public const string Provisioning = "Provisioning";

        /// <summary><c>Ready</c></summary>
        public const string Ready = "Ready";

        /// <summary><c>Failed</c></summary>
        public const string Failed = "Failed";

        /// <summary><c>Terminating</c></summary>
        public const string Terminating = "Terminating";

        /// <summary><c>Disabled</c></summary>
        public const string Disabled = "Disabled";
    }

    static ModelServingPhase IStringEnum<ModelServingPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ModelServingPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
