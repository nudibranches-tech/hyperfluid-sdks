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
/// The organization's SFTP settings, one entry per storage zone.
/// </summary>
public sealed partial record SftpSettingsView
{
    /// <summary>
    /// Whether this platform has a public Gateway for SFTP (ADR-0067 D9).
    /// While false, endpoints are reachable from inside the platform only and
    /// a move to <c>tcp_route</c> is refused; a zone already on <c>tcp_route</c> keeps
    /// it, unpublished. It says the Gateway is configured, not that it works:
    /// the zone's <c>SftpExposed</c> condition says that.
    /// </summary>
    [JsonPropertyName("public_exposure_available")]
    public required bool PublicExposureAvailable { get; init; }

    /// <summary>The <c>zones</c> property.</summary>
    [JsonPropertyName("zones")]
    public required IReadOnlyList<SftpZoneView> Zones { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SftpSettingsView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PublicExposureAvailable, other.PublicExposureAvailable)
        && global::Hyperfluid.Equality.Equal(Zones, other.Zones)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PublicExposureAvailable));
        hash.Add(global::Hyperfluid.Equality.Hash(Zones));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
