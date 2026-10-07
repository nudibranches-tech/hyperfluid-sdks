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
/// A registry with all of its skills — the editor's payload.
/// </summary>
public sealed partial record SkillRegistryResponse
{
    /// <summary>
    /// Console policy: the create wizard pre-checks this registry. Always
    /// <c>false</c> for a platform registry other than the stock essentials one,
    /// which the wizard pre-checks by name.
    /// </summary>
    [JsonPropertyName("auto_attach")]
    public required bool AutoAttach { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public DateTimeOffset? CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>
    /// <c>null</c> for a platform registry (no DB row; address it by <c>name</c>).
    /// </summary>
    [JsonPropertyName("id")]
    public Guid? Id { get; init; }

    /// <summary>
    /// Slug. Immutable once created: it is the CR name and the in-pod mount
    /// directory, so renaming would move every attached workstation's path.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// <c>true</c> for platform registries: they are installed by the chart and no
    /// console call can change them.
    /// </summary>
    [JsonPropertyName("read_only")]
    public required bool ReadOnly { get; init; }

    /// <summary>
    /// Bumped on every mutation; stamped onto the projected CR so the operator
    /// can tell a real change from a re-apply.
    /// </summary>
    [JsonPropertyName("revision")]
    public required long Revision { get; init; }

    /// <summary>
    /// <c>REGISTRY.md</c> — registry-level instructions merged into the agent's
    /// system context.
    /// </summary>
    [JsonPropertyName("root_doc")]
    public string? RootDoc { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required SkillRegistryScopeDto Scope { get; init; }

    /// <summary>The <c>skills</c> property.</summary>
    [JsonPropertyName("skills")]
    public required IReadOnlyList<SkillResponse> Skills { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public DateTimeOffset? UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SkillRegistryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AutoAttach, other.AutoAttach)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ReadOnly, other.ReadOnly)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(RootDoc, other.RootDoc)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(Skills, other.Skills)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AutoAttach));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(RootDoc));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(Skills));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
