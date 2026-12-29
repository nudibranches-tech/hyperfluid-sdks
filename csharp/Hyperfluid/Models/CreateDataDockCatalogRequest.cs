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
/// Request body for <c>POST /api/v1/data-docks/{data_dock_id}/catalogs</c>.
/// </summary>
public sealed partial record CreateDataDockCatalogRequest
{
    /// <summary>
    /// <c>HFBucket</c> name that backs the Iceberg warehouse. Required when
    /// <c>kind = Iceberg</c>; ignored for all other kinds.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public string? BucketName { get; init; }

    /// <summary>
    /// Organization secret holding the JSON credential bundle for a catalog
    /// pointing at an **external** system. Required for every connector kind
    /// the registry has a descriptor for, unless the kind is <c>Postgresql</c> and
    /// <c>managed_postgresql_user_id</c> is given instead.
    /// </summary>
    [JsonPropertyName("connection_secret_name")]
    public string? ConnectionSecretName { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required DataDockCatalogKind Kind { get; init; }

    /// <summary>
    /// Managed PostgreSQL user whose credentials back the catalog. Valid
    /// **only** when <c>kind = Postgresql</c>, where it is one of the two accepted
    /// credential sources (the other being <c>connection_secret_name</c>); passing
    /// it for any other kind is a 400 rather than being ignored, so a
    /// mistargeted request fails loudly instead of silently producing an
    /// unconfigured catalog.
    /// </summary>
    [JsonPropertyName("managed_postgresql_user_id")]
    public Guid? ManagedPostgresqlUserId { get; init; }

    /// <summary>
    /// Catalog name, an RFC1123 DNS label: lowercase alphanumeric + hyphens, no
    /// leading/trailing hyphens, ≤ 63 characters.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Create the <c>bronze</c>, <c>silver</c> and <c>gold</c> medallion schemas once the
    /// catalog is Ready (<c>false</c> when absent). Iceberg only: <c>true</c> for any
    /// other kind is a 400.
    /// </summary>
    [JsonPropertyName("scaffold_medallion_schemas")]
    public bool? ScaffoldMedallionSchemas { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateDataDockCatalogRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(ConnectionSecretName, other.ConnectionSecretName)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlUserId, other.ManagedPostgresqlUserId)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ScaffoldMedallionSchemas, other.ScaffoldMedallionSchemas)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectionSecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ScaffoldMedallionSchemas));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
