// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Server-side status filter for <c>GET .../pipelines</c>, over the <c>suspended</c>
/// column (persisted from the CRD — see the <c>pipelines.suspended</c> migration).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PipelineStatusFilter>))]
public readonly partial record struct PipelineStatusFilter(string Value) : IStringEnum<PipelineStatusFilter>
{
    /// <summary><c>active</c></summary>
    public static PipelineStatusFilter Active { get; } = new("active");

    /// <summary><c>suspended</c></summary>
    public static PipelineStatusFilter Suspended { get; } = new("suspended");

    /// <summary><c>all</c></summary>
    public static PipelineStatusFilter All { get; } = new("all");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "active" or "suspended" or "all";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>active</c></summary>
        public const string Active = "active";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";

        /// <summary><c>all</c></summary>
        public const string All = "all";
    }

    static PipelineStatusFilter IStringEnum<PipelineStatusFilter>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PipelineStatusFilter(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
