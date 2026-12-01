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
/// How the instances of a workload are spread over the machines of its
/// placement (ADR-0070 D12), as the operator observed it. Never names a
/// machine.
/// </summary>
public sealed partial record WorkloadSpreadView
{
    /// <summary>
    /// Instances running on a machine.
    /// </summary>
    [JsonPropertyName("instances")]
    public required int Instances { get; init; }

    /// <summary>The <c>level</c> property.</summary>
    [JsonPropertyName("level")]
    public SpreadLevel? Level { get; init; }

    /// <summary>
    /// Distinct machines they run on.
    /// </summary>
    [JsonPropertyName("machines")]
    public required int Machines { get; init; }

    /// <summary>The <c>pending_level</c> property.</summary>
    [JsonPropertyName("pending_level")]
    public SpreadLevel? PendingLevel { get; init; }

    /// <summary>
    /// Two instances or more share a machine: "both instances run on the
    /// same machine".
    /// </summary>
    [JsonPropertyName("share_machine")]
    public required bool ShareMachine { get; init; }

    /// <summary>
    /// Instances waiting for a machine of their own (the required level).
    /// </summary>
    [JsonPropertyName("waiting")]
    public required int Waiting { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkloadSpreadView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Instances, other.Instances)
        && global::Hyperfluid.Equality.Equal(Level, other.Level)
        && global::Hyperfluid.Equality.Equal(Machines, other.Machines)
        && global::Hyperfluid.Equality.Equal(PendingLevel, other.PendingLevel)
        && global::Hyperfluid.Equality.Equal(ShareMachine, other.ShareMachine)
        && global::Hyperfluid.Equality.Equal(Waiting, other.Waiting)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Instances));
        hash.Add(global::Hyperfluid.Equality.Hash(Level));
        hash.Add(global::Hyperfluid.Equality.Hash(Machines));
        hash.Add(global::Hyperfluid.Equality.Hash(PendingLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(ShareMachine));
        hash.Add(global::Hyperfluid.Equality.Hash(Waiting));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
