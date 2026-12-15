// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodeProfileResponse</c> object.</summary>
public sealed partial record CodeProfileResponse
{
    /// <summary>
    /// The caller may edit and delete it. Never for a managed profile.
    /// </summary>
    [JsonPropertyName("can_edit")]
    public required bool CanEdit { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>docker</c> property.</summary>
    [JsonPropertyName("docker")]
    public bool? Docker { get; init; }

    /// <summary>The <c>idle_timeout_minutes</c> property.</summary>
    [JsonPropertyName("idle_timeout_minutes")]
    public int? IdleTimeoutMinutes { get; init; }

    /// <summary>
    /// The platform feature that keeps this profile in sync itself. It is
    /// listed only on request (<c>include_managed</c>), and the update and delete
    /// routes refuse it (409 <c>PROFILE_MANAGED</c>). Absent on every other profile.
    /// </summary>
    [JsonPropertyName("managed_by")]
    public string? ManagedBy { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>network</c> property.</summary>
    [JsonPropertyName("network")]
    public required CodeNetworkDto Network { get; init; }

    /// <summary>The <c>openrouter_key</c> property.</summary>
    [JsonPropertyName("openrouter_key")]
    public CodeSecretRefDto? OpenrouterKey { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public CodeOwnerDto? Owner { get; init; }

    /// <summary>The <c>secrets</c> property.</summary>
    [JsonPropertyName("secrets")]
    public required IReadOnlyList<CodeSecretVariableDto> Secrets { get; init; }

    /// <summary>
    /// The service account (by name) sessions run as; absent = one per
    /// session.
    /// </summary>
    [JsonPropertyName("service_account")]
    public string? ServiceAccount { get; init; }

    /// <summary>The <c>setup_script</c> property.</summary>
    [JsonPropertyName("setup_script")]
    public string? SetupScript { get; init; }

    /// <summary>The <c>sharing</c> property.</summary>
    [JsonPropertyName("sharing")]
    public required CodeProfileSharingDto Sharing { get; init; }

    /// <summary>The <c>size</c> property.</summary>
    [JsonPropertyName("size")]
    public CodeSandboxSizeDto? Size { get; init; }

    /// <summary>
    /// The registries the profile's sessions mount.
    /// </summary>
    [JsonPropertyName("skill_registries")]
    public IReadOnlyList<SkillRegistryRefDto>? SkillRegistries { get; init; }

    /// <summary>The <c>variables</c> property.</summary>
    [JsonPropertyName("variables")]
    public required IReadOnlyList<CodeVariableDto> Variables { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeProfileResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanEdit, other.CanEdit)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Docker, other.Docker)
        && global::Hyperfluid.Equality.Equal(IdleTimeoutMinutes, other.IdleTimeoutMinutes)
        && global::Hyperfluid.Equality.Equal(ManagedBy, other.ManagedBy)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(OpenrouterKey, other.OpenrouterKey)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(Secrets, other.Secrets)
        && global::Hyperfluid.Equality.Equal(ServiceAccount, other.ServiceAccount)
        && global::Hyperfluid.Equality.Equal(SetupScript, other.SetupScript)
        && global::Hyperfluid.Equality.Equal(Sharing, other.Sharing)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(SkillRegistries, other.SkillRegistries)
        && global::Hyperfluid.Equality.Equal(Variables, other.Variables)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanEdit));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Docker));
        hash.Add(global::Hyperfluid.Equality.Hash(IdleTimeoutMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenrouterKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(Secrets));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccount));
        hash.Add(global::Hyperfluid.Equality.Hash(SetupScript));
        hash.Add(global::Hyperfluid.Equality.Hash(Sharing));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(SkillRegistries));
        hash.Add(global::Hyperfluid.Equality.Hash(Variables));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
