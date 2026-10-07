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
/// One catalog repository entry, already filtered to a project the caller can
/// pull from.
/// </summary>
public sealed partial record CatalogRepositoryResponse
{
    /// <summary>
    /// The <c>&lt;harbor-slug&gt;</c> segment (the harbor this repo lives under).
    /// </summary>
    [JsonPropertyName("harbor")]
    public required string Harbor { get; init; }

    /// <summary>
    /// The <c>&lt;image&gt;</c> segment (the repo name within the project).
    /// </summary>
    [JsonPropertyName("image")]
    public required string Image { get; init; }

    /// <summary>
    /// The <c>&lt;project-name&gt;</c> segment (the logical project this repo lives under).
    /// </summary>
    [JsonPropertyName("project")]
    public required string Project { get; init; }

    /// <summary>
    /// Full repository path <c>&lt;harbor-slug&gt;/&lt;project-name&gt;/&lt;image&gt;</c> (the org is
    /// in the registry Host, not the path — ADR-0014 §Scoping amendment).
    /// </summary>
    [JsonPropertyName("repository")]
    public required string Repository { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CatalogRepositoryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Harbor, other.Harbor)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Project, other.Project)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Harbor));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Project));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
