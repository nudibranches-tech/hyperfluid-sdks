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
/// An image whose entries may miss vulnerabilities.
/// </summary>
public sealed partial record IncompleteImage
{
    /// <summary>
    /// Absent while the cluster has not resolved the image yet.
    /// </summary>
    [JsonPropertyName("digest")]
    public string? Digest { get; init; }

    /// <summary>
    /// The environment's slug; absent for a workload outside any environment.
    /// </summary>
    [JsonPropertyName("environment")]
    public string? Environment { get; init; }

    /// <summary>The <c>image</c> property.</summary>
    [JsonPropertyName("image")]
    public required string Image { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required WorkloadKind Kind { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public required string Namespace { get; init; }

    /// <summary>The <c>workload</c> property.</summary>
    [JsonPropertyName("workload")]
    public required string Workload { get; init; }

    /// <summary>
    /// At least one.
    /// </summary>
    [JsonPropertyName("reasons")]
    public required IReadOnlyList<IncompleteReason> Reasons { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IncompleteImage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(Environment, other.Environment)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(Workload, other.Workload)
        && global::Hyperfluid.Equality.Equal(Reasons, other.Reasons)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(Environment));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(Workload));
        hash.Add(global::Hyperfluid.Equality.Hash(Reasons));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
