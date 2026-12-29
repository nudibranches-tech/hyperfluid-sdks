// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateHfRabbitMqCrdRequestBody</c> object.</summary>
public sealed partial record CreateHfRabbitMqCrdRequestBody
{
    /// <summary>
    /// Optional description.
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>
    /// RabbitMQ container image. Omit to use the platform's image, and to follow it when it
    /// changes.
    /// </summary>
    [JsonPropertyName("image")]
    public string? Image { get; init; }

    /// <summary>
    /// Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
    /// with a letter or digit, only letters/digits/hyphens in between.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Optional plugins to enable, from the fixed allowlist.
    /// </summary>
    [JsonPropertyName("plugins")]
    public IReadOnlyList<RabbitMqPlugin>? Plugins { get; init; }

    /// <summary>
    /// Number of broker nodes: 1, 3 or 5. Omit to use the platform default, and to follow it when
    /// it changes.
    /// </summary>
    [JsonPropertyName("replicas")]
    public int? Replicas { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public ResourceRequirementsSpec? Resources { get; init; }

    /// <summary>
    /// Volume size per node, a whole Kubernetes quantity such as "20Gi". Omit
    /// to track the platform default.
    /// </summary>
    [JsonPropertyName("storage")]
    public string? Storage { get; init; }

    /// <summary>
    /// User-defined tags.
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateHfRabbitMqCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Plugins, other.Plugins)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Storage, other.Storage)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Plugins));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Storage));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
