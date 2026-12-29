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
/// Wire shape of <c>ModelSite</c> with the share as a percentage, so the console
/// does not format a fraction.
/// </summary>
public sealed partial record ModelSiteView
{
    /// <summary>The <c>backends_ready</c> property.</summary>
    [JsonPropertyName("backends_ready")]
    public required int BackendsReady { get; init; }

    /// <summary>The <c>backends_total</c> property.</summary>
    [JsonPropertyName("backends_total")]
    public required int BackendsTotal { get; init; }

    /// <summary>
    /// Whether every backend of the site for this model partitions its prompt
    /// cache per organization, as a probe verified: <c>true</c> when
    /// all are verified, <c>false</c> when one is not, <c>null</c> when the console
    /// cannot tell (the gateway did not answer, or lists no backend of the
    /// site for the model). Read from the gateway's cache isolation state.
    /// Carries no endpoint and no backend name.
    /// </summary>
    [JsonPropertyName("cache_isolated")]
    public bool? CacheIsolated { get; init; }

    /// <summary>The <c>certifications</c> property.</summary>
    [JsonPropertyName("certifications")]
    public required IReadOnlyList<string> Certifications { get; init; }

    /// <summary>The <c>country</c> property.</summary>
    [JsonPropertyName("country")]
    public string? Country { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>The <c>home</c> property.</summary>
    [JsonPropertyName("home")]
    public required bool Home { get; init; }

    /// <summary>
    /// Percent of the site's capacity other organizations may hold, 0 to 100.
    /// </summary>
    [JsonPropertyName("lendable_percent")]
    public int? LendablePercent { get; init; }

    /// <summary>The <c>reachable</c> property.</summary>
    [JsonPropertyName("reachable")]
    public required bool Reachable { get; init; }

    /// <summary>The <c>region</c> property.</summary>
    [JsonPropertyName("region")]
    public string? Region { get; init; }

    /// <summary>The <c>site</c> property.</summary>
    [JsonPropertyName("site")]
    public required string Site { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ModelSiteView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackendsReady, other.BackendsReady)
        && global::Hyperfluid.Equality.Equal(BackendsTotal, other.BackendsTotal)
        && global::Hyperfluid.Equality.Equal(CacheIsolated, other.CacheIsolated)
        && global::Hyperfluid.Equality.Equal(Certifications, other.Certifications)
        && global::Hyperfluid.Equality.Equal(Country, other.Country)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Home, other.Home)
        && global::Hyperfluid.Equality.Equal(LendablePercent, other.LendablePercent)
        && global::Hyperfluid.Equality.Equal(Reachable, other.Reachable)
        && global::Hyperfluid.Equality.Equal(Region, other.Region)
        && global::Hyperfluid.Equality.Equal(Site, other.Site)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackendsReady));
        hash.Add(global::Hyperfluid.Equality.Hash(BackendsTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(CacheIsolated));
        hash.Add(global::Hyperfluid.Equality.Hash(Certifications));
        hash.Add(global::Hyperfluid.Equality.Hash(Country));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Home));
        hash.Add(global::Hyperfluid.Equality.Hash(LendablePercent));
        hash.Add(global::Hyperfluid.Equality.Hash(Reachable));
        hash.Add(global::Hyperfluid.Equality.Hash(Region));
        hash.Add(global::Hyperfluid.Equality.Hash(Site));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
