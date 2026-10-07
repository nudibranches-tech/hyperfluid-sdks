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
/// One resource group.
/// </summary>
/// <remarks>
/// <c>hard_concurrency_limit</c> and <c>max_queued</c> are required by Trino itself, so
/// they are required here rather than defaulted — a default would be a number
/// the platform invented and then froze into the user's configuration.
/// </remarks>
public sealed partial record TrinoResourceGroup
{
    /// <summary>
    /// Queries this group may run at once.
    /// </summary>
    [JsonPropertyName("hardConcurrencyLimit")]
    public required int HardConcurrencyLimit { get; init; }

    /// <summary>
    /// Queries that may wait. Beyond it, Trino rejects with
    /// <c>QUERY_QUEUE_FULL</c> rather than queueing further.
    /// </summary>
    [JsonPropertyName("maxQueued")]
    public required int MaxQueued { get; init; }

    /// <summary>
    /// Dotted path, e.g. <c>global</c> or <c>global.batch</c>.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// <c>fair</c>, <c>weighted</c>, <c>weighted_fair</c> or <c>query_priority</c>. Absent means
    /// Trino's own default.
    /// </summary>
    [JsonPropertyName("schedulingPolicy")]
    public string? SchedulingPolicy { get; init; }

    /// <summary>
    /// Share of cluster memory, as a percentage (<c>"50%"</c>) or an absolute size
    /// (<c>"10GB"</c>). Absent means Trino's own default.
    /// </summary>
    [JsonPropertyName("softMemoryLimit")]
    public string? SoftMemoryLimit { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TrinoResourceGroup? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(HardConcurrencyLimit, other.HardConcurrencyLimit)
        && global::Hyperfluid.Equality.Equal(MaxQueued, other.MaxQueued)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(SchedulingPolicy, other.SchedulingPolicy)
        && global::Hyperfluid.Equality.Equal(SoftMemoryLimit, other.SoftMemoryLimit)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(HardConcurrencyLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxQueued));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(SchedulingPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(SoftMemoryLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
