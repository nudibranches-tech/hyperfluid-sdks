// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Predefined resource tiers for container apps.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ResourceTier>))]
public readonly partial record struct ResourceTier(string Value) : IStringEnum<ResourceTier>
{
    /// <summary><c>nano</c></summary>
    public static ResourceTier Nano { get; } = new("nano");

    /// <summary><c>micro</c></summary>
    public static ResourceTier Micro { get; } = new("micro");

    /// <summary><c>small</c></summary>
    public static ResourceTier Small { get; } = new("small");

    /// <summary><c>medium</c></summary>
    public static ResourceTier Medium { get; } = new("medium");

    /// <summary><c>large</c></summary>
    public static ResourceTier Large { get; } = new("large");

    /// <summary><c>xlarge</c></summary>
    public static ResourceTier Xlarge { get; } = new("xlarge");

    /// <summary><c>2xlarge</c></summary>
    public static ResourceTier Value2xlarge { get; } = new("2xlarge");

    /// <summary><c>4xlarge</c></summary>
    public static ResourceTier Value4xlarge { get; } = new("4xlarge");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "nano" or "micro" or "small" or "medium" or "large" or "xlarge" or "2xlarge" or "4xlarge";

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

        /// <summary><c>2xlarge</c></summary>
        public const string Value2xlarge = "2xlarge";

        /// <summary><c>4xlarge</c></summary>
        public const string Value4xlarge = "4xlarge";
    }

    static ResourceTier IStringEnum<ResourceTier>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ResourceTier(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
