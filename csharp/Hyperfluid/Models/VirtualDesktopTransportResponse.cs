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
/// The transport of a desktop.
/// </summary>
public sealed partial record VirtualDesktopTransportResponse
{
    /// <summary>The <c>bluewarp_allowed</c> property.</summary>
    [JsonPropertyName("bluewarp_allowed")]
    public required bool BluewarpAllowed { get; init; }

    /// <summary>
    /// The install has a usable Bluewarp configuration (whatever the
    /// organization's rule says): the page offers the transport setting only
    /// then (on an install without Bluewarp every desktop runs RDP and the
    /// transport <c>PUT</c> answers <c>DESKTOP_BLUEWARP_UNAVAILABLE</c>).
    /// </summary>
    [JsonPropertyName("bluewarp_available")]
    public required bool BluewarpAvailable { get; init; }

    /// <summary>
    /// The operator's <c>BluewarpReady</c> condition is <c>True</c>.
    /// </summary>
    [JsonPropertyName("bluewarp_ready")]
    public required bool BluewarpReady { get; init; }

    /// <summary>The <c>configured</c> property.</summary>
    [JsonPropertyName("configured")]
    public DesktopTransport? Configured { get; init; }

    /// <summary>The <c>default</c> property.</summary>
    [JsonPropertyName("default")]
    public required DesktopTransport Default { get; init; }

    /// <summary>The <c>effective</c> property.</summary>
    [JsonPropertyName("effective")]
    public DesktopTransport? Effective { get; init; }

    /// <summary>The <c>host_state</c> property.</summary>
    [JsonPropertyName("host_state")]
    public BluewarpHostState? HostState { get; init; }

    /// <summary>
    /// Its reason while it is not.
    /// </summary>
    [JsonPropertyName("not_ready_reason")]
    public string? NotReadyReason { get; init; }

    /// <summary>The <c>pending</c> property.</summary>
    [JsonPropertyName("pending")]
    public DesktopTransport? Pending { get; init; }

    /// <summary>The <c>rdp_allowed</c> property.</summary>
    [JsonPropertyName("rdp_allowed")]
    public required bool RdpAllowed { get; init; }

    /// <summary>
    /// Why (<c>Override</c>, <c>Default</c>, <c>NotAllowed</c>, <c>BluewarpNotConfigured</c>).
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopTransportResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BluewarpAllowed, other.BluewarpAllowed)
        && global::Hyperfluid.Equality.Equal(BluewarpAvailable, other.BluewarpAvailable)
        && global::Hyperfluid.Equality.Equal(BluewarpReady, other.BluewarpReady)
        && global::Hyperfluid.Equality.Equal(Configured, other.Configured)
        && global::Hyperfluid.Equality.Equal(Default, other.Default)
        && global::Hyperfluid.Equality.Equal(Effective, other.Effective)
        && global::Hyperfluid.Equality.Equal(HostState, other.HostState)
        && global::Hyperfluid.Equality.Equal(NotReadyReason, other.NotReadyReason)
        && global::Hyperfluid.Equality.Equal(Pending, other.Pending)
        && global::Hyperfluid.Equality.Equal(RdpAllowed, other.RdpAllowed)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BluewarpAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(BluewarpAvailable));
        hash.Add(global::Hyperfluid.Equality.Hash(BluewarpReady));
        hash.Add(global::Hyperfluid.Equality.Hash(Configured));
        hash.Add(global::Hyperfluid.Equality.Hash(Default));
        hash.Add(global::Hyperfluid.Equality.Hash(Effective));
        hash.Add(global::Hyperfluid.Equality.Hash(HostState));
        hash.Add(global::Hyperfluid.Equality.Hash(NotReadyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Pending));
        hash.Add(global::Hyperfluid.Equality.Hash(RdpAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
