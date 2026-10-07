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
/// Response for <c>GET /api/dev/workstations/{id}/egress</c> and the network PATCH.
/// </summary>
public sealed partial record DevWorkstationEgressResponse
{
    /// <summary>
    /// The FQDN allow-list the operator actually rendered into the
    /// <c>CiliumNetworkPolicy</c> on its most recent successful apply.
    /// </summary>
    [JsonPropertyName("effective_fqdns")]
    public required IReadOnlyList<string> EffectiveFqdns { get; init; }

    /// <summary>The <c>network</c> property.</summary>
    [JsonPropertyName("network")]
    public required DevWorkstationNetworkResponse Network { get; init; }

    /// <summary>
    /// <c>true</c> when the CR's <c>spec</c> has moved ahead of what the operator last
    /// observed (<c>status.egressObservedGeneration != metadata.generation</c>) —
    /// i.e. <c>effective_fqdns</c> may not reflect <c>network</c> yet.
    /// </summary>
    [JsonPropertyName("pending")]
    public required bool Pending { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DevWorkstationEgressResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EffectiveFqdns, other.EffectiveFqdns)
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(Pending, other.Pending)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveFqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(Pending));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
