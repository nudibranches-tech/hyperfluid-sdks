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
/// A database and user of a managed PostgreSQL instance of the same harbor.
/// </summary>
public sealed partial record FlinkPostgresDto
{
    /// <summary>The <c>database_name</c> property.</summary>
    [JsonPropertyName("database_name")]
    public required string DatabaseName { get; init; }

    /// <summary>The <c>managed_postgresql_id</c> property.</summary>
    [JsonPropertyName("managed_postgresql_id")]
    public required Guid ManagedPostgresqlId { get; init; }

    /// <summary>The <c>user_id</c> property.</summary>
    [JsonPropertyName("user_id")]
    public required Guid UserId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkPostgresDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DatabaseName, other.DatabaseName)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlId, other.ManagedPostgresqlId)
        && global::Hyperfluid.Equality.Equal(UserId, other.UserId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DatabaseName));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlId));
        hash.Add(global::Hyperfluid.Equality.Hash(UserId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
