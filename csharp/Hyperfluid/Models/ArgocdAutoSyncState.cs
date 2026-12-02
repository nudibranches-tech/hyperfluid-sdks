// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdAutoSyncState>))]
public readonly partial record struct ArgocdAutoSyncState(string Value) : IStringEnum<ArgocdAutoSyncState>
{
    /// <summary><c>enabled</c></summary>
    public static ArgocdAutoSyncState Enabled { get; } = new("enabled");

    /// <summary><c>paused</c></summary>
    public static ArgocdAutoSyncState Paused { get; } = new("paused");

    /// <summary><c>manual</c></summary>
    public static ArgocdAutoSyncState Manual { get; } = new("manual");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "enabled" or "paused" or "manual";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>enabled</c></summary>
        public const string Enabled = "enabled";

        /// <summary><c>paused</c></summary>
        public const string Paused = "paused";

        /// <summary><c>manual</c></summary>
        public const string Manual = "manual";
    }

    static ArgocdAutoSyncState IStringEnum<ArgocdAutoSyncState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdAutoSyncState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
