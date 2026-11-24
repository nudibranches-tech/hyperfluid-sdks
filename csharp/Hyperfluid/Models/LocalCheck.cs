// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>LocalCheck</c> object.</summary>
public sealed partial record LocalCheck
{
    /// <summary>The <c>agent_id</c> property.</summary>
    [JsonPropertyName("agent_id")]
    public required string AgentId { get; init; }

    /// <summary>
    /// Always <c>null</c> in v1 (<c>method: "source"</c>); serialized as <c>null</c>.
    /// </summary>
    [JsonPropertyName("artifact")]
    public string? Artifact { get; init; }

    /// <summary>The <c>invariant</c> property.</summary>
    [JsonPropertyName("invariant")]
    public required string Invariant { get; init; }

    /// <summary>The <c>method</c> property.</summary>
    [JsonPropertyName("method")]
    public required CheckMethod Method { get; init; }

    /// <summary>The <c>result</c> property.</summary>
    [JsonPropertyName("result")]
    public required string Result { get; init; }

    /// <summary>The <c>reviewed_paths</c> property.</summary>
    [JsonPropertyName("reviewed_paths")]
    public required IReadOnlyList<string> ReviewedPaths { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LocalCheck? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AgentId, other.AgentId)
        && global::Hyperfluid.Equality.Equal(Artifact, other.Artifact)
        && global::Hyperfluid.Equality.Equal(Invariant, other.Invariant)
        && global::Hyperfluid.Equality.Equal(Method, other.Method)
        && global::Hyperfluid.Equality.Equal(Result, other.Result)
        && global::Hyperfluid.Equality.Equal(ReviewedPaths, other.ReviewedPaths)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AgentId));
        hash.Add(global::Hyperfluid.Equality.Hash(Artifact));
        hash.Add(global::Hyperfluid.Equality.Hash(Invariant));
        hash.Add(global::Hyperfluid.Equality.Hash(Method));
        hash.Add(global::Hyperfluid.Equality.Hash(Result));
        hash.Add(global::Hyperfluid.Equality.Hash(ReviewedPaths));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
