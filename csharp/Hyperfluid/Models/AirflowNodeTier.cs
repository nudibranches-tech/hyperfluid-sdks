// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Predefined resource tiers for the Airflow api-server/scheduler/dag-processor/
/// triggerer pods. Memory request and limit are always equal.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AirflowNodeTier>))]
public readonly partial record struct AirflowNodeTier(string Value) : IStringEnum<AirflowNodeTier>
{
    /// <summary><c>micro</c></summary>
    public static AirflowNodeTier Micro { get; } = new("micro");

    /// <summary><c>small</c></summary>
    public static AirflowNodeTier Small { get; } = new("small");

    /// <summary><c>medium</c></summary>
    public static AirflowNodeTier Medium { get; } = new("medium");

    /// <summary><c>large</c></summary>
    public static AirflowNodeTier Large { get; } = new("large");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "micro" or "small" or "medium" or "large";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>micro</c></summary>
        public const string Micro = "micro";

        /// <summary><c>small</c></summary>
        public const string Small = "small";

        /// <summary><c>medium</c></summary>
        public const string Medium = "medium";

        /// <summary><c>large</c></summary>
        public const string Large = "large";
    }

    static AirflowNodeTier IStringEnum<AirflowNodeTier>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AirflowNodeTier(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
