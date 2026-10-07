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
/// Create a harbor registry, optionally with its first skills in the same call.
/// </summary>
public sealed partial record CreateSkillRegistryRequest
{
    /// <summary>
    /// Pre-check this registry in the workstation create wizard.
    /// </summary>
    [JsonPropertyName("auto_attach")]
    public bool? AutoAttach { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>
    /// Slug: <c>[a-z0-9][a-z0-9-]*</c>, at most 63 characters, and never containing
    /// <c>--</c> (that pair separates registry from skill in the in-pod directory
    /// name, so it must not appear inside either half).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// <c>REGISTRY.md</c> content.
    /// </summary>
    [JsonPropertyName("root_doc")]
    public string? RootDoc { get; init; }

    /// <summary>
    /// Skills created together with the registry. A registry with only a root
    /// doc is valid, so this may be empty.
    /// </summary>
    [JsonPropertyName("skills")]
    public IReadOnlyList<CreateSkillRequest>? Skills { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateSkillRegistryRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AutoAttach, other.AutoAttach)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(RootDoc, other.RootDoc)
        && global::Hyperfluid.Equality.Equal(Skills, other.Skills)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AutoAttach));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(RootDoc));
        hash.Add(global::Hyperfluid.Equality.Hash(Skills));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
