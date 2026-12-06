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
/// The service class the organization gets on one model (D8).
/// </summary>
public sealed partial record ModelServiceClass
{
    /// <summary>
    /// The model's policy has a <c>priority</c> block, so classes are in force on
    /// it. False: the gateway applies no class and serves in arrival order.
    /// </summary>
    [JsonPropertyName("class_applies")]
    public required bool ClassApplies { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public required string Model { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public required ModelOwner Owner { get; init; }

    /// <summary>
    /// Reserved slots listed for the organization on this model, cluster-wide.
    /// </summary>
    [JsonPropertyName("reserved_slots")]
    public int? ReservedSlots { get; init; }

    /// <summary>The <c>service_class</c> property.</summary>
    [JsonPropertyName("service_class")]
    public required string ServiceClass { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required ClassSource Source { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ModelServiceClass? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClassApplies, other.ClassApplies)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(ReservedSlots, other.ReservedSlots)
        && global::Hyperfluid.Equality.Equal(ServiceClass, other.ServiceClass)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClassApplies));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(ReservedSlots));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceClass));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
