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
/// Observed state of one attachment (<c>status.externalNetworks[]</c>), written by
/// the platform only.
/// </summary>
public sealed partial record ExternalNetworkAttachmentStatus
{
    /// <summary>
    /// <c>Attached</c>: whether the app is attached to the network. Its reason says why it is not, such
    /// as <c>NetworkNotFound</c>, <c>EnvironmentNotAllowed</c>, <c>DestinationNotOffered</c> or <c>RangeExhausted</c>.
    /// </summary>
    [JsonPropertyName("conditions")]
    public IReadOnlyList<IReadOnlyDictionary<string, JsonNode>>? Conditions { get; init; }

    /// <summary>The <c>network</c> property.</summary>
    [JsonPropertyName("network")]
    public required string Network { get; init; }

    /// <summary>
    /// Pods holding an address, as the agent's leases report.
    /// </summary>
    [JsonPropertyName("pods")]
    public IReadOnlyList<ExternalNetworkPodAddress>? Pods { get; init; }

    /// <summary>
    /// The CIDR carved for the app. Absent until an allocation exists.
    /// </summary>
    [JsonPropertyName("range")]
    public string? Range { get; init; }

    /// <summary>
    /// Digest of the rules rendered in the NAD (<c>sha256:&lt;hex&gt;</c>).
    /// </summary>
    [JsonPropertyName("rulesDigest")]
    public string? RulesDigest { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ExternalNetworkAttachmentStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(Pods, other.Pods)
        && global::Hyperfluid.Equality.Equal(Range, other.Range)
        && global::Hyperfluid.Equality.Equal(RulesDigest, other.RulesDigest)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(Pods));
        hash.Add(global::Hyperfluid.Equality.Hash(Range));
        hash.Add(global::Hyperfluid.Equality.Hash(RulesDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
