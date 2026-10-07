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
/// Response for <c>GET /organizations/{organization_id}/pipelines/stats</c> — every
/// number the pipelines overview page needs, aggregated in SQL rather than
/// derived client-side from a fetched page of rows (which silently undercounts
/// past the list endpoint's page-size ceiling).
/// </summary>
public sealed partial record PipelinesStats
{
    /// <summary>
    /// Pipelines currently scheduling runs (<c>suspended = false</c>).
    /// </summary>
    [JsonPropertyName("active")]
    public required long Active { get; init; }

    /// <summary>
    /// Per-type counts, most common type first.
    /// </summary>
    [JsonPropertyName("by_type")]
    public required IReadOnlyList<PipelineTypeCount> ByType { get; init; }

    /// <summary>
    /// The most recently created pipelines, newest first. Capped at 6 to match
    /// <c>RECENT_LIMIT</c> in the console's <c>pipelines/overview.tsx</c>.
    /// </summary>
    [JsonPropertyName("recent")]
    public required IReadOnlyList<PipelineResponseData> Recent { get; init; }

    /// <summary>
    /// Pipelines with no new scheduled runs (<c>suspended = true</c>).
    /// </summary>
    [JsonPropertyName("suspended")]
    public required long Suspended { get; init; }

    /// <summary>
    /// Total pipelines matching the request's scope, across every type and
    /// suspend state.
    /// </summary>
    [JsonPropertyName("total")]
    public required long Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelinesStats? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Active, other.Active)
        && global::Hyperfluid.Equality.Equal(ByType, other.ByType)
        && global::Hyperfluid.Equality.Equal(Recent, other.Recent)
        && global::Hyperfluid.Equality.Equal(Suspended, other.Suspended)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Active));
        hash.Add(global::Hyperfluid.Equality.Hash(ByType));
        hash.Add(global::Hyperfluid.Equality.Hash(Recent));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspended));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
