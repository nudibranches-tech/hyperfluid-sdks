// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ContainerAppResponse</c> object.</summary>
public sealed partial record ContainerAppResponse
{
    /// <summary>The <c>available_replicas</c> property.</summary>
    [JsonPropertyName("available_replicas")]
    public required int AvailableReplicas { get; init; }

    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public JsonNode? Conditions { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>desired_replicas</c> property.</summary>
    [JsonPropertyName("desired_replicas")]
    public required int DesiredReplicas { get; init; }

    /// <summary>The <c>endpoint</c> property.</summary>
    [JsonPropertyName("endpoint")]
    public string? Endpoint { get; init; }

    /// <summary>
    /// Every public URL this app answers on: the platform endpoint when it is still
    /// advertised, plus each custom domain that is serving. Empty when the app has no
    /// public route. Populated on list/get; the <c>From</c> impl leaves it empty because the
    /// DB row alone does not know about custom domains.
    /// </summary>
    [JsonPropertyName("endpoints")]
    public IReadOnlyList<string>? Endpoints { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The image reference the app runs, from its CRD: <c>spec.image</c>, or the
    /// image its Git source resolved. Populated on list only. Absent when the
    /// CRD could not be read, when a Git source has resolved nothing yet, and
    /// for a freshly created app until the operator has written its console id
    /// back to the CRD status (that id is what the CRD is matched on).
    /// </summary>
    [JsonPropertyName("image")]
    public string? Image { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>The <c>placement</c> property.</summary>
    [JsonPropertyName("placement")]
    public WorkloadPlacementView? Placement { get; init; }

    /// <summary>The <c>ram_mib</c> property.</summary>
    [JsonPropertyName("ram_mib")]
    public required int RamMib { get; init; }

    /// <summary>The <c>replicas</c> property.</summary>
    [JsonPropertyName("replicas")]
    public required int Replicas { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public ResourceOrigin? Source { get; init; }

    /// <summary>The <c>storage_gib</c> property.</summary>
    [JsonPropertyName("storage_gib")]
    public required int StorageGib { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<string> Tags { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>updated_ready_replicas</c> property.</summary>
    [JsonPropertyName("updated_ready_replicas")]
    public required int UpdatedReadyReplicas { get; init; }

    /// <summary>The <c>updated_replicas</c> property.</summary>
    [JsonPropertyName("updated_replicas")]
    public required int UpdatedReplicas { get; init; }

    /// <summary>The <c>vcpu_millis</c> property.</summary>
    [JsonPropertyName("vcpu_millis")]
    public required int VcpuMillis { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AvailableReplicas, other.AvailableReplicas)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DesiredReplicas, other.DesiredReplicas)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(Endpoints, other.Endpoints)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Placement, other.Placement)
        && global::Hyperfluid.Equality.Equal(RamMib, other.RamMib)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(StorageGib, other.StorageGib)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(UpdatedReadyReplicas, other.UpdatedReadyReplicas)
        && global::Hyperfluid.Equality.Equal(UpdatedReplicas, other.UpdatedReplicas)
        && global::Hyperfluid.Equality.Equal(VcpuMillis, other.VcpuMillis)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AvailableReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DesiredReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoints));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Placement));
        hash.Add(global::Hyperfluid.Equality.Hash(RamMib));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageGib));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedReadyReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(VcpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
