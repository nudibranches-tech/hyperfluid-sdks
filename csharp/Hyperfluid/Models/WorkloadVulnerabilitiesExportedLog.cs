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
/// Audit payload for an export of the vulnerabilities of an organization's workloads.
/// </summary>
public sealed partial record WorkloadVulnerabilitiesExportedLog
{
    /// <summary>
    /// <c>json</c>, <c>csv</c> or <c>markdown</c>.
    /// </summary>
    [JsonPropertyName("format")]
    public required string Format { get; init; }

    /// <summary>
    /// The exported environment; absent when the export covers all of them.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>
    /// How many vulnerabilities it carried.
    /// </summary>
    [JsonPropertyName("vulnerabilities")]
    public required int Vulnerabilities { get; init; }

    /// <summary>
    /// How many workloads the export covered.
    /// </summary>
    [JsonPropertyName("workloads")]
    public required int Workloads { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkloadVulnerabilitiesExportedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Format, other.Format)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Vulnerabilities, other.Vulnerabilities)
        && global::Hyperfluid.Equality.Equal(Workloads, other.Workloads)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Format));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Vulnerabilities));
        hash.Add(global::Hyperfluid.Equality.Hash(Workloads));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
