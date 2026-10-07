// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the runner needs back to do its job: which run it owns, and the
/// snapshot each table was last left optimized at (the <c>skip_unchanged</c>
/// comparison basis).
/// </summary>
public sealed partial record RegisterOptimizeRunResponse
{
    /// <summary>
    /// Fully qualified table name (<c>catalog.schema.table</c>, exactly as the run
    /// reports it in <c>table_results</c>) → the snapshot id the most recent run
    /// that finished that table left it at. Empty when <c>skip_unchanged</c> is off,
    /// or when no run has finished a table yet.
    /// </summary>
    [JsonPropertyName("previous_snapshots")]
    public required IReadOnlyDictionary<string, string> PreviousSnapshots { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public required Guid RunId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegisterOptimizeRunResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PreviousSnapshots, other.PreviousSnapshots)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PreviousSnapshots));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
