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
/// Detail view of a PostgreSQL connector with the linked DBaaS context
/// resolved (cluster + user), as served to the catalog detail page.
/// </summary>
public sealed partial record PostgresqlConnectorDetail
{
    /// <summary>The <c>cluster_id</c> property.</summary>
    [JsonPropertyName("cluster_id")]
    public Guid? ClusterId { get; init; }

    /// <summary>The <c>cluster_name</c> property.</summary>
    [JsonPropertyName("cluster_name")]
    public string? ClusterName { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>managed_postgresql_user_id</c> property.</summary>
    [JsonPropertyName("managed_postgresql_user_id")]
    public Guid? ManagedPostgresqlUserId { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Permission level of the linked user (always <c>viewer</c> for non-legacy rows).
    /// </summary>
    [JsonPropertyName("permission_level")]
    public string? PermissionLevel { get; init; }

    /// <summary>The <c>secret_name</c> property.</summary>
    [JsonPropertyName("secret_name")]
    public required string SecretName { get; init; }

    /// <summary>
    /// Username of the linked managed PostgreSQL user.
    /// </summary>
    [JsonPropertyName("username")]
    public string? Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PostgresqlConnectorDetail? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClusterId, other.ClusterId)
        && global::Hyperfluid.Equality.Equal(ClusterName, other.ClusterName)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlUserId, other.ManagedPostgresqlUserId)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(PermissionLevel, other.PermissionLevel)
        && global::Hyperfluid.Equality.Equal(SecretName, other.SecretName)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterId));
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterName));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
