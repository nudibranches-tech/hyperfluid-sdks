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
/// Egress an environment's task pods are granted **on top of** the fixed
/// platform baseline (Execution API, object store, Bifrost, DNS). The baseline
/// is not editable and never appears here.
/// </summary>
public sealed partial record AirflowEgressRequest
{
    /// <summary>
    /// Names of the harbor's egress allow-lists to attach — the same named
    /// lists dev workstations and CI runners attach, managed on the harbor's
    /// allow-lists screen. At most <c>MAX_ALLOWLISTS_PER_WORKLOAD</c>.
    /// </summary>
    [JsonPropertyName("allowlists")]
    public IReadOnlyList<string>? Allowlists { get; init; }

    /// <summary>
    /// Public FQDNs task pods may reach on 443 (<c>example.com</c>,
    /// <c>*.example.org</c>). No IP literals, no bare wildcards; at most
    /// <c>MAX_ALLOWLIST_FQDNS</c> entries.
    /// </summary>
    [JsonPropertyName("fqdns")]
    public IReadOnlyList<string>? Fqdns { get; init; }

    /// <summary>
    /// Public hosts task pods may reach on explicit TCP ports (1 to 5 per
    /// host, at most `MAX_EGRESS_HOSTS` hosts). Each entry is refused with
    /// `400 egress host refused: `` when its host is not public, names a
    /// cluster service or a wildcard-IP DNS service, or a port is one of the
    /// abuse ports 25, 23, 135-139, 445, 3389 (the message names the port and
    /// why).
    /// </summary>
    /// <remarks>
    /// On a <c>PATCH</c>, **absent keeps** the environment's current entries (a
    /// client that predates the field never clears them) and <c>[]</c> clears them.
    /// On a create, absent means none.
    /// </remarks>
    [JsonPropertyName("hosts")]
    public IReadOnlyList<AirflowEgressHostRequest>? Hosts { get; init; }

    /// <summary>
    /// Same-Harbor services task pods may reach (by kind + name).
    /// </summary>
    [JsonPropertyName("in_cluster")]
    public IReadOnlyList<AirflowInClusterLinkRequest>? InCluster { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AirflowEgressRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowlists, other.Allowlists)
        && global::Hyperfluid.Equality.Equal(Fqdns, other.Fqdns)
        && global::Hyperfluid.Equality.Equal(Hosts, other.Hosts)
        && global::Hyperfluid.Equality.Equal(InCluster, other.InCluster)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowlists));
        hash.Add(global::Hyperfluid.Equality.Hash(Fqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(Hosts));
        hash.Add(global::Hyperfluid.Equality.Hash(InCluster));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
