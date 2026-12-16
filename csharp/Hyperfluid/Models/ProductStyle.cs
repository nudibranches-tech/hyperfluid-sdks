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
/// Where a product stands against the catalog Style, read from its <c>main</c>.
/// </summary>
public sealed partial record ProductStyle
{
    /// <summary>
    /// The version whose <c>theme.css</c> is on <c>main</c>, byte for byte (D5).
    /// </summary>
    [JsonPropertyName("applied")]
    public int? Applied { get; init; }

    /// <summary>
    /// The newest published version.
    /// </summary>
    [JsonPropertyName("latest")]
    public int? Latest { get; init; }

    /// <summary>The <c>open_change</c> property.</summary>
    [JsonPropertyName("open_change")]
    public StyleApplyRef? OpenChange { get; init; }

    /// <summary>
    /// <c>theme.css</c> is on <c>main</c> and is no published version (edited, or its header forged).
    /// </summary>
    [JsonPropertyName("theme_modified")]
    public required bool ThemeModified { get; init; }

    /// <summary>
    /// The design system of the product, as <c>yggdrasil.yaml</c> names it (<c>yggdrasil-ui@1.1</c>).
    /// </summary>
    [JsonPropertyName("ui_version")]
    public string? UiVersion { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProductStyle? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Applied, other.Applied)
        && global::Hyperfluid.Equality.Equal(Latest, other.Latest)
        && global::Hyperfluid.Equality.Equal(OpenChange, other.OpenChange)
        && global::Hyperfluid.Equality.Equal(ThemeModified, other.ThemeModified)
        && global::Hyperfluid.Equality.Equal(UiVersion, other.UiVersion)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Applied));
        hash.Add(global::Hyperfluid.Equality.Hash(Latest));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenChange));
        hash.Add(global::Hyperfluid.Equality.Hash(ThemeModified));
        hash.Add(global::Hyperfluid.Equality.Hash(UiVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
