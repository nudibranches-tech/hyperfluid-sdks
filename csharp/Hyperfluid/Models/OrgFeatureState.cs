// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrgFeatureState</c> object.</summary>
public sealed partial record OrgFeatureState
{
    /// <summary>
    /// Whether this deployment ships the product at all: its own Helm switch
    /// and every switch of what it requires, transitively, are on. A product
    /// that is not <c>available</c> cannot be requested (<c>FEATURE_UNAVAILABLE</c>);
    /// one that is <c>available</c> but not <c>enabled</c> can (ADR-0077).
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>feature</c> property.</summary>
    [JsonPropertyName("feature")]
    public required OrgFeature Feature { get; init; }

    /// <summary>
    /// Whether the organization may ask for the product through an access
    /// request (ADR-0077): false for a product only a platform admin turns on
    /// from the cockpit, or one that needs such a product the org lacks. The
    /// console shows no request form and no locked entry for it.
    /// </summary>
    [JsonPropertyName("requestable")]
    public required bool Requestable { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgFeatureState? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Feature, other.Feature)
        && global::Hyperfluid.Equality.Equal(Requestable, other.Requestable)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Feature));
        hash.Add(global::Hyperfluid.Equality.Hash(Requestable));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
