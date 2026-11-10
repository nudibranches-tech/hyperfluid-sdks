// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The catalogue level a default comes from (ADR-0056 D5 levels 2-4). Levels
/// 5-6 (Helm fallback, cluster default) are reported as no default: the
/// platform chooses.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeDefaultLevel>))]
public readonly partial record struct VolumeDefaultLevel(string Value) : IStringEnum<VolumeDefaultLevel>
{
    /// <summary><c>Harbor</c></summary>
    public static VolumeDefaultLevel Harbor { get; } = new("Harbor");

    /// <summary><c>Organization</c></summary>
    public static VolumeDefaultLevel Organization { get; } = new("Organization");

    /// <summary><c>Platform</c></summary>
    public static VolumeDefaultLevel Platform { get; } = new("Platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Harbor" or "Organization" or "Platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Harbor</c></summary>
        public const string Harbor = "Harbor";

        /// <summary><c>Organization</c></summary>
        public const string Organization = "Organization";

        /// <summary><c>Platform</c></summary>
        public const string Platform = "Platform";
    }

    static VolumeDefaultLevel IStringEnum<VolumeDefaultLevel>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeDefaultLevel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
