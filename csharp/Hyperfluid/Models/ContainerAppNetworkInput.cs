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
/// The <c>network</c> object of a create or patch request. Only the external
/// networks live here; the other network fields of the request stay flat.
/// </summary>
public sealed partial record ContainerAppNetworkInput
{
    /// <summary>
    /// The external networks (ADR-0093) the app is attached to, with the
    /// destinations of each it may reach. Needs <c>external_network:attach</c> on
    /// the environment whenever it is set or changed. On create, absent or
    /// empty means none. On patch, absent leaves the attachments untouched and
    /// an empty list detaches every network. Refused with 422
    /// <c>EXTERNAL_NETWORK_NOT_FOUND</c>, <c>EXTERNAL_NETWORK_NOT_ALLOWED</c>,
    /// <c>EXTERNAL_NETWORK_DESTINATION_NOT_OFFERED</c>, <c>EXTERNAL_NETWORK_DUPLICATE</c>
    /// or <c>EXTERNAL_NETWORK_REQUIRES_KATA</c>.
    /// </summary>
    [JsonPropertyName("external_networks")]
    public IReadOnlyList<ExternalNetworkAttachment>? ExternalNetworks { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppNetworkInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExternalNetworks, other.ExternalNetworks)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalNetworks));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
