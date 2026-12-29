// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AlertRuleTemplateDto</c> object.</summary>
public sealed partial record AlertRuleTemplateDto
{
    /// <summary>The <c>comparator</c> property.</summary>
    [JsonPropertyName("comparator")]
    public required Comparator Comparator { get; init; }

    /// <summary>The <c>default_critical</c> property.</summary>
    [JsonPropertyName("default_critical")]
    public double? DefaultCritical { get; init; }

    /// <summary>The <c>default_for_seconds</c> property.</summary>
    [JsonPropertyName("default_for_seconds")]
    public required int DefaultForSeconds { get; init; }

    /// <summary>The <c>default_warning</c> property.</summary>
    [JsonPropertyName("default_warning")]
    public double? DefaultWarning { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// The catalog panel the rule watches (<c>GET .../alerting/alertable-panels</c>).
    /// </summary>
    [JsonPropertyName("panel_id")]
    public required string PanelId { get; init; }

    /// <summary>The <c>resource_kind</c> property.</summary>
    [JsonPropertyName("resource_kind")]
    public required ResourceKind ResourceKind { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AlertRuleTemplateDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Comparator, other.Comparator)
        && global::Hyperfluid.Equality.Equal(DefaultCritical, other.DefaultCritical)
        && global::Hyperfluid.Equality.Equal(DefaultForSeconds, other.DefaultForSeconds)
        && global::Hyperfluid.Equality.Equal(DefaultWarning, other.DefaultWarning)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(PanelId, other.PanelId)
        && global::Hyperfluid.Equality.Equal(ResourceKind, other.ResourceKind)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Comparator));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultCritical));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultForSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultWarning));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(PanelId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
