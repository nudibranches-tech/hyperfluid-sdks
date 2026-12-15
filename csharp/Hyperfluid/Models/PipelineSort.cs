// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of the pipeline list (<c>sort</c> on <c>GET .../pipelines</c>). A
/// closed vocabulary: the repository maps each variant to a fixed <c>ORDER BY</c>
/// fragment, so caller input never reaches the SQL.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PipelineSort>))]
public readonly partial record struct PipelineSort(string Value) : IStringEnum<PipelineSort>
{
    /// <summary><c>name</c></summary>
    public static PipelineSort Name { get; } = new("name");

    /// <summary><c>suspended</c></summary>
    public static PipelineSort Suspended { get; } = new("suspended");

    /// <summary><c>created_at</c></summary>
    public static PipelineSort CreatedAt { get; } = new("created_at");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "name" or "suspended" or "created_at";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>name</c></summary>
        public const string Name = "name";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";

        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";
    }

    static PipelineSort IStringEnum<PipelineSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PipelineSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
