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
/// Who holds an FQDN. Identity is filled in only for holders in the caller's own org.
/// </summary>
public sealed partial record CustomDomainHolder
{
    /// <summary>
    /// Slug of the holding app. <c>None</c> for holders in another organization.
    /// </summary>
    [JsonPropertyName("app_slug")]
    public string? AppSlug { get; init; }

    /// <summary>
    /// Console id of the holding app. <c>None</c> for holders in another organization.
    /// </summary>
    [JsonPropertyName("container_app_id")]
    public Guid? ContainerAppId { get; init; }

    /// <summary>
    /// Harbor the holding app lives in, needed to link to it. <c>None</c> for holders in
    /// another organization.
    /// </summary>
    [JsonPropertyName("harbor_slug")]
    public string? HarborSlug { get; init; }

    /// <summary>
    /// True when the holding app belongs to the caller's organization.
    /// </summary>
    [JsonPropertyName("same_organization")]
    public required bool SameOrganization { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CustomDomainHolder? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppSlug, other.AppSlug)
        && global::Hyperfluid.Equality.Equal(ContainerAppId, other.ContainerAppId)
        && global::Hyperfluid.Equality.Equal(HarborSlug, other.HarborSlug)
        && global::Hyperfluid.Equality.Equal(SameOrganization, other.SameOrganization)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerAppId));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(SameOrganization));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
