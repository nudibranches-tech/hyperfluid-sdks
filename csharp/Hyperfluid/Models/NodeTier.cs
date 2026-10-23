// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Predefined resource tiers for managed PostgreSQL instances.
/// Memory limits are always equal to memory requests.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NodeTier>))]
public readonly partial record struct NodeTier(string Value) : IStringEnum<NodeTier>
{
    /// <summary><c>nano</c></summary>
    public static NodeTier Nano { get; } = new("nano");

    /// <summary><c>micro</c></summary>
    public static NodeTier Micro { get; } = new("micro");

    /// <summary><c>small</c></summary>
    public static NodeTier Small { get; } = new("small");

    /// <summary><c>medium</c></summary>
    public static NodeTier Medium { get; } = new("medium");

    /// <summary><c>large</c></summary>
    public static NodeTier Large { get; } = new("large");

    /// <summary><c>xlarge</c></summary>
    public static NodeTier Xlarge { get; } = new("xlarge");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "nano" or "micro" or "small" or "medium" or "large" or "xlarge";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>nano</c></summary>
        public const string Nano = "nano";

        /// <summary><c>micro</c></summary>
        public const string Micro = "micro";

        /// <summary><c>small</c></summary>
        public const string Small = "small";

        /// <summary><c>medium</c></summary>
        public const string Medium = "medium";

        /// <summary><c>large</c></summary>
        public const string Large = "large";

        /// <summary><c>xlarge</c></summary>
        public const string Xlarge = "xlarge";
    }

    static NodeTier IStringEnum<NodeTier>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NodeTier(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
