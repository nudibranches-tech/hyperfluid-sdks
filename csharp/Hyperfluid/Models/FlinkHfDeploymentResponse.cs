// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FlinkHfDeploymentResponse</c> object.</summary>
public sealed partial record FlinkHfDeploymentResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>created_by</c> property.</summary>
    [JsonPropertyName("created_by")]
    public Guid? CreatedBy { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>job_state</c> property.</summary>
    [JsonPropertyName("job_state")]
    public string? JobState { get; init; }

    /// <summary>The <c>last_checkpoint_at</c> property.</summary>
    [JsonPropertyName("last_checkpoint_at")]
    public DateTimeOffset? LastCheckpointAt { get; init; }

    /// <summary>The <c>last_savepoint_path</c> property.</summary>
    [JsonPropertyName("last_savepoint_path")]
    public string? LastSavepointPath { get; init; }

    /// <summary>The <c>lifecycle_state</c> property.</summary>
    [JsonPropertyName("lifecycle_state")]
    public string? LifecycleState { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required FlinkDeploymentModeDto Mode { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>The <c>ram_mib</c> property.</summary>
    [JsonPropertyName("ram_mib")]
    public required long RamMib { get; init; }

    /// <summary>
    /// The request as it was sent: no default is added to it.
    /// </summary>
    [JsonPropertyName("spec")]
    public required IReadOnlyDictionary<string, JsonNode> Spec { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>
    /// The footprint counted against the organization's compute quota, at the deployment's
    /// ceiling.
    /// </summary>
    [JsonPropertyName("vcpu_millis")]
    public required long VcpuMillis { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkHfDeploymentResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatedBy, other.CreatedBy)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(JobState, other.JobState)
        && global::Hyperfluid.Equality.Equal(LastCheckpointAt, other.LastCheckpointAt)
        && global::Hyperfluid.Equality.Equal(LastSavepointPath, other.LastSavepointPath)
        && global::Hyperfluid.Equality.Equal(LifecycleState, other.LifecycleState)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(RamMib, other.RamMib)
        && global::Hyperfluid.Equality.Equal(Spec, other.Spec)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(VcpuMillis, other.VcpuMillis)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(JobState));
        hash.Add(global::Hyperfluid.Equality.Hash(LastCheckpointAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSavepointPath));
        hash.Add(global::Hyperfluid.Equality.Hash(LifecycleState));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(RamMib));
        hash.Add(global::Hyperfluid.Equality.Hash(Spec));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(VcpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
