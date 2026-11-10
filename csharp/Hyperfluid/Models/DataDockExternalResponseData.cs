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
/// External API response — strips infra details (namespaces) from user-facing endpoints.
/// </summary>
public sealed partial record DataDockExternalResponseData
{
    /// <summary>The <c>connection_kind</c> property.</summary>
    [JsonPropertyName("connection_kind")]
    public required DataDockKindExternalResponse ConnectionKind { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>effective_volume_backend</c> property.</summary>
    [JsonPropertyName("effective_volume_backend")]
    public EffectiveVolumeBackend? EffectiveVolumeBackend { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>host</c> property.</summary>
    [JsonPropertyName("host")]
    public required string Host { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>port</c> property.</summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>The <c>refresh_interval</c> property.</summary>
    [JsonPropertyName("refresh_interval")]
    public required int RefreshInterval { get; init; }

    /// <summary>The <c>refreshed_at</c> property.</summary>
    [JsonPropertyName("refreshed_at")]
    public DateTimeOffset? RefreshedAt { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required DataDockStatus Status { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockExternalResponseData? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ConnectionKind, other.ConnectionKind)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(EffectiveVolumeBackend, other.EffectiveVolumeBackend)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Host, other.Host)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(RefreshInterval, other.RefreshInterval)
        && global::Hyperfluid.Equality.Equal(RefreshedAt, other.RefreshedAt)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectionKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveVolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Host));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshInterval));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
