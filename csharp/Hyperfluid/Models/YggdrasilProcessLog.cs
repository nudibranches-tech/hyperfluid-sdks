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
/// Audit payload for one step of Yggdrasil's process. <c>action</c> is a stable machine key
/// (<c>approved</c>, <c>approval_dismissed</c>, <c>apply_queued</c>, <c>applied</c>, <c>apply_bounced</c>, <c>release_cut</c>,
/// <c>signed_off</c>, <c>pinned</c>, <c>returned</c>, <c>run_started</c>, <c>shipped</c>); <c>actor_kind</c> is <c>human</c>, <c>ai</c> or
/// <c>system</c>; <c>on_behalf_of</c> names the person a job or the AI acted for. <c>details</c> carries the
/// step's own facts as strings (a layer, a hash, a release number, an environment, "no second
/// person" under Solo), never a credential or file content.
/// </summary>
public sealed partial record YggdrasilProcessLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>The <c>actor_id</c> property.</summary>
    [JsonPropertyName("actor_id")]
    public Guid? ActorId { get; init; }

    /// <summary>The <c>actor_kind</c> property.</summary>
    [JsonPropertyName("actor_kind")]
    public required string ActorKind { get; init; }

    /// <summary>The <c>change_id</c> property.</summary>
    [JsonPropertyName("change_id")]
    public Guid? ChangeId { get; init; }

    /// <summary>The <c>details</c> property.</summary>
    [JsonPropertyName("details")]
    public required IReadOnlyDictionary<string, JsonNode> Details { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>on_behalf_of</c> property.</summary>
    [JsonPropertyName("on_behalf_of")]
    public Guid? OnBehalfOf { get; init; }

    /// <summary>The <c>product_id</c> property.</summary>
    [JsonPropertyName("product_id")]
    public required Guid ProductId { get; init; }

    /// <summary>The <c>release_id</c> property.</summary>
    [JsonPropertyName("release_id")]
    public Guid? ReleaseId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(YggdrasilProcessLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(ActorId, other.ActorId)
        && global::Hyperfluid.Equality.Equal(ActorKind, other.ActorKind)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(Details, other.Details)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(OnBehalfOf, other.OnBehalfOf)
        && global::Hyperfluid.Equality.Equal(ProductId, other.ProductId)
        && global::Hyperfluid.Equality.Equal(ReleaseId, other.ReleaseId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorId));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Details));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(OnBehalfOf));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductId));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
