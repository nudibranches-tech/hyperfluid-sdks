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
/// Destinations the platform opened for this organization.
/// </summary>
public sealed partial record EgressOpeningDto
{
    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>platform_rule</c> property.</summary>
    [JsonPropertyName("platform_rule")]
    public required string PlatformRule { get; init; }

    /// <summary>The <c>required</c> property.</summary>
    [JsonPropertyName("required")]
    public required bool Required { get; init; }

    /// <summary>The <c>rules</c> property.</summary>
    [JsonPropertyName("rules")]
    public required IReadOnlyList<EgressRuleDto> Rules { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required EgressOpeningSourceDto Source { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EgressOpeningDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(PlatformRule, other.PlatformRule)
        && global::Hyperfluid.Equality.Equal(Required, other.Required)
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformRule));
        hash.Add(global::Hyperfluid.Equality.Hash(Required));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
