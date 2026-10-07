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
    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Whether an OrgStorage exists for this org in this zone.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// External S3 endpoint of the zone's OrgStorage, once provisioned.
    /// </summary>
    [JsonPropertyName("external_endpoint")]
    public string? ExternalEndpoint { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// The primary zone every org has; always enabled and never removable.
    /// </summary>
    [JsonPropertyName("primary")]
    public required bool Primary { get; init; }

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
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(ExternalEndpoint, other.ExternalEndpoint)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Primary, other.Primary)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(S3GatewayEnabled, other.S3GatewayEnabled)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Primary));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(S3GatewayEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
