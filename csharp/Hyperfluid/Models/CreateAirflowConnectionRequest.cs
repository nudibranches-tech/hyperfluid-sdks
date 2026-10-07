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
    /// <remarks>
    /// <para>
    /// The session **default** for unqualified table names, and not a scope:
    /// OPA decides every statement against the catalog of the table being
    /// touched, so a DAG that writes <c>other_catalog.schema.table</c> in full
    /// reaches it, bounded by the grants the environment's service account
    /// already holds. Two connections on one dock naming different catalogs
    /// therefore carry identical authority — this field is ergonomics, not
    /// isolation.
    /// </para>
    /// <para>
    /// Required rather than defaulted because <c>TrinoHook</c> falls back to
    /// <c>catalog="hive"</c>, which exists on no Hyperfluid dock: a row without one
    /// aims every query at something that is not there. The platform cannot
    /// pick for the user either — a dock carries as many catalogs as the harbor
    /// has data containers.
    /// </para>
    /// <para>
    /// The charset is the CRD's own (<c>^[A-Za-z0-9_-]{1,63}$</c>) because the value
    /// leaves as the <c>X-Trino-Catalog</c> header, and it is answered here with a
    /// <c>400</c> rather than deferred to the Kubernetes API server: a <c>catalog</c>
    /// the CEL rule refuses — <c>hive.default</c>, say, which is what a caller
    /// reaching for <c>catalog.schema</c> writes first — comes back as a field
    /// error naming the rule instead of an opaque failure.
    /// </para>
    /// </remarks>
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
    public PermissionLevel? PermissionLevel { get; init; }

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
