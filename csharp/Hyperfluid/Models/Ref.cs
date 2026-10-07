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
/// A reference to a file in a storage bucket
/// This reference is created upon scanning a bucket and is used to track the
/// status of the file through the pipeline.
/// </summary>
public sealed partial record Ref
{
    /// <summary>The <c>attempts</c> property.</summary>
    [JsonPropertyName("attempts")]
    public required long Attempts { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>error_message</c> property.</summary>
    [JsonPropertyName("error_message")]
    public string? ErrorMessage { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>
    /// ARN-style metadata accumulated per step for this ref. Append-only.
    /// Format <c>hf:pipelines:{kind}[:{qualifier}]::{value}</c> — see
    /// <c>crate::models::labels</c> for builders. Used by retriable steps to skip
    /// already-completed work and by routing steps to record produced paths.
    /// </summary>
    [JsonPropertyName("labels")]
    public IReadOnlyList<string>? Labels { get; init; }

    /// <summary>The <c>locked_at</c> property.</summary>
    [JsonPropertyName("locked_at")]
    public DateTimeOffset? LockedAt { get; init; }

    /// <summary>
    /// The ID of the pipeline run that locked the reference
    /// This is used to track the progress of the pipeline run
    /// If the pipeline run is unhealthy (missed a heartbeat), the reference
    /// will be unlocked and the pipeline run will be considered failed.
    /// </summary>
    [JsonPropertyName("locked_by")]
    public Guid? LockedBy { get; init; }

    /// <summary>The <c>pipeline_checksum</c> property.</summary>
    [JsonPropertyName("pipeline_checksum")]
    public required string PipelineChecksum { get; init; }

    /// <summary>The <c>pipeline_id</c> property.</summary>
    [JsonPropertyName("pipeline_id")]
    public required Guid PipelineId { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required RefStatus Status { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Ref? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attempts, other.Attempts)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(ErrorMessage, other.ErrorMessage)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Labels, other.Labels)
        && global::Hyperfluid.Equality.Equal(LockedAt, other.LockedAt)
        && global::Hyperfluid.Equality.Equal(LockedBy, other.LockedBy)
        && global::Hyperfluid.Equality.Equal(PipelineChecksum, other.PipelineChecksum)
        && global::Hyperfluid.Equality.Equal(PipelineId, other.PipelineId)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attempts));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Labels));
        hash.Add(global::Hyperfluid.Equality.Hash(LockedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LockedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(PipelineChecksum));
        hash.Add(global::Hyperfluid.Equality.Hash(PipelineId));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
