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
/// A pre-baked agent the user can pick from the dropdown. The catalog is the
/// built-in defaults below MERGED with any <c>Agent</c> custom resources an org has
/// applied; the frontend renders one option per entry and keys the workspace
/// layout off <c>layout</c>.
/// </summary>
public sealed partial record CatalogItem
{
    /// <summary>The <c>default_system_prompt</c> property.</summary>
    [JsonPropertyName("default_system_prompt")]
    public required string DefaultSystemPrompt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// Workspace layout the console renders for this agent's sessions:
    /// <c>code</c> | <c>cve</c> | <c>redteam</c> | <c>review</c> | <c>test</c>. Unknown values fall
    /// back to the conversational <c>code</c> layout on the frontend.
    /// </summary>
    [JsonPropertyName("layout")]
    public required string Layout { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Optional one-click scan prompt the dashboard layouts send. <c>None</c> for
    /// the built-ins (they use their own baked-in prompt).
    /// </summary>
    [JsonPropertyName("scan_prompt")]
    public string? ScanPrompt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CatalogItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultSystemPrompt, other.DefaultSystemPrompt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Layout, other.Layout)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ScanPrompt, other.ScanPrompt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultSystemPrompt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Layout));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ScanPrompt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
