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
/// A <c>cephZones</c> catalog entry joined with whether the org has enabled it.
/// </summary>
public sealed partial record StorageZoneView
{
    /// <summary>
    /// The platform's <c>default</c> zone: enabled for every organization and
    /// every environment, so it can be neither enabled nor narrowed.
    /// </summary>
    [JsonPropertyName("always_enabled")]
    public required bool AlwaysEnabled { get; init; }

    /// <summary>The <c>bucket_options</c> property.</summary>
    [JsonPropertyName("bucket_options")]
    public ZoneBucketOptions? BucketOptions { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>driver</c> property.</summary>
    [JsonPropertyName("driver")]
    public required BackendDriver Driver { get; init; }

    /// <summary>
    /// Whether an OrgStorage exists for this org in this zone.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// The backend's own declared endpoint, present only for an <c>s3</c>-driver
    /// backend (its <c>spec.s3.endpoint</c>) — known even before the organization
    /// enables it. A <c>cephRgw</c> backend has no endpoint of its own; once
    /// enabled its per-organization endpoint is <c>external_endpoint</c>.
    /// </summary>
    [JsonPropertyName("endpoint")]
    public string? Endpoint { get; init; }

    /// <summary>
    /// External S3 endpoint of the zone's OrgStorage, once provisioned. s0's
    /// own external endpoint (ADR-0048 Amendment 1 / decommission PR 7,
    /// decision 7, 2026-09-30: RGW no longer has one at all).
    /// </summary>
    [JsonPropertyName("external_endpoint")]
    public string? ExternalEndpoint { get; init; }

    /// <summary>
    /// The organization's <c>ObjectStorageGrant</c> on this zone marks it
    /// <c>spec.primary</c>, set from the cockpit: its default zone for new
    /// buckets, which the bucket-creation picker preselects.
    /// </summary>
    [JsonPropertyName("grant_primary")]
    public required bool GrantPrimary { get; init; }

    /// <summary>
    /// Always <c>true</c>: this listing already excludes every zone the
    /// organization's grant does not cover (ADR-0048 D4). Kept explicit so a
    /// client never has to infer "granted" from list membership alone.
    /// </summary>
    [JsonPropertyName("granted")]
    public required bool Granted { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Whether the zone's OrgStorage is Ready (only meaningful when enabled).
    /// </summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>
    /// Whether this zone runs an S3 gateway (<c>spec.s3Gateway.enabled</c>, else the
    /// cluster default). The console uses it to hide gateway affordances rather
    /// than offer one that can only 409.
    /// </summary>
    [JsonPropertyName("s3_gateway_enabled")]
    public required bool S3GatewayEnabled { get; init; }

    /// <summary>
    /// The fixed prefix every bucket's S3 name gets on this zone, present only
    /// when its driver is <c>s3</c> (ADR-0048 D6): the console always prepends it,
    /// so the create form shows it as a non-editable part of the name instead
    /// of letting the tenant type a name the backend would refuse.
    /// </summary>
    [JsonPropertyName("s3_name_prefix")]
    public string? S3NamePrefix { get; init; }

    /// <summary>
    /// The backend's free-form tier label (<c>standard</c>, <c>archive</c>, <c>nvme-hot</c>,
    /// ...), presentation only (ADR-0048 decision 43). Absent when the backend
    /// declares none: no default is resolved, and no tier is shown.
    /// </summary>
    [JsonPropertyName("tier")]
    public string? Tier { get; init; }

    /// <summary>The <c>zone_id</c> property.</summary>
    [JsonPropertyName("zone_id")]
    public required string ZoneId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StorageZoneView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlwaysEnabled, other.AlwaysEnabled)
        && global::Hyperfluid.Equality.Equal(BucketOptions, other.BucketOptions)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Driver, other.Driver)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(ExternalEndpoint, other.ExternalEndpoint)
        && global::Hyperfluid.Equality.Equal(GrantPrimary, other.GrantPrimary)
        && global::Hyperfluid.Equality.Equal(Granted, other.Granted)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(S3GatewayEnabled, other.S3GatewayEnabled)
        && global::Hyperfluid.Equality.Equal(S3NamePrefix, other.S3NamePrefix)
        && global::Hyperfluid.Equality.Equal(Tier, other.Tier)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlwaysEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketOptions));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Driver));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantPrimary));
        hash.Add(global::Hyperfluid.Equality.Hash(Granted));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(S3GatewayEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(S3NamePrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Tier));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
