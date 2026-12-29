// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>WorkloadEgressStatus</c> object.</summary>
public sealed partial record WorkloadEgressStatus
{
    /// <summary>
    /// Every attached list exists and every item of it is Accepted and held by the environment.
    /// </summary>
    [JsonPropertyName("compliant")]
    public required bool Compliant { get; init; }

    /// <summary>
    /// The workload's egress policy is in force in the <c>Enforced</c> mode.
    /// </summary>
    [JsonPropertyName("enforced")]
    public required bool Enforced { get; init; }

    /// <summary>
    /// Items of the attached lists and of what the environment applies. At most 200 are listed.
    /// </summary>
    [JsonPropertyName("items")]
    public IReadOnlyList<WorkloadItemStatus>? Items { get; init; }

    /// <summary>The <c>missingLists</c> property.</summary>
    [JsonPropertyName("missingLists")]
    public IReadOnlyList<string>? MissingLists { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required EgressMode Mode { get; init; }

    /// <summary>The <c>observedGeneration</c> property.</summary>
    [JsonPropertyName("observedGeneration")]
    public long? ObservedGeneration { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkloadEgressStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Compliant, other.Compliant)
        && global::Hyperfluid.Equality.Equal(Enforced, other.Enforced)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(MissingLists, other.MissingLists)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(ObservedGeneration, other.ObservedGeneration)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Compliant));
        hash.Add(global::Hyperfluid.Equality.Hash(Enforced));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(MissingLists));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedGeneration));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
