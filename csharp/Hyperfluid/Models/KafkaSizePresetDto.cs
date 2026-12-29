// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A sizing preset: brokers, replication, storage and resources chosen together.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaSizePresetDto>))]
public readonly partial record struct KafkaSizePresetDto(string Value) : IStringEnum<KafkaSizePresetDto>
{
    /// <summary><c>dev</c></summary>
    public static KafkaSizePresetDto Dev { get; } = new("dev");

    /// <summary><c>standard</c></summary>
    public static KafkaSizePresetDto Standard { get; } = new("standard");

    /// <summary><c>ha</c></summary>
    public static KafkaSizePresetDto Ha { get; } = new("ha");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "dev" or "standard" or "ha";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>dev</c></summary>
        public const string Dev = "dev";

        /// <summary><c>standard</c></summary>
        public const string Standard = "standard";

        /// <summary><c>ha</c></summary>
        public const string Ha = "ha";
    }

    static KafkaSizePresetDto IStringEnum<KafkaSizePresetDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaSizePresetDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
