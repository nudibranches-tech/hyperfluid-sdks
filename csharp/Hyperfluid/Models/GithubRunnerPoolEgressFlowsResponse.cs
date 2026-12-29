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
/// Aggregated egress flows for one CI Farm runner pool, forwarded and blocked.
/// </summary>
public sealed partial record GithubRunnerPoolEgressFlowsResponse
{
    /// <summary>The <c>flows</c> property.</summary>
    [JsonPropertyName("flows")]
    public required IReadOnlyList<EgressFlowSummaryDto> Flows { get; init; }

    /// <summary>
    /// <c>"{harbor_id}/{pool_name}"</c>.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>resource_type</c> property.</summary>
    [JsonPropertyName("resource_type")]
    public required string ResourceType { get; init; }

    /// <summary>
    /// Effective lookback window this response covers, in seconds.
    /// </summary>
    [JsonPropertyName("window_secs")]
    public required long WindowSecs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GithubRunnerPoolEgressFlowsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Flows, other.Flows)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(ResourceType, other.ResourceType)
        && global::Hyperfluid.Equality.Equal(WindowSecs, other.WindowSecs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Flows));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowSecs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
