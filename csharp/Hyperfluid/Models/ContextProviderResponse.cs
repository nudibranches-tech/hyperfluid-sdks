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
/// Response for a context provider.
/// </summary>
public sealed partial record ContextProviderResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_sync_at</c> property.</summary>
    [JsonPropertyName("last_sync_at")]
    public DateTimeOffset? LastSyncAt { get; init; }

    /// <summary>The <c>last_sync_error</c> property.</summary>
    [JsonPropertyName("last_sync_error")]
    public string? LastSyncError { get; init; }

    /// <summary>The <c>last_sync_status</c> property.</summary>
    [JsonPropertyName("last_sync_status")]
    public string? LastSyncStatus { get; init; }

    /// <summary>The <c>last_sync_user_count</c> property.</summary>
    [JsonPropertyName("last_sync_user_count")]
    public int? LastSyncUserCount { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>provider_type</c> property.</summary>
    [JsonPropertyName("provider_type")]
    public required string ProviderType { get; init; }

    /// <summary>The <c>sync_interval_seconds</c> property.</summary>
    [JsonPropertyName("sync_interval_seconds")]
    public required int SyncIntervalSeconds { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContextProviderResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastSyncAt, other.LastSyncAt)
        && global::Hyperfluid.Equality.Equal(LastSyncError, other.LastSyncError)
        && global::Hyperfluid.Equality.Equal(LastSyncStatus, other.LastSyncStatus)
        && global::Hyperfluid.Equality.Equal(LastSyncUserCount, other.LastSyncUserCount)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(ProviderType, other.ProviderType)
        && global::Hyperfluid.Equality.Equal(SyncIntervalSeconds, other.SyncIntervalSeconds)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSyncAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSyncError));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSyncStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSyncUserCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(ProviderType));
        hash.Add(global::Hyperfluid.Equality.Hash(SyncIntervalSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
