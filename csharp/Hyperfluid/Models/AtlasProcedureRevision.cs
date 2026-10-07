// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasProcedureRevision</c> object.</summary>
public sealed partial record AtlasProcedureRevision
{
    /// <summary>The <c>actor_id</c> property.</summary>
    [JsonPropertyName("actor_id")]
    public Guid? ActorId { get; init; }

    /// <summary>The <c>content</c> property.</summary>
    [JsonPropertyName("content")]
    public required AtlasSaveEntry Content { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>revision</c> property.</summary>
    [JsonPropertyName("revision")]
    public required long Revision { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasProcedureRevision? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActorId, other.ActorId)
        && global::Hyperfluid.Equality.Equal(Content, other.Content)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActorId));
        hash.Add(global::Hyperfluid.Equality.Hash(Content));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
