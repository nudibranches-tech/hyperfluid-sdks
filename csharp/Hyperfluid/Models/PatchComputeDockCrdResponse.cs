// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchComputeDockCrdResponse</c> object.</summary>
public sealed partial record PatchComputeDockCrdResponse
{
    /// <summary>
    /// Partition names this patch dropped from <c>spec.slurm.partitions</c> that
    /// are STILL RUNNING nodes (and still billing): a <c>partitions</c> full
    /// replace only stops the operator from referencing a name going
    /// forward, it does not delete the NodeSet. The operator prunes the
    /// orphaned NodeSet on its own reconcile schedule; a name here stops
    /// appearing once that teardown lands (a subsequent <c>GET</c> also drops it
    /// from the live <c>partitions</c> status). Always empty when this patch left
    /// <c>partitions</c> untouched.
    /// </summary>
    [JsonPropertyName("orphaned_partitions")]
    public required IReadOnlyList<string> OrphanedPartitions { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchComputeDockCrdResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(OrphanedPartitions, other.OrphanedPartitions)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(OrphanedPartitions));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
