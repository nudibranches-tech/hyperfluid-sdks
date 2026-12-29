// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ManagedPostgresqlIdentityLoginLog</c> object.</summary>
public sealed partial record ManagedPostgresqlIdentityLoginLog
{
    /// <summary>
    /// The member's validated identity subject, the same value as the entry's <c>oauth_id</c>.
    /// </summary>
    [JsonPropertyName("actor")]
    public required Guid Actor { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// <c>viewer</c> or <c>editor</c> when they enrolled; <c>null</c> when they left.
    /// </summary>
    [JsonPropertyName("level")]
    public string? Level { get; init; }

    /// <summary>The <c>managed_postgresql_id</c> property.</summary>
    [JsonPropertyName("managed_postgresql_id")]
    public required Guid ManagedPostgresqlId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The database role, which the database's log names.
    /// </summary>
    [JsonPropertyName("role_name")]
    public required string RoleName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlIdentityLoginLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Level, other.Level)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlId, other.ManagedPostgresqlId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(RoleName, other.RoleName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Level));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
