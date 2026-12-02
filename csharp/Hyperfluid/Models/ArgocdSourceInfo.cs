// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdSourceInfo</c> object.</summary>
public sealed partial record ArgocdSourceInfo
{
    /// <summary>The <c>chart</c> property.</summary>
    [JsonPropertyName("chart")]
    public string? Chart { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required ArgocdSourceKind Kind { get; init; }

    /// <summary>The <c>multi_source</c> property.</summary>
    [JsonPropertyName("multi_source")]
    public required bool MultiSource { get; init; }

    /// <summary>The <c>original_revision</c> property.</summary>
    [JsonPropertyName("original_revision")]
    public string? OriginalRevision { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>
    /// Without userinfo, query or fragment.
    /// </summary>
    [JsonPropertyName("repo_url")]
    public required string RepoUrl { get; init; }

    /// <summary>The <c>synced_revision</c> property.</summary>
    [JsonPropertyName("synced_revision")]
    public string? SyncedRevision { get; init; }

    /// <summary>The <c>target_revision</c> property.</summary>
    [JsonPropertyName("target_revision")]
    public required string TargetRevision { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdSourceInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Chart, other.Chart)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(MultiSource, other.MultiSource)
        && global::Hyperfluid.Equality.Equal(OriginalRevision, other.OriginalRevision)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(RepoUrl, other.RepoUrl)
        && global::Hyperfluid.Equality.Equal(SyncedRevision, other.SyncedRevision)
        && global::Hyperfluid.Equality.Equal(TargetRevision, other.TargetRevision)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Chart));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(MultiSource));
        hash.Add(global::Hyperfluid.Equality.Hash(OriginalRevision));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(SyncedRevision));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetRevision));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
