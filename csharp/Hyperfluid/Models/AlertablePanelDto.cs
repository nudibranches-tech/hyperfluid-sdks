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
/// One catalog panel offered as "alert on this panel" — everything the UI
/// needs without also shipping the PromQL template it renders from.
/// </summary>
public sealed partial record AlertablePanelDto
{
    /// <summary>The <c>panel_id</c> property.</summary>
    [JsonPropertyName("panel_id")]
    public required string PanelId { get; init; }

    /// <summary>The <c>resource_kind</c> property.</summary>
    [JsonPropertyName("resource_kind")]
    public required ResourceKind ResourceKind { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>unit</c> property.</summary>
    [JsonPropertyName("unit")]
    public required Unit Unit { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AlertablePanelDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PanelId, other.PanelId)
        && global::Hyperfluid.Equality.Equal(ResourceKind, other.ResourceKind)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Unit, other.Unit)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PanelId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Unit));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
