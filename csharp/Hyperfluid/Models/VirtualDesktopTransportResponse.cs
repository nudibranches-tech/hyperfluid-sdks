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
    /// <summary>
    /// The operator's <c>DesktopReady</c> is <c>True</c>: a Bluewarp session can reach
    /// the desktop.
    /// </summary>
    [JsonPropertyName("bluewarp_ready")]
    public required bool BluewarpReady { get; init; }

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

    /// <summary>
    /// The running desktop started on RDP: nothing reaches it until it is
    /// restarted, which brings it up on Bluewarp with its disk.
    /// </summary>
    [JsonPropertyName("restart_required")]
    public required bool RestartRequired { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopTransportResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BluewarpReady, other.BluewarpReady)
        && global::Hyperfluid.Equality.Equal(Effective, other.Effective)
        && global::Hyperfluid.Equality.Equal(HostState, other.HostState)
        && global::Hyperfluid.Equality.Equal(NotReadyReason, other.NotReadyReason)
        && global::Hyperfluid.Equality.Equal(RestartRequired, other.RestartRequired)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BluewarpReady));
        hash.Add(global::Hyperfluid.Equality.Hash(Effective));
        hash.Add(global::Hyperfluid.Equality.Hash(HostState));
        hash.Add(global::Hyperfluid.Equality.Hash(NotReadyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(RestartRequired));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
