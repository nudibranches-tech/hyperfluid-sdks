// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ManagedPostgresqlUserCrdSpecResponse</c> object.</summary>
public sealed partial record ManagedPostgresqlUserCrdSpecResponse
{
    /// <summary>The <c>cluster_name</c> property.</summary>
    [JsonPropertyName("cluster_name")]
    public required string ClusterName { get; init; }

    /// <summary>The <c>permission_level</c> property.</summary>
    [JsonPropertyName("permission_level")]
    public required string PermissionLevel { get; init; }

    /// <summary>The <c>username</c> property.</summary>
    [JsonPropertyName("username")]
    public required string Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlUserCrdSpecResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClusterName, other.ClusterName)
        && global::Hyperfluid.Equality.Equal(PermissionLevel, other.PermissionLevel)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterName));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
