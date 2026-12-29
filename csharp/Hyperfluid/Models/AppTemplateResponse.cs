// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AppTemplateResponse</c> object.</summary>
public sealed partial record AppTemplateResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// Retired version: existing instances keep it, new ones are refused.
    /// </summary>
    [JsonPropertyName("deprecated")]
    public bool? Deprecated { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>The <c>icon</c> property.</summary>
    [JsonPropertyName("icon")]
    public string? Icon { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>license</c> property.</summary>
    [JsonPropertyName("license")]
    public string? License { get; init; }

    /// <summary>The <c>maintainer</c> property.</summary>
    [JsonPropertyName("maintainer")]
    public string? Maintainer { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Run-once: at most one instance of this template may exist per environment.
    /// </summary>
    [JsonPropertyName("singleton")]
    public required bool Singleton { get; init; }

    /// <summary>The <c>source_url</c> property.</summary>
    [JsonPropertyName("source_url")]
    public string? SourceUrl { get; init; }

    /// <summary>The <c>spec</c> property.</summary>
    [JsonPropertyName("spec")]
    public required JsonNode Spec { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<string> Tags { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AppTemplateResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Deprecated, other.Deprecated)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Icon, other.Icon)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(License, other.License)
        && global::Hyperfluid.Equality.Equal(Maintainer, other.Maintainer)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Singleton, other.Singleton)
        && global::Hyperfluid.Equality.Equal(SourceUrl, other.SourceUrl)
        && global::Hyperfluid.Equality.Equal(Spec, other.Spec)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Deprecated));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Icon));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(License));
        hash.Add(global::Hyperfluid.Equality.Hash(Maintainer));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Singleton));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Spec));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
