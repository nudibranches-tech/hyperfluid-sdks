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
/// One step in the activity of a Change. <c>kind</c> is the event's word (<c>created</c>, <c>edited</c>,
/// <c>run_finished</c>, <c>built</c>, <c>submitted</c>, <c>approved</c>, <c>apply_queued</c>, <c>applied</c>, <c>released</c>,
/// <c>pinned</c>, <c>signed_off</c>, <c>shipped</c>, <c>closed</c>…); the console puts it into words with <c>data</c>.
/// </summary>
public sealed partial record ChangeEventView
{
    /// <summary>The <c>actor_id</c> property.</summary>
    [JsonPropertyName("actor_id")]
    public Guid? ActorId { get; init; }

    /// <summary>
    /// <c>human</c>, <c>ai</c>, <c>forge</c> or <c>system</c>.
    /// </summary>
    [JsonPropertyName("actor_kind")]
    public required string ActorKind { get; init; }

    /// <summary>The <c>agent</c> property.</summary>
    [JsonPropertyName("agent")]
    public EventAgent? Agent { get; init; }

    /// <summary>The <c>at</c> property.</summary>
    [JsonPropertyName("at")]
    public required DateTimeOffset At { get; init; }

    /// <summary>The <c>data</c> property.</summary>
    [JsonPropertyName("data")]
    public required IReadOnlyDictionary<string, JsonNode> Data { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>
    /// The person an AI or a system step acted for.
    /// </summary>
    [JsonPropertyName("on_behalf_of")]
    public Guid? OnBehalfOf { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChangeEventView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActorId, other.ActorId)
        && global::Hyperfluid.Equality.Equal(ActorKind, other.ActorKind)
        && global::Hyperfluid.Equality.Equal(Agent, other.Agent)
        && global::Hyperfluid.Equality.Equal(At, other.At)
        && global::Hyperfluid.Equality.Equal(Data, other.Data)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(OnBehalfOf, other.OnBehalfOf)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActorId));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Agent));
        hash.Add(global::Hyperfluid.Equality.Hash(At));
        hash.Add(global::Hyperfluid.Equality.Hash(Data));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(OnBehalfOf));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
