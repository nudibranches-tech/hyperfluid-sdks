// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateDevWorkstationRequest</c> object.</summary>
public sealed partial record CreateDevWorkstationRequest
{
    /// <summary>
    /// Repositories cloned alongside the primary one, each into its own directory
    /// under <c>/workspace</c>. Every entry must use the same <c>repo_provider</c> as the
    /// primary: one SCM credential covers the whole workstation.
    /// </summary>
    [JsonPropertyName("additional_repositories")]
    public IReadOnlyList<WorkstationRepositoryInput>? AdditionalRepositories { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// Provider-qualified opencode model id the agent defaults to, e.g.
    /// <c>&lt;provider&gt;/&lt;model&gt;</c>. When omitted,
    /// the workstation entrypoint's curated default for the provider applies.
    /// </summary>
    [JsonPropertyName("inference_model")]
    public string? InferenceModel { get; init; }

    /// <summary>
    /// Inference provider for the agent: <c>sapience</c> (in-cluster LLMaaS, default),
    /// <c>openrouter</c> (external), or <c>claude</c> (Claude Code as the workstation
    /// agent, Anthropic API). Omitted/empty falls back to <c>sapience</c>.
    /// </summary>
    [JsonPropertyName("inference_provider")]
    public string? InferenceProvider { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Run a Docker engine in the workstation. Omitted takes the platform default;
    /// <c>false</c> opts this workstation out.
    /// </summary>
    [JsonPropertyName("oci_enabled")]
    public bool? OciEnabled { get; init; }

    /// <summary>
    /// Optional size of the Block PVC for the OCI store (e.g. "20Gi"). Defaults to
    /// "20Gi" when oci_enabled is true and size is unset. Only used when enabled.
    /// </summary>
    [JsonPropertyName("oci_store_size")]
    public string? OciStoreSize { get; init; }

    /// <summary>
    /// With <c>inference_provider: claude</c> and a key: the workstation's opencode
    /// (the agent chat) also answers, through opencode's native <c>anthropic</c>
    /// provider, on that key; <c>inference_model</c> is then an Anthropic model id.
    /// Refused with any other provider or without a key. Omitted is off.
    /// </summary>
    [JsonPropertyName("opencode_anthropic")]
    public bool? OpencodeAnthropic { get; init; }

    /// <summary>
    /// Id of a Passe Partout secret of type <c>plaintext</c> holding the external
    /// provider API key (<c>sk-or-...</c> for OpenRouter, <c>sk-ant-...</c> for Claude).
    /// Required when <c>inference_provider</c> is <c>openrouter</c>; optional for
    /// <c>claude</c> (without it the user signs in interactively in the TUI).
    /// </summary>
    [JsonPropertyName("openrouter_key_secret_id")]
    public Guid? OpenrouterKeySecretId { get; init; }

    /// <summary>
    /// SCM provider: <c>github</c> (external, default), <c>gitlab</c> (external) or
    /// <c>forgejo</c> (in-cluster forge). <c>gitlab</c> covers gitlab.com and a
    /// self-managed instance alike; which one is decided by the instance URL on
    /// the <c>scm_secret_id</c> credential, not here.
    /// </summary>
    [JsonPropertyName("repo_provider")]
    public string? RepoProvider { get; init; }

    /// <summary>The <c>repo_ref</c> property.</summary>
    [JsonPropertyName("repo_ref")]
    public string? RepoRef { get; init; }

    /// <summary>The <c>repo_url</c> property.</summary>
    [JsonPropertyName("repo_url")]
    public required string RepoUrl { get; init; }

    /// <summary>
    /// A restore point (<c>GET /volume-backups</c>) of a workspace to start the new workstation's
    /// <c>/workspace</c> volume from. The restore is started before the workstation
    /// and holds the volume until it is done. The caller must own the point, or hold
    /// <c>volume_backup:manage_workspaces</c> (audited), and hold <c>volume_backup:restore</c>. <c>409</c>
    /// when the point is not complete.
    /// </summary>
    [JsonPropertyName("restore_workspace_from")]
    public string? RestoreWorkspaceFrom { get; init; }

    /// <summary>
    /// Id of a Passe Partout secret of type <c>scm_credential</c> holding the git token.
    /// Required for <c>github</c> and <c>gitlab</c>, where it also carries the instance URL
    /// that identifies a self-managed GitLab; omit for an in-cluster <c>forgejo</c>
    /// workstation — the platform mints a token from the owner's OIDC identity.
    /// </summary>
    [JsonPropertyName("scm_secret_id")]
    public Guid? ScmSecretId { get; init; }

    /// <summary>
    /// Id of a Hyperfluid Service-Account to authenticate hfctl with inside the
    /// workstation pod. When set, the platform resolves the SA credentials and
    /// mounts them at /run/secrets/hfctl/sa.json. Optional.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    public Guid? ServiceAccountId { get; init; }

    /// <summary>
    /// Skill registries to attach, by name + scope. Harbor-scoped
    /// entries must already exist in this harbor; platform ones are the stock
    /// registries the chart installs.
    /// </summary>
    [JsonPropertyName("skill_registries")]
    public IReadOnlyList<SkillRegistryRefDto>? SkillRegistries { get; init; }

    /// <summary>
    /// Name of a workstation template to build the environment from. The template
    /// is read at creation: its base image and setup script are copied into the
    /// workstation. When absent, the workstation uses the platform default base, no
    /// extra setup.
    /// </summary>
    [JsonPropertyName("template_ref")]
    public string? TemplateRef { get; init; }

    /// <summary>
    /// Template version to pin. When set alongside <c>template_ref</c>, the resolve
    /// step checks that the template's version matches this value. When absent,
    /// the current version is used and recorded.
    /// </summary>
    [JsonPropertyName("template_version")]
    public string? TemplateVersion { get; init; }

    /// <summary>The <c>volume_backup</c> property.</summary>
    [JsonPropertyName("volume_backup")]
    public VolumeBackupInput? VolumeBackup { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateDevWorkstationRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AdditionalRepositories, other.AdditionalRepositories)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(InferenceModel, other.InferenceModel)
        && global::Hyperfluid.Equality.Equal(InferenceProvider, other.InferenceProvider)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OciEnabled, other.OciEnabled)
        && global::Hyperfluid.Equality.Equal(OciStoreSize, other.OciStoreSize)
        && global::Hyperfluid.Equality.Equal(OpencodeAnthropic, other.OpencodeAnthropic)
        && global::Hyperfluid.Equality.Equal(OpenrouterKeySecretId, other.OpenrouterKeySecretId)
        && global::Hyperfluid.Equality.Equal(RepoProvider, other.RepoProvider)
        && global::Hyperfluid.Equality.Equal(RepoRef, other.RepoRef)
        && global::Hyperfluid.Equality.Equal(RepoUrl, other.RepoUrl)
        && global::Hyperfluid.Equality.Equal(RestoreWorkspaceFrom, other.RestoreWorkspaceFrom)
        && global::Hyperfluid.Equality.Equal(ScmSecretId, other.ScmSecretId)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(SkillRegistries, other.SkillRegistries)
        && global::Hyperfluid.Equality.Equal(TemplateRef, other.TemplateRef)
        && global::Hyperfluid.Equality.Equal(TemplateVersion, other.TemplateVersion)
        && global::Hyperfluid.Equality.Equal(VolumeBackup, other.VolumeBackup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalRepositories));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceModel));
        hash.Add(global::Hyperfluid.Equality.Hash(InferenceProvider));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OciEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(OciStoreSize));
        hash.Add(global::Hyperfluid.Equality.Hash(OpencodeAnthropic));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenrouterKeySecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoProvider));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoRef));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(RestoreWorkspaceFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(ScmSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(SkillRegistries));
        hash.Add(global::Hyperfluid.Equality.Hash(TemplateRef));
        hash.Add(global::Hyperfluid.Equality.Hash(TemplateVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
