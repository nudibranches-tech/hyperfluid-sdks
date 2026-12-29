// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SetOrganizationEgressRequest</c> object.</summary>
public sealed partial record SetOrganizationEgressRequest
{
    /// <summary>The <c>entries</c> property.</summary>
    [JsonPropertyName("entries")]
    public IReadOnlyList<OrganizationEgressEntryDto>? Entries { get; init; }

    /// <summary>The <c>follows_platform</c> property.</summary>
    [JsonPropertyName("follows_platform")]
    public required bool FollowsPlatform { get; init; }

    /// <summary>
    /// The version the organization's list was read at. When given and the
    /// list changed since, nothing is written: 409 <c>concurrent_write</c>.
    /// </summary>
    [JsonPropertyName("resource_version")]
    public string? ResourceVersion { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetOrganizationEgressRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Entries, other.Entries)
        && global::Hyperfluid.Equality.Equal(FollowsPlatform, other.FollowsPlatform)
        && global::Hyperfluid.Equality.Equal(ResourceVersion, other.ResourceVersion)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Entries));
        hash.Add(global::Hyperfluid.Equality.Hash(FollowsPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
