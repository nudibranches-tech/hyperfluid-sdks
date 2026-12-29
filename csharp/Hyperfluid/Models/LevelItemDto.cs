// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>LevelItemDto</c> object.</summary>
public sealed partial record LevelItemDto
{
    /// <summary>The <c>accepted_at</c> property.</summary>
    [JsonPropertyName("accepted_at")]
    public string? AcceptedAt { get; init; }

    /// <summary>
    /// Who wrote the organization's entry (an acceptance), when recorded.
    /// </summary>
    [JsonPropertyName("accepted_by")]
    public string? AcceptedBy { get; init; }

    /// <summary>The <c>applied</c> property.</summary>
    [JsonPropertyName("applied")]
    public required bool Applied { get; init; }

    /// <summary>The <c>destination</c> property.</summary>
    [JsonPropertyName("destination")]
    public required string Destination { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public string? ExpiresAt { get; init; }

    /// <summary>
    /// The platform rule the item comes from (<c>platform</c>,
    /// <c>platform_rule_reference</c>).
    /// </summary>
    [JsonPropertyName("reference")]
    public string? Reference { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public required EgressRuleDto Rule { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required EgressLevelSourceDto Source { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LevelItemDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcceptedAt, other.AcceptedAt)
        && global::Hyperfluid.Equality.Equal(AcceptedBy, other.AcceptedBy)
        && global::Hyperfluid.Equality.Equal(Applied, other.Applied)
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Reference, other.Reference)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Applied));
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Reference));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
