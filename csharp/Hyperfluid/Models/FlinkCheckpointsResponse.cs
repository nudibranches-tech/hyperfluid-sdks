// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FlinkCheckpointsResponse</c> object.</summary>
public sealed partial record FlinkCheckpointsResponse
{
    /// <summary>The <c>counts</c> property.</summary>
    [JsonPropertyName("counts")]
    public required FlinkCheckpointCountsDto Counts { get; init; }

    /// <summary>
    /// Flink's own history, most recent first, at most 50 entries.
    /// </summary>
    [JsonPropertyName("history")]
    public required IReadOnlyList<FlinkCheckpointDto> History { get; init; }

    /// <summary>The <c>latest_completed</c> property.</summary>
    [JsonPropertyName("latest_completed")]
    public FlinkCheckpointDto? LatestCompleted { get; init; }

    /// <summary>The <c>latest_failed</c> property.</summary>
    [JsonPropertyName("latest_failed")]
    public FlinkCheckpointDto? LatestFailed { get; init; }

    /// <summary>The <c>latest_savepoint</c> property.</summary>
    [JsonPropertyName("latest_savepoint")]
    public FlinkCheckpointDto? LatestSavepoint { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkCheckpointsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(History, other.History)
        && global::Hyperfluid.Equality.Equal(LatestCompleted, other.LatestCompleted)
        && global::Hyperfluid.Equality.Equal(LatestFailed, other.LatestFailed)
        && global::Hyperfluid.Equality.Equal(LatestSavepoint, other.LatestSavepoint)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(History));
        hash.Add(global::Hyperfluid.Equality.Hash(LatestCompleted));
        hash.Add(global::Hyperfluid.Equality.Hash(LatestFailed));
        hash.Add(global::Hyperfluid.Equality.Hash(LatestSavepoint));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
