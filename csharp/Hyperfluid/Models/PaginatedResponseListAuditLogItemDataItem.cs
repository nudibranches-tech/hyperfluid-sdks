// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PaginatedResponseListAuditLogItemDataItem</c> object.</summary>
public sealed partial record PaginatedResponseListAuditLogItemDataItem
{
    /// <summary>The <c>actor_kind</c> property.</summary>
    [JsonPropertyName("actor_kind")]
    public required AuditActorKind ActorKind { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>event</c> property.</summary>
    [JsonPropertyName("event")]
    public required AuditLogEvent Event { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>oauth_id</c> property.</summary>
    [JsonPropertyName("oauth_id")]
    public required Guid OauthId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>original_timestamp</c> property.</summary>
    [JsonPropertyName("original_timestamp")]
    public required DateTimeOffset OriginalTimestamp { get; init; }

    /// <summary>
    /// Set only when <c>actor_kind</c> is <c>platform</c> — see <c>AuditEntry::platform_client_id</c>.
    /// </summary>
    [JsonPropertyName("platform_client_id")]
    public string? PlatformClientId { get; init; }

    /// <summary>
    /// Set only when <c>actor_kind</c> is <c>service_account</c>.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    public Guid? ServiceAccountId { get; init; }

    /// <summary>The <c>service_account_name</c> property.</summary>
    [JsonPropertyName("service_account_name")]
    public string? ServiceAccountName { get; init; }

    /// <summary>The <c>user</c> property.</summary>
    [JsonPropertyName("user")]
    public User? User { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PaginatedResponseListAuditLogItemDataItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActorKind, other.ActorKind)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Event, other.Event)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OauthId, other.OauthId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OriginalTimestamp, other.OriginalTimestamp)
        && global::Hyperfluid.Equality.Equal(PlatformClientId, other.PlatformClientId)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(ServiceAccountName, other.ServiceAccountName)
        && global::Hyperfluid.Equality.Equal(User, other.User)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Event));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OauthId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OriginalTimestamp));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountName));
        hash.Add(global::Hyperfluid.Equality.Hash(User));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
