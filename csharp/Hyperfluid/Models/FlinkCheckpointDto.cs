// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FlinkCheckpointDto</c> object.</summary>
public sealed partial record FlinkCheckpointDto
{
    /// <summary>The <c>end_to_end_duration_ms</c> property.</summary>
    [JsonPropertyName("end_to_end_duration_ms")]
    public long? EndToEndDurationMs { get; init; }

    /// <summary>The <c>external_path</c> property.</summary>
    [JsonPropertyName("external_path")]
    public string? ExternalPath { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required long Id { get; init; }

    /// <summary>The <c>is_savepoint</c> property.</summary>
    [JsonPropertyName("is_savepoint")]
    public required bool IsSavepoint { get; init; }

    /// <summary>The <c>latest_ack_time</c> property.</summary>
    [JsonPropertyName("latest_ack_time")]
    public DateTimeOffset? LatestAckTime { get; init; }

    /// <summary>The <c>state_size_bytes</c> property.</summary>
    [JsonPropertyName("state_size_bytes")]
    public long? StateSizeBytes { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>trigger_time</c> property.</summary>
    [JsonPropertyName("trigger_time")]
    public DateTimeOffset? TriggerTime { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkCheckpointDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EndToEndDurationMs, other.EndToEndDurationMs)
        && global::Hyperfluid.Equality.Equal(ExternalPath, other.ExternalPath)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IsSavepoint, other.IsSavepoint)
        && global::Hyperfluid.Equality.Equal(LatestAckTime, other.LatestAckTime)
        && global::Hyperfluid.Equality.Equal(StateSizeBytes, other.StateSizeBytes)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TriggerTime, other.TriggerTime)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EndToEndDurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IsSavepoint));
        hash.Add(global::Hyperfluid.Equality.Hash(LatestAckTime));
        hash.Add(global::Hyperfluid.Equality.Hash(StateSizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggerTime));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
