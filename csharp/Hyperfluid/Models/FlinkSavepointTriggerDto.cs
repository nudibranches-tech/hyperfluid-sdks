// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FlinkSavepointTriggerDto>))]
public readonly partial record struct FlinkSavepointTriggerDto(string Value) : IStringEnum<FlinkSavepointTriggerDto>
{
    /// <summary><c>manual</c></summary>
    public static FlinkSavepointTriggerDto Manual { get; } = new("manual");

    /// <summary><c>periodic</c></summary>
    public static FlinkSavepointTriggerDto Periodic { get; } = new("periodic");

    /// <summary><c>upgrade</c></summary>
    public static FlinkSavepointTriggerDto Upgrade { get; } = new("upgrade");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "manual" or "periodic" or "upgrade";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>manual</c></summary>
        public const string Manual = "manual";

        /// <summary><c>periodic</c></summary>
        public const string Periodic = "periodic";

        /// <summary><c>upgrade</c></summary>
        public const string Upgrade = "upgrade";
    }

    static FlinkSavepointTriggerDto IStringEnum<FlinkSavepointTriggerDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FlinkSavepointTriggerDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
