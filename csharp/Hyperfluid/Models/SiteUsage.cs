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
/// Tokens and requests served by one site for one reason, in a window.
/// </summary>
public sealed partial record SiteUsage
{
    /// <summary>The <c>input_tokens</c> property.</summary>
    [JsonPropertyName("input_tokens")]
    public required long InputTokens { get; init; }

    /// <summary>The <c>output_tokens</c> property.</summary>
    [JsonPropertyName("output_tokens")]
    public required long OutputTokens { get; init; }

    /// <summary>The <c>request_count</c> property.</summary>
    [JsonPropertyName("request_count")]
    public required long RequestCount { get; init; }

    /// <summary>
    /// <c>home</c>, <c>overflow_saturated</c>, <c>overflow_unhealthy</c>, <c>constraint</c> or
    /// <c>fallback</c>. Absent like <c>site</c>.
    /// </summary>
    [JsonPropertyName("route_reason")]
    public string? RouteReason { get; init; }

    /// <summary>
    /// The site's public alias. Absent: usage the gateway did not attribute to
    /// a site (federation off, or before it was turned on).
    /// </summary>
    [JsonPropertyName("site")]
    public string? Site { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SiteUsage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(InputTokens, other.InputTokens)
        && global::Hyperfluid.Equality.Equal(OutputTokens, other.OutputTokens)
        && global::Hyperfluid.Equality.Equal(RequestCount, other.RequestCount)
        && global::Hyperfluid.Equality.Equal(RouteReason, other.RouteReason)
        && global::Hyperfluid.Equality.Equal(Site, other.Site)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(InputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestCount));
        hash.Add(global::Hyperfluid.Equality.Hash(RouteReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Site));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
