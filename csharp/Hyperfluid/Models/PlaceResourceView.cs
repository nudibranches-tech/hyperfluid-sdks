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
/// An infrastructure resource of a place, from the ledger (a Postgres cluster or user, a bucket,
/// a secret). A Preview lists the secrets of every Preview of the product, which it shares.
/// </summary>
public sealed partial record PlaceResourceView
{
    /// <summary>
    /// An organization resource the Spec attached (<c>existing</c>): Yggdrasil never deletes it.
    /// </summary>
    [JsonPropertyName("attached")]
    public bool? Attached { get; init; }

    /// <summary>
    /// Since when it outlives its place: a decommissioned Staging or Production keeps it until
    /// "Delete data".
    /// </summary>
    [JsonPropertyName("detached_at")]
    public DateTimeOffset? DetachedAt { get; init; }

    /// <summary>
    /// The plan key: the resource id, or <c>&lt;id&gt;/user</c>.
    /// </summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>
    /// <c>postgres</c>, <c>postgres_user</c>, <c>bucket</c>, <c>secret</c>, <c>model_key</c>.
    /// </summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public PlaceModelView? Model { get; init; }

    /// <summary>
    /// The platform's name of it (a secret's: <c>ygg/&lt;product&gt;/&lt;prod|stg|preview&gt;/&lt;resource id&gt;</c>).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>platform_id</c> property.</summary>
    [JsonPropertyName("platform_id")]
    public string? PlatformId { get; init; }

    /// <summary>
    /// <c>provisioning</c>, <c>ready</c>, <c>failed</c>, <c>retained</c>, <c>deleting</c>, or <c>awaiting_value</c>: a secret
    /// that holds no value yet (the apps that read it wait; set it with <c>PUT …/secrets/{key}</c>).
    /// </summary>
    [JsonPropertyName("state")]
    public required string State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlaceResourceView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attached, other.Attached)
        && global::Hyperfluid.Equality.Equal(DetachedAt, other.DetachedAt)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(PlatformId, other.PlatformId)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attached));
        hash.Add(global::Hyperfluid.Equality.Hash(DetachedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformId));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
