// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>NetworkNode</c> object.</summary>
public sealed partial record NetworkNode
{
    /// <summary>
    /// External peers: the IP, the CIDR Cilium matched it to, and the DNS name
    /// it was seen resolving to.
    /// </summary>
    [JsonPropertyName("address")]
    public string? Address { get; init; }

    /// <summary>
    /// A peer of another organization, or one the caller may not see, drawn
    /// without identity.
    /// </summary>
    [JsonPropertyName("anonymous")]
    public required bool Anonymous { get; init; }

    /// <summary>The <c>cidr</c> property.</summary>
    [JsonPropertyName("cidr")]
    public string? Cidr { get; init; }

    /// <summary>The <c>fqdn</c> property.</summary>
    [JsonPropertyName("fqdn")]
    public string? Fqdn { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>
    /// Stable within the response; the <c>source</c> and <c>destination</c> of the edges.
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required NetworkNodeKind Kind { get; init; }

    /// <summary>
    /// What to draw: the resource's name, the address (or DNS name) of an
    /// external peer, the component's name.
    /// </summary>
    [JsonPropertyName("label")]
    public required string Label { get; init; }

    /// <summary>
    /// The console id of the resource, for its detail page. <c>None</c> for a kind
    /// the console has no detail page for.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public Guid? ResourceId { get; init; }

    /// <summary>
    /// The resource's kind, as the service links name it (<c>ContainerApp</c>,
    /// <c>ManagedPostgreSQL</c>, <c>HfVirtualMachine</c>…).
    /// </summary>
    [JsonPropertyName("resource_kind")]
    public string? ResourceKind { get; init; }

    /// <summary>The <c>resource_name</c> property.</summary>
    [JsonPropertyName("resource_name")]
    public string? ResourceName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NetworkNode? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Address, other.Address)
        && global::Hyperfluid.Equality.Equal(Anonymous, other.Anonymous)
        && global::Hyperfluid.Equality.Equal(Cidr, other.Cidr)
        && global::Hyperfluid.Equality.Equal(Fqdn, other.Fqdn)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(ResourceKind, other.ResourceKind)
        && global::Hyperfluid.Equality.Equal(ResourceName, other.ResourceName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Address));
        hash.Add(global::Hyperfluid.Equality.Hash(Anonymous));
        hash.Add(global::Hyperfluid.Equality.Hash(Cidr));
        hash.Add(global::Hyperfluid.Equality.Hash(Fqdn));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
