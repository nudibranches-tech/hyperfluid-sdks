// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HfKeyValueCacheCrdSpecResponse</c> object.</summary>
public sealed partial record HfKeyValueCacheCrdSpecResponse
{
    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>egress_status</c> property.</summary>
    [JsonPropertyName("egress_status")]
    public WorkloadEgressStatus? EgressStatus { get; init; }

    /// <summary>The <c>image</c> property.</summary>
    [JsonPropertyName("image")]
    public required string Image { get; init; }

    /// <summary>The <c>maxmemory</c> property.</summary>
    [JsonPropertyName("maxmemory")]
    public string? Maxmemory { get; init; }

    /// <summary>The <c>maxmemory_policy</c> property.</summary>
    [JsonPropertyName("maxmemory_policy")]
    public string? MaxmemoryPolicy { get; init; }

    /// <summary>
    /// Whether port forwarding (<c>spec.portForward</c>) is on for this cache: principals holding
    /// <c>hf_key_value_cache:port_forward</c> on it can open a tunnel to its port. Tunnels open only
    /// while the platform's rules allow them too (<c>port_forward_allowed</c>). Absent reads as off.
    /// </summary>
    [JsonPropertyName("port_forward")]
    public bool? PortForward { get; init; }

    /// <summary>
    /// Whether the platform allows port forwarding for this cache's
    /// organization: the effective <c>key_value_caches_port_forward</c> security
    /// rule, which folds in the platform-wide <c>port_forward</c> rule and the
    /// availability. Off means a platform administrator must allow it before
    /// the owner's flag (<c>port_forward</c>) can take effect. Read-only, never
    /// accepted as input.
    /// </summary>
    [JsonPropertyName("port_forward_allowed")]
    public bool? PortForwardAllowed { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public ResourceRequirementsSpec? Resources { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HfKeyValueCacheCrdSpecResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(EgressStatus, other.EgressStatus)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Maxmemory, other.Maxmemory)
        && global::Hyperfluid.Equality.Equal(MaxmemoryPolicy, other.MaxmemoryPolicy)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(PortForwardAllowed, other.PortForwardAllowed)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Maxmemory));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxmemoryPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForwardAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
