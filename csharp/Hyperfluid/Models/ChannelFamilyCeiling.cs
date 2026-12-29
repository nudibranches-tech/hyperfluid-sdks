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
/// One family under the ceiling of the installation and the platform.
/// </summary>
public sealed partial record ChannelFamilyCeiling
{
    /// <summary>
    /// Both layers offer it: the organization may allow it.
    /// </summary>
    [JsonPropertyName("allowed")]
    public required bool Allowed { get; init; }

    /// <summary>The <c>closed_by</c> property.</summary>
    [JsonPropertyName("closed_by")]
    public CeilingLayer? ClosedBy { get; init; }

    /// <summary>The <c>family</c> property.</summary>
    [JsonPropertyName("family")]
    public required ChannelFamily Family { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChannelFamilyCeiling? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowed, other.Allowed)
        && global::Hyperfluid.Equality.Equal(ClosedBy, other.ClosedBy)
        && global::Hyperfluid.Equality.Equal(Family, other.Family)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowed));
        hash.Add(global::Hyperfluid.Equality.Hash(ClosedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Family));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
