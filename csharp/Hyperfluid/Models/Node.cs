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
/// A node of the Tree as stored. The fields of the other kinds are absent.
/// </summary>
public sealed partial record Node
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>created_by</c> property.</summary>
    [JsonPropertyName("created_by")]
    public required Guid CreatedBy { get; init; }

    /// <summary>
    /// The harbor of the catalog the node belongs to (ADR-0060 D12).
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// Product: the commit of <c>main</c> the index was last built from.
    /// </summary>
    [JsonPropertyName("indexed_sha")]
    public string? IndexedSha { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required NodeKind Kind { get; init; }

    /// <summary>The <c>main_branch</c> property.</summary>
    [JsonPropertyName("main_branch")]
    public string? MainBranch { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>owner_group_id</c> property.</summary>
    [JsonPropertyName("owner_group_id")]
    public Guid? OwnerGroupId { get; init; }

    /// <summary>The <c>parent_id</c> property.</summary>
    [JsonPropertyName("parent_id")]
    public Guid? ParentId { get; init; }

    /// <summary>The <c>part_kind</c> property.</summary>
    [JsonPropertyName("part_kind")]
    public PartKind? PartKind { get; init; }

    /// <summary>
    /// Part: its directory in the repository.
    /// </summary>
    [JsonPropertyName("part_path")]
    public string? PartPath { get; init; }

    /// <summary>The <c>release_mode</c> property.</summary>
    [JsonPropertyName("release_mode")]
    public ReleaseMode? ReleaseMode { get; init; }

    /// <summary>
    /// Product: the repository, created with the forge.
    /// </summary>
    [JsonPropertyName("repo_name")]
    public string? RepoName { get; init; }

    /// <summary>
    /// Product: where the product sits in its repository (a monorepo has several).
    /// </summary>
    [JsonPropertyName("repo_path")]
    public string? RepoPath { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>spec_hash</c> property.</summary>
    [JsonPropertyName("spec_hash")]
    public string? SpecHash { get; init; }

    /// <summary>
    /// Product: the version of the Spec at the head; 0 before the first merge.
    /// </summary>
    [JsonPropertyName("spec_version")]
    public required int SpecVersion { get; init; }

    /// <summary>
    /// A group has none.
    /// </summary>
    [JsonPropertyName("steward_group_id")]
    public Guid? StewardGroupId { get; init; }

    /// <summary>
    /// Once a steward was set, technical and code approvals never fall back to the owner.
    /// </summary>
    [JsonPropertyName("steward_required")]
    public required bool StewardRequired { get; init; }

    /// <summary>
    /// Product: the template it was created from; absent when it started from no template.
    /// </summary>
    [JsonPropertyName("template")]
    public string? Template { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Node? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatedBy, other.CreatedBy)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IndexedSha, other.IndexedSha)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(MainBranch, other.MainBranch)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OwnerGroupId, other.OwnerGroupId)
        && global::Hyperfluid.Equality.Equal(ParentId, other.ParentId)
        && global::Hyperfluid.Equality.Equal(PartKind, other.PartKind)
        && global::Hyperfluid.Equality.Equal(PartPath, other.PartPath)
        && global::Hyperfluid.Equality.Equal(ReleaseMode, other.ReleaseMode)
        && global::Hyperfluid.Equality.Equal(RepoName, other.RepoName)
        && global::Hyperfluid.Equality.Equal(RepoPath, other.RepoPath)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(SpecHash, other.SpecHash)
        && global::Hyperfluid.Equality.Equal(SpecVersion, other.SpecVersion)
        && global::Hyperfluid.Equality.Equal(StewardGroupId, other.StewardGroupId)
        && global::Hyperfluid.Equality.Equal(StewardRequired, other.StewardRequired)
        && global::Hyperfluid.Equality.Equal(Template, other.Template)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IndexedSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(MainBranch));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerGroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(ParentId));
        hash.Add(global::Hyperfluid.Equality.Hash(PartKind));
        hash.Add(global::Hyperfluid.Equality.Hash(PartPath));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseMode));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoName));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecHash));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(StewardGroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(StewardRequired));
        hash.Add(global::Hyperfluid.Equality.Hash(Template));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
