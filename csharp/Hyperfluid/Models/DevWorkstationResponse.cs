// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DevWorkstationResponse</c> object.</summary>
public sealed partial record DevWorkstationResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// Inference provider from the live CR (<c>sapience</c> | <c>openrouter</c> |
    /// <c>claude</c>). Populated on the detail GET only (the CR read is per-resource);
    /// <c>null</c> in list responses. Drives provider-dependent UI such as the
    /// Agents tab surface (opencode chat vs Claude Code terminals).
    /// </summary>
    [JsonPropertyName("inference_provider")]
    public string? InferenceProvider { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>owner_user_id</c> property.</summary>
    [JsonPropertyName("owner_user_id")]
    public required string OwnerUserId { get; init; }

    /// <summary>
    /// Dev-server ports this workstation *declares* for preview
    /// (<c>spec.preview.ports</c>; empty by default — nothing is declared unless a
    /// template pins it). It is the picker's fallback while the live call is in
    /// flight, not the allowed set: the live set — declared plus whatever is
    /// actually listening — comes from <c>GET /api/dev/workstations/{id}/ports</c>.
    /// </summary>
    [JsonPropertyName("preview_ports")]
    public required IReadOnlyList<int> PreviewPorts { get; init; }

    /// <summary>The <c>repo_ref</c> property.</summary>
    [JsonPropertyName("repo_ref")]
    public required string RepoRef { get; init; }

    /// <summary>
    /// Primary repository. Kept as a flat field for existing clients; it is
    /// always <c>repositories[0]</c>.
    /// </summary>
    [JsonPropertyName("repo_url")]
    public required string RepoUrl { get; init; }

    /// <summary>
    /// Every repository the workstation clones, primary first.
    /// </summary>
    [JsonPropertyName("repositories")]
    public required IReadOnlyList<WorkstationRepositoryResponse> Repositories { get; init; }

    /// <summary>
    /// Secret reference used to browse repositories with the workstation's
    /// SCM credential. The credential value is never exposed.
    /// </summary>
    [JsonPropertyName("scm_secret_id")]
    public Guid? ScmSecretId { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required DevWorkstationStatusResponse Status { get; init; }

    /// <summary>
    /// Whether the workspace is backed up (ADR-0063 D2), from the live CR. Populated on the
    /// detail GET and the PATCH only; <c>null</c> in list responses.
    /// </summary>
    [JsonPropertyName("volume_backup_enabled")]
    public bool? VolumeBackupEnabled { get; init; }

    /// <summary>
    /// The backup target (its name) the workspace points go to, <c>null</c> for the platform's
    /// placement. Populated like <c>volume_backup_enabled</c>.
    /// </summary>
    [JsonPropertyName("volume_backup_target")]
    public string? VolumeBackupTarget { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DevWorkstationResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InferenceProvider, other.InferenceProvider)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OwnerUserId, other.OwnerUserId)
        && global::Hyperfluid.Equality.Equal(PreviewPorts, other.PreviewPorts)
        && global::Hyperfluid.Equality.Equal(RepoRef, other.RepoRef)
        && global::Hyperfluid.Equality.Equal(RepoUrl, other.RepoUrl)
        && global::Hyperfluid.Equality.Equal(Repositories, other.Repositories)
        && global::Hyperfluid.Equality.Equal(ScmSecretId, other.ScmSecretId)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(VolumeBackupEnabled, other.VolumeBackupEnabled)
        && global::Hyperfluid.Equality.Equal(VolumeBackupTarget, other.VolumeBackupTarget)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceProvider));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviewPorts));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoRef));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Repositories));
        hash.Add(global::Hyperfluid.Equality.Hash(ScmSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
