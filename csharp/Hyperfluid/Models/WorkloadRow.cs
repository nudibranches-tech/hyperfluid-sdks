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
/// One workload row — containers of a <c>(namespace, kind, name)</c> group rolled
/// up to the images they run and the worst-case posture across them.
/// </summary>
public sealed partial record WorkloadRow
{
    /// <summary>The <c>containers</c> property.</summary>
    [JsonPropertyName("containers")]
    public required long Containers { get; init; }

    /// <summary>The <c>counts</c> property.</summary>
    [JsonPropertyName("counts")]
    public required VulnerabilityCounts Counts { get; init; }

    /// <summary>The <c>egress_policy</c> property.</summary>
    [JsonPropertyName("egress_policy")]
    public required bool EgressPolicy { get; init; }

    /// <summary>The <c>exposed</c> property.</summary>
    [JsonPropertyName("exposed")]
    public required bool Exposed { get; init; }

    /// <summary>The <c>exposure_hosts</c> property.</summary>
    [JsonPropertyName("exposure_hosts")]
    public required IReadOnlyList<string> ExposureHosts { get; init; }

    /// <summary>The <c>fixable</c> property.</summary>
    [JsonPropertyName("fixable")]
    public required FixableCounts Fixable { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>The <c>harbor_slug</c> property.</summary>
    [JsonPropertyName("harbor_slug")]
    public string? HarborSlug { get; init; }

    /// <summary>The <c>images</c> property.</summary>
    [JsonPropertyName("images")]
    public required IReadOnlyList<ImageRef> Images { get; init; }

    /// <summary>The <c>ingress_policy</c> property.</summary>
    [JsonPropertyName("ingress_policy")]
    public required bool IngressPolicy { get; init; }

    /// <summary>
    /// Every container of this workload is platform machinery (the per-org
    /// OPA, the DataDock's Trino, Strimzi's entity operator…). Only ever
    /// <c>true</c> in a cockpit ([<c>Audience::Platform</c>]) response — an
    /// organization never sees such a workload at all.
    /// </summary>
    [JsonPropertyName("internal")]
    public required bool Internal { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required WorkloadKind Kind { get; init; }

    /// <summary>The <c>last_termination_reason</c> property.</summary>
    [JsonPropertyName("last_termination_reason")]
    public string? LastTerminationReason { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public required string Namespace { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public Guid? OrganizationId { get; init; }

    /// <summary>The <c>restart_count</c> property.</summary>
    [JsonPropertyName("restart_count")]
    public required int RestartCount { get; init; }

    /// <summary>The <c>risk_tier</c> property.</summary>
    [JsonPropertyName("risk_tier")]
    public required int RiskTier { get; init; }

    /// <summary>The <c>scan_state</c> property.</summary>
    [JsonPropertyName("scan_state")]
    public required ScanState ScanState { get; init; }

    /// <summary>The <c>severity_max</c> property.</summary>
    [JsonPropertyName("severity_max")]
    public string? SeverityMax { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkloadRow? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Containers, other.Containers)
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(EgressPolicy, other.EgressPolicy)
        && global::Hyperfluid.Equality.Equal(Exposed, other.Exposed)
        && global::Hyperfluid.Equality.Equal(ExposureHosts, other.ExposureHosts)
        && global::Hyperfluid.Equality.Equal(Fixable, other.Fixable)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(HarborSlug, other.HarborSlug)
        && global::Hyperfluid.Equality.Equal(Images, other.Images)
        && global::Hyperfluid.Equality.Equal(IngressPolicy, other.IngressPolicy)
        && global::Hyperfluid.Equality.Equal(Internal, other.Internal)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(LastTerminationReason, other.LastTerminationReason)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(RestartCount, other.RestartCount)
        && global::Hyperfluid.Equality.Equal(RiskTier, other.RiskTier)
        && global::Hyperfluid.Equality.Equal(ScanState, other.ScanState)
        && global::Hyperfluid.Equality.Equal(SeverityMax, other.SeverityMax)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Containers));
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(Exposed));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposureHosts));
        hash.Add(global::Hyperfluid.Equality.Hash(Fixable));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(Images));
        hash.Add(global::Hyperfluid.Equality.Hash(IngressPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(Internal));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(LastTerminationReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(RestartCount));
        hash.Add(global::Hyperfluid.Equality.Hash(RiskTier));
        hash.Add(global::Hyperfluid.Equality.Hash(ScanState));
        hash.Add(global::Hyperfluid.Equality.Hash(SeverityMax));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
