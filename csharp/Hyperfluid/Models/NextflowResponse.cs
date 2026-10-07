// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>NextflowResponse</c> object.</summary>
public sealed partial record NextflowResponse
{
    /// <summary>
    /// Whether the environment may currently accept a new run: not in
    /// <c>Error</c> phase, and (when known - the CR is only read on the
    /// single-item paths, never per row on the list) not being deleted.
    /// </summary>
    [JsonPropertyName("accepts_runs")]
    public required bool AcceptsRuns { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>resolved_runtime_image</c> property.</summary>
    [JsonPropertyName("resolved_runtime_image")]
    public string? ResolvedRuntimeImage { get; init; }

    /// <summary>The <c>run_counts</c> property.</summary>
    [JsonPropertyName("run_counts")]
    public required NextflowRunCountsResponse RunCounts { get; init; }

    /// <summary>The <c>runtime_image</c> property.</summary>
    [JsonPropertyName("runtime_image")]
    public string? RuntimeImage { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>storage_size</c> property.</summary>
    [JsonPropertyName("storage_size")]
    public string? StorageSize { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<string> Tags { get; init; }

    /// <summary>The <c>task_namespace</c> property.</summary>
    [JsonPropertyName("task_namespace")]
    public string? TaskNamespace { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>work_volume_capacity</c> property.</summary>
    [JsonPropertyName("work_volume_capacity")]
    public string? WorkVolumeCapacity { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NextflowResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcceptsRuns, other.AcceptsRuns)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(ResolvedRuntimeImage, other.ResolvedRuntimeImage)
        && global::Hyperfluid.Equality.Equal(RunCounts, other.RunCounts)
        && global::Hyperfluid.Equality.Equal(RuntimeImage, other.RuntimeImage)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(StorageSize, other.StorageSize)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(TaskNamespace, other.TaskNamespace)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(WorkVolumeCapacity, other.WorkVolumeCapacity)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptsRuns));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResolvedRuntimeImage));
        hash.Add(global::Hyperfluid.Equality.Hash(RunCounts));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeImage));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageSize));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskNamespace));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkVolumeCapacity));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
