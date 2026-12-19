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
/// One attachment of a container app to an external network
/// (<c>spec.network.externalNetworks[]</c>). Absent or empty list means none.
/// </summary>
public sealed partial record ExternalNetworkAttachment
{
    /// <summary>
    /// Names of the destinations of that network the app may reach. Absent or
    /// empty: none, the app gets an address and reaches nothing.
    /// Distinct: a list set, enforced by the apiserver at no CEL cost.
    /// </summary>
    [JsonPropertyName("destinations")]
    public IReadOnlyList<string>? Destinations { get; init; }

    /// <summary>
    /// <c>metadata.name</c> of the <c>ExternalNetwork</c>.
    /// </summary>
    [JsonPropertyName("network")]
    public required string Network { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ExternalNetworkAttachment? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Destinations, other.Destinations)
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Destinations));
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
