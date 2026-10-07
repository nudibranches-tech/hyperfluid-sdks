// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DeclaredNetwork</c> object.</summary>
public sealed partial record DeclaredNetwork
{
    /// <summary>The <c>egress_policy</c> property.</summary>
    [JsonPropertyName("egress_policy")]
    public required bool EgressPolicy { get; init; }

    /// <summary>The <c>exposed</c> property.</summary>
    [JsonPropertyName("exposed")]
    public required bool Exposed { get; init; }

    /// <summary>The <c>exposure_hosts</c> property.</summary>
    [JsonPropertyName("exposure_hosts")]
    public required IReadOnlyList<string> ExposureHosts { get; init; }

    /// <summary>The <c>ingress_policy</c> property.</summary>
    [JsonPropertyName("ingress_policy")]
    public required bool IngressPolicy { get; init; }

    /// <summary>The <c>links_in</c> property.</summary>
    [JsonPropertyName("links_in")]
    public required IReadOnlyList<DeclaredLink> LinksIn { get; init; }

    /// <summary>The <c>links_out</c> property.</summary>
    [JsonPropertyName("links_out")]
    public required IReadOnlyList<DeclaredLink> LinksOut { get; init; }

    /// <summary>The <c>network_isolation</c> property.</summary>
    [JsonPropertyName("network_isolation")]
    public string? NetworkIsolation { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DeclaredNetwork? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EgressPolicy, other.EgressPolicy)
        && global::Hyperfluid.Equality.Equal(Exposed, other.Exposed)
        && global::Hyperfluid.Equality.Equal(ExposureHosts, other.ExposureHosts)
        && global::Hyperfluid.Equality.Equal(IngressPolicy, other.IngressPolicy)
        && global::Hyperfluid.Equality.Equal(LinksIn, other.LinksIn)
        && global::Hyperfluid.Equality.Equal(LinksOut, other.LinksOut)
        && global::Hyperfluid.Equality.Equal(NetworkIsolation, other.NetworkIsolation)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EgressPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(Exposed));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposureHosts));
        hash.Add(global::Hyperfluid.Equality.Hash(IngressPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(LinksIn));
        hash.Add(global::Hyperfluid.Equality.Hash(LinksOut));
        hash.Add(global::Hyperfluid.Equality.Hash(NetworkIsolation));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
