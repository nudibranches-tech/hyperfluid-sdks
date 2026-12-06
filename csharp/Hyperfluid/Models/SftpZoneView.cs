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
/// A storage zone's SFTP front.
/// </summary>
public sealed partial record SftpZoneView
{
    /// <summary>The <c>client_address</c> property.</summary>
    [JsonPropertyName("client_address")]
    public SftpClientAddress? ClientAddress { get; init; }

    /// <summary>
    /// <c>SftpReady</c> and <c>SftpExposed</c>, when the operator has set them.
    /// </summary>
    [JsonPropertyName("conditions")]
    public required IReadOnlyList<SftpConditionView> Conditions { get; init; }

    /// <summary>
    /// Whether the partner's client must pin 32 KiB reads (<c>sftp -B 32768</c>):
    /// an SFTP s0 below 0.8.0 stalls a download past about 25 MB at OpenSSH's
    /// default read size. True while the operator has not stamped the zone's
    /// SFTP release (<c>status.sftpRelease</c>), since the console cannot tell.
    /// </summary>
    [JsonPropertyName("downloads_need_small_reads")]
    public required bool DownloadsNeedSmallReads { get; init; }

    /// <summary>
    /// Whether SFTP is on for this zone. Follows the organization's feature;
    /// <c>false</c> until the console's feature sync has reached the zone.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// Public <c>sftp://host:port</c>, once the front is published.
    /// </summary>
    [JsonPropertyName("endpoint")]
    public string? Endpoint { get; init; }

    /// <summary>The <c>exposure</c> property.</summary>
    [JsonPropertyName("exposure")]
    public SftpExposure? Exposure { get; init; }

    /// <summary>
    /// <c>SHA256:…</c> host-key fingerprints, for partners to pin.
    /// </summary>
    [JsonPropertyName("host_key_fingerprints")]
    public required IReadOnlyList<string> HostKeyFingerprints { get; init; }

    /// <summary>
    /// Whether <c>ssh-keyscan</c> reads this zone's host keys: an SFTP s0 below
    /// 0.8.0 closes its connection before sending one. False while the
    /// release is not stamped.
    /// </summary>
    [JsonPropertyName("host_keys_scannable")]
    public required bool HostKeysScannable { get; init; }

    /// <summary>
    /// In-cluster <c>host:port</c>, while SFTP is on.
    /// </summary>
    [JsonPropertyName("internal_endpoint")]
    public string? InternalEndpoint { get; init; }

    /// <summary>
    /// The port allocated on the SFTP gateway, while the exposure exists.
    /// </summary>
    [JsonPropertyName("public_port")]
    public int? PublicPort { get; init; }

    /// <summary>
    /// Whether an account of this zone may carry a source restriction: only
    /// when the published mode is <c>preserved</c> or <c>proxy_protocol</c>.
    /// </summary>
    [JsonPropertyName("source_restrictions_enforceable")]
    public required bool SourceRestrictionsEnforceable { get; init; }

    /// <summary>
    /// Catalog id of the storage zone (<c>default</c> for the primary).
    /// </summary>
    [JsonPropertyName("zone_id")]
    public required string ZoneId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SftpZoneView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientAddress, other.ClientAddress)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(DownloadsNeedSmallReads, other.DownloadsNeedSmallReads)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(Exposure, other.Exposure)
        && global::Hyperfluid.Equality.Equal(HostKeyFingerprints, other.HostKeyFingerprints)
        && global::Hyperfluid.Equality.Equal(HostKeysScannable, other.HostKeysScannable)
        && global::Hyperfluid.Equality.Equal(InternalEndpoint, other.InternalEndpoint)
        && global::Hyperfluid.Equality.Equal(PublicPort, other.PublicPort)
        && global::Hyperfluid.Equality.Equal(SourceRestrictionsEnforceable, other.SourceRestrictionsEnforceable)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientAddress));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(DownloadsNeedSmallReads));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Exposure));
        hash.Add(global::Hyperfluid.Equality.Hash(HostKeyFingerprints));
        hash.Add(global::Hyperfluid.Equality.Hash(HostKeysScannable));
        hash.Add(global::Hyperfluid.Equality.Hash(InternalEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicPort));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceRestrictionsEnforceable));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
