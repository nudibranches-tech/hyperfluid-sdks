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
/// A capability: the folder of <c>specs/</c> that holds a product's, or a part's, functional and technical files.
/// </summary>
public sealed partial record CapabilityView
{
    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// The part its files describe; absent for the product itself.
    /// </summary>
    [JsonPropertyName("part")]
    public string? Part { get; init; }

    /// <summary>The <c>spec_path</c> property.</summary>
    [JsonPropertyName("spec_path")]
    public string? SpecPath { get; init; }

    /// <summary>The <c>technical_path</c> property.</summary>
    [JsonPropertyName("technical_path")]
    public string? TechnicalPath { get; init; }

    /// <summary>
    /// The feature's title, from its document (<c># &lt;title&gt;</c>); absent when the document has none.
    /// </summary>
    [JsonPropertyName("title")]
    public string? Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CapabilityView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Part, other.Part)
        && global::Hyperfluid.Equality.Equal(SpecPath, other.SpecPath)
        && global::Hyperfluid.Equality.Equal(TechnicalPath, other.TechnicalPath)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Part));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecPath));
        hash.Add(global::Hyperfluid.Equality.Hash(TechnicalPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
