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
/// The Design tab (<c>GET …/products/{id}/design</c>).
/// </summary>
public sealed partial record DesignView
{
    /// <summary>The <c>capture</c> property.</summary>
    [JsonPropertyName("capture")]
    public CaptureSummary? Capture { get; init; }

    /// <summary>The <c>checks</c> property.</summary>
    [JsonPropertyName("checks")]
    public required IReadOnlyList<DesignCheck> Checks { get; init; }

    /// <summary>The <c>design_system</c> property.</summary>
    [JsonPropertyName("design_system")]
    public DesignSystemFact? DesignSystem { get; init; }

    /// <summary>
    /// Pages the last crawl of the app found (Describe what's built); <c>None</c>: never crawled.
    /// </summary>
    [JsonPropertyName("discovered_pages")]
    public int? DiscoveredPages { get; init; }

    /// <summary>The <c>features</c> property.</summary>
    [JsonPropertyName("features")]
    public required IReadOnlyList<DesignFeature> Features { get; init; }

    /// <summary>
    /// What went wrong reading the Spec or <c>yggdrasil.yaml</c> at that commit.
    /// </summary>
    [JsonPropertyName("issues")]
    public required IReadOnlyList<string> Issues { get; init; }

    /// <summary>The <c>languages</c> property.</summary>
    [JsonPropertyName("languages")]
    public required IReadOnlyList<string> Languages { get; init; }

    /// <summary>The <c>roles</c> property.</summary>
    [JsonPropertyName("roles")]
    public required IReadOnlyList<DesignRole> Roles { get; init; }

    /// <summary>The <c>screens</c> property.</summary>
    [JsonPropertyName("screens")]
    public required IReadOnlyList<DesignScreen> Screens { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required DesignSource Source { get; init; }

    /// <summary>
    /// The version bar: the releases, newest first, then the head of <c>main</c>.
    /// </summary>
    [JsonPropertyName("sources")]
    public required IReadOnlyList<DesignSourceOption> Sources { get; init; }

    /// <summary>The <c>template</c> property.</summary>
    [JsonPropertyName("template")]
    public TemplateFact? Template { get; init; }

    /// <summary>The <c>translations</c> property.</summary>
    [JsonPropertyName("translations")]
    public required IReadOnlyList<TranslationMissing> Translations { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DesignView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capture, other.Capture)
        && global::Hyperfluid.Equality.Equal(Checks, other.Checks)
        && global::Hyperfluid.Equality.Equal(DesignSystem, other.DesignSystem)
        && global::Hyperfluid.Equality.Equal(DiscoveredPages, other.DiscoveredPages)
        && global::Hyperfluid.Equality.Equal(Features, other.Features)
        && global::Hyperfluid.Equality.Equal(Issues, other.Issues)
        && global::Hyperfluid.Equality.Equal(Languages, other.Languages)
        && global::Hyperfluid.Equality.Equal(Roles, other.Roles)
        && global::Hyperfluid.Equality.Equal(Screens, other.Screens)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Sources, other.Sources)
        && global::Hyperfluid.Equality.Equal(Template, other.Template)
        && global::Hyperfluid.Equality.Equal(Translations, other.Translations)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capture));
        hash.Add(global::Hyperfluid.Equality.Hash(Checks));
        hash.Add(global::Hyperfluid.Equality.Hash(DesignSystem));
        hash.Add(global::Hyperfluid.Equality.Hash(DiscoveredPages));
        hash.Add(global::Hyperfluid.Equality.Hash(Features));
        hash.Add(global::Hyperfluid.Equality.Hash(Issues));
        hash.Add(global::Hyperfluid.Equality.Hash(Languages));
        hash.Add(global::Hyperfluid.Equality.Hash(Roles));
        hash.Add(global::Hyperfluid.Equality.Hash(Screens));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Sources));
        hash.Add(global::Hyperfluid.Equality.Hash(Template));
        hash.Add(global::Hyperfluid.Equality.Hash(Translations));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
