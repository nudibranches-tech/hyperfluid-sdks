// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateEgressListRequest</c> object.</summary>
public sealed partial record UpdateEgressListRequest
{
    /// <summary>The <c>accept</c> property.</summary>
    [JsonPropertyName("accept")]
    public bool? Accept { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>The <c>inherit</c> property.</summary>
    [JsonPropertyName("inherit")]
    public bool? Inherit { get; init; }

    /// <summary>
    /// The <c>resource_version</c> of the list as read. When given and the list
    /// changed since, nothing is written: 409 <c>concurrent_write</c>. Absent,
    /// the replacement wins.
    /// </summary>
    [JsonPropertyName("resource_version")]
    public string? ResourceVersion { get; init; }

    /// <summary>The <c>rules</c> property.</summary>
    [JsonPropertyName("rules")]
    public required IReadOnlyList<EgressRuleDto> Rules { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateEgressListRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Accept, other.Accept)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Inherit, other.Inherit)
        && global::Hyperfluid.Equality.Equal(ResourceVersion, other.ResourceVersion)
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Accept));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Inherit));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
