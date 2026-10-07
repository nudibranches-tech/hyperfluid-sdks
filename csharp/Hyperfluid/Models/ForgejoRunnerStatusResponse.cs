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
/// Lifecycle status of the Forgejo runner, derived from <c>ForgejoRunnerStatus</c>.
/// </summary>
public sealed partial record ForgejoRunnerStatusResponse
{
    /// <summary>
    /// Every FQDN the runner's network policy currently allows: registry
    /// hosts, extra FQDNs and the resolved allow-lists.
    /// </summary>
    [JsonPropertyName("effective_egress_fqdns")]
    public required IReadOnlyList<string> EffectiveEgressFqdns { get; init; }

    /// <summary>
    /// CR generation the network policy was last rendered from.
    /// </summary>
    [JsonPropertyName("egress_observed_generation")]
    public long? EgressObservedGeneration { get; init; }

    /// <summary>
    /// Human-readable status message (last error or transition reason).
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Name of the Pod currently managed by the operator.  <c>null</c> before the
    /// Pod is created or after it is deleted.
    /// </summary>
    [JsonPropertyName("observed_pod")]
    public string? ObservedPod { get; init; }

    /// <summary>
    /// Current lifecycle phase string
    /// (<c>"Pending"</c>, <c>"Provisioning"</c>, <c>"Registering"</c>, <c>"Running"</c>, <c>"Failed"</c>).
    /// <c>null</c> before the operator acts on the CR.
    /// </summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>
    /// Whether the runner has successfully registered with its Forgejo instance.
    /// </summary>
    [JsonPropertyName("registered")]
    public required bool Registered { get; init; }

    /// <summary>
    /// Names from <c>allowlists</c> that could not be resolved on the most recent
    /// reconcile — a dangling reference (the <c>EgressAllowlist</c> was deleted or
    /// never existed in this harbor). Non-empty means the runner's egress
    /// policy is narrower than <c>allowlists</c> implies.
    /// </summary>
    [JsonPropertyName("unresolved_allowlists")]
    public required IReadOnlyList<string> UnresolvedAllowlists { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ForgejoRunnerStatusResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EffectiveEgressFqdns, other.EffectiveEgressFqdns)
        && global::Hyperfluid.Equality.Equal(EgressObservedGeneration, other.EgressObservedGeneration)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(ObservedPod, other.ObservedPod)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Registered, other.Registered)
        && global::Hyperfluid.Equality.Equal(UnresolvedAllowlists, other.UnresolvedAllowlists)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveEgressFqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressObservedGeneration));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedPod));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Registered));
        hash.Add(global::Hyperfluid.Equality.Hash(UnresolvedAllowlists));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
