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
/// Per-project usage rollup within the registry (counts + best-effort size).
/// </summary>
public sealed partial record RegistryProjectUsageResponse
{
    /// <summary>
    /// Best-effort sum of manifest sizes (<c>config + layers</c>) across this
    /// project's tags, in bytes. **Approximate** — see
    /// [<c>byte_usage_pending</c>](RegistryUsageResponse::byte_usage_pending).
    /// </summary>
    [JsonPropertyName("approximate_size_bytes")]
    public required long ApproximateSizeBytes { get; init; }

    /// <summary>
    /// The <c>&lt;project-name&gt;</c> segment.
    /// </summary>
    [JsonPropertyName("project")]
    public required string Project { get; init; }

    /// <summary>
    /// Number of repositories under this project (the caller can pull from).
    /// </summary>
    [JsonPropertyName("repository_count")]
    public required long RepositoryCount { get; init; }

    /// <summary>
    /// Total number of tags across this project's repositories.
    /// </summary>
    [JsonPropertyName("tag_count")]
    public required long TagCount { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegistryProjectUsageResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApproximateSizeBytes, other.ApproximateSizeBytes)
        && global::Hyperfluid.Equality.Equal(Project, other.Project)
        && global::Hyperfluid.Equality.Equal(RepositoryCount, other.RepositoryCount)
        && global::Hyperfluid.Equality.Equal(TagCount, other.TagCount)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApproximateSizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Project));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryCount));
        hash.Add(global::Hyperfluid.Equality.Hash(TagCount));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
