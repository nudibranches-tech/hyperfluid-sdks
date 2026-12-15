// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrgStorageView</c> object.</summary>
public sealed partial record OrgStorageView
{
    /// <summary>
    /// The parts of the storage and whether each works; <c>ready</c> with a failing
    /// check is degraded storage.
    /// </summary>
    [JsonPropertyName("checks")]
    public IReadOnlyList<StorageCheck>? Checks { get; init; }

    /// <summary>The <c>default_per_bucket_quota_gb</c> property.</summary>
    [JsonPropertyName("default_per_bucket_quota_gb")]
    public required int DefaultPerBucketQuotaGb { get; init; }

    /// <summary>The <c>freeze_writes</c> property.</summary>
    [JsonPropertyName("freeze_writes")]
    public required bool FreezeWrites { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public required string Namespace { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public Guid? OrganizationId { get; init; }

    /// <summary>The <c>ready</c> property.</summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>rgw_instances</c> property.</summary>
    [JsonPropertyName("rgw_instances")]
    public required int RgwInstances { get; init; }

    /// <summary>
    /// External HTTPS endpoint of the per-org s0 gateway — the org's only
    /// path to object storage (ADR-0048 Amendment 1: s0 is mandatory). <c>None</c>
    /// until the operator's first reconcile publishes it. Replaces the RGW
    /// endpoint this field used to carry (<c>hfctl storage get</c>'s data source;
    /// decommission PR 5e).
    /// </summary>
    [JsonPropertyName("s3_gateway_endpoint")]
    public string? S3GatewayEndpoint { get; init; }

    /// <summary>The <c>storage_quota_gb</c> property.</summary>
    [JsonPropertyName("storage_quota_gb")]
    public required int StorageQuotaGb { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgStorageView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Checks, other.Checks)
        && global::Hyperfluid.Equality.Equal(DefaultPerBucketQuotaGb, other.DefaultPerBucketQuotaGb)
        && global::Hyperfluid.Equality.Equal(FreezeWrites, other.FreezeWrites)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(RgwInstances, other.RgwInstances)
        && global::Hyperfluid.Equality.Equal(S3GatewayEndpoint, other.S3GatewayEndpoint)
        && global::Hyperfluid.Equality.Equal(StorageQuotaGb, other.StorageQuotaGb)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Checks));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultPerBucketQuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(FreezeWrites));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(RgwInstances));
        hash.Add(global::Hyperfluid.Equality.Hash(S3GatewayEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageQuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
