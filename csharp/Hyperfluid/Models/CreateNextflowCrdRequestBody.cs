// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateNextflowCrdRequestBody</c> object.</summary>
public sealed partial record CreateNextflowCrdRequestBody
{
    /// <summary>
    /// Harbor buckets the head may read and write.
    /// </summary>
    [JsonPropertyName("buckets")]
    public IReadOnlyList<string>? Buckets { get; init; }

    /// <summary>
    /// Nextflow configuration applied to every run of the environment. At most 64 KiB.
    /// </summary>
    [JsonPropertyName("config")]
    public string? Config { get; init; }

    /// <summary>
    /// Optional description.
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public NextflowEgressRequest? Egress { get; init; }

    /// <summary>The <c>head</c> property.</summary>
    [JsonPropertyName("head")]
    public NextflowHeadRequest? Head { get; init; }

    /// <summary>
    /// Must be a valid slug: lowercase letters, digits, and hyphens only;
    /// cannot start or end with a hyphen.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Override the platform Nextflow runtime image. When omitted, the platform's image is used.
    /// Replaces the platform image wholesale, including its launch wrapper and plugin allowlist.
    /// </summary>
    [JsonPropertyName("runtime_image")]
    public string? RuntimeImage { get; init; }

    /// <summary>The <c>scm</c> property.</summary>
    [JsonPropertyName("scm")]
    public NextflowScmRequest? Scm { get; init; }

    /// <summary>The <c>storage</c> property.</summary>
    [JsonPropertyName("storage")]
    public NextflowStorageRequest? Storage { get; init; }

    /// <summary>
    /// User-defined tags, under the platform
    /// tag rule: at most 20, each 1 to 64 bytes.
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>The <c>task_quota</c> property.</summary>
    [JsonPropertyName("task_quota")]
    public NextflowTaskQuotaRequest? TaskQuota { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateNextflowCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Buckets, other.Buckets)
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Head, other.Head)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(RuntimeImage, other.RuntimeImage)
        && global::Hyperfluid.Equality.Equal(Scm, other.Scm)
        && global::Hyperfluid.Equality.Equal(Storage, other.Storage)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(TaskQuota, other.TaskQuota)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Buckets));
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Head));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeImage));
        hash.Add(global::Hyperfluid.Equality.Hash(Scm));
        hash.Add(global::Hyperfluid.Equality.Hash(Storage));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskQuota));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
