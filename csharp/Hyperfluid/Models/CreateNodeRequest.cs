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
/// Creates a group or a product; a part is declared in the repository, not created here.
/// </summary>
public sealed partial record CreateNodeRequest
{
    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required NodeKind Kind { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>new_owner_team</c> property.</summary>
    [JsonPropertyName("new_owner_team")]
    public NewOwnerTeam? NewOwnerTeam { get; init; }

    /// <summary>
    /// The team that owns it, one of the caller's. Exactly one of this and <c>new_owner_team</c>.
    /// </summary>
    [JsonPropertyName("owner_group_id")]
    public Guid? OwnerGroupId { get; init; }

    /// <summary>
    /// The group to put it in; absent for the root.
    /// </summary>
    [JsonPropertyName("parent_id")]
    public Guid? ParentId { get; init; }

    /// <summary>The <c>seed</c> property.</summary>
    [JsonPropertyName("seed")]
    public NodeSeed? Seed { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>start_from</c> property.</summary>
    [JsonPropertyName("start_from")]
    public SeedFrom? StartFrom { get; init; }

    /// <summary>
    /// A product's steward; a group has none.
    /// </summary>
    [JsonPropertyName("steward_group_id")]
    public Guid? StewardGroupId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateNodeRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NewOwnerTeam, other.NewOwnerTeam)
        && global::Hyperfluid.Equality.Equal(OwnerGroupId, other.OwnerGroupId)
        && global::Hyperfluid.Equality.Equal(ParentId, other.ParentId)
        && global::Hyperfluid.Equality.Equal(Seed, other.Seed)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(StartFrom, other.StartFrom)
        && global::Hyperfluid.Equality.Equal(StewardGroupId, other.StewardGroupId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NewOwnerTeam));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerGroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(ParentId));
        hash.Add(global::Hyperfluid.Equality.Hash(Seed));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(StartFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(StewardGroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
