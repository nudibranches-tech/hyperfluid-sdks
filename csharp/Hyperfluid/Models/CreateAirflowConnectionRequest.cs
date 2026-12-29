// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateAirflowConnectionRequest</c> object.</summary>
public sealed partial record CreateAirflowConnectionRequest
{
    /// <summary>
    /// Name of the <c>HFBucket</c> to connect to, for a bucket connection.
    /// </summary>
    [JsonPropertyName("bucket_ref")]
    public string? BucketRef { get; init; }

    /// <summary>
    /// The Trino catalog every session on the connection opens against.
    /// REQUIRED with <c>trino_ref</c>, and refused with either other target.
    /// </summary>
    [JsonPropertyName("catalog")]
    public string? Catalog { get; init; }

    /// <summary>The <c>conn_id</c> property.</summary>
    [JsonPropertyName("conn_id")]
    public required string ConnId { get; init; }

    /// <summary>
    /// Name of the <c>ManagedPostgreSQL</c> to connect to, for a Postgres
    /// connection. Exactly one of this, <c>bucket_ref</c> and <c>trino_ref</c> is given,
    /// and which one it is decides the connection's type.
    /// </summary>
    [JsonPropertyName("managed_postgresql_ref")]
    public string? ManagedPostgresqlRef { get; init; }

    /// <summary>The <c>permission_level</c> property.</summary>
    [JsonPropertyName("permission_level")]
    public AirflowConnectionPermissionLevel? PermissionLevel { get; init; }

    /// <summary>
    /// Name of the Trino <c>DataDock</c> to connect to, for a Trino connection.
    /// Requires <c>catalog</c> beside it.
    /// </summary>
    [JsonPropertyName("trino_ref")]
    public string? TrinoRef { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateAirflowConnectionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketRef, other.BucketRef)
        && global::Hyperfluid.Equality.Equal(Catalog, other.Catalog)
        && global::Hyperfluid.Equality.Equal(ConnId, other.ConnId)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlRef, other.ManagedPostgresqlRef)
        && global::Hyperfluid.Equality.Equal(PermissionLevel, other.PermissionLevel)
        && global::Hyperfluid.Equality.Equal(TrinoRef, other.TrinoRef)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Catalog));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnId));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlRef));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(TrinoRef));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
