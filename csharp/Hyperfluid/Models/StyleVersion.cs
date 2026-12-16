// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>StyleVersion</c> object.</summary>
public sealed partial record StyleVersion
{
    /// <summary>The <c>note</c> property.</summary>
    [JsonPropertyName("note")]
    public string? Note { get; init; }

    /// <summary>The <c>published_at</c> property.</summary>
    [JsonPropertyName("published_at")]
    public required DateTimeOffset PublishedAt { get; init; }

    /// <summary>The <c>published_by</c> property.</summary>
    [JsonPropertyName("published_by")]
    public required Guid PublishedBy { get; init; }

    /// <summary>The <c>published_by_name</c> property.</summary>
    [JsonPropertyName("published_by_name")]
    public required string PublishedByName { get; init; }

    /// <summary>The <c>theme_sha256</c> property.</summary>
    [JsonPropertyName("theme_sha256")]
    public required string ThemeSha256 { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required int Version { get; init; }

    /// <summary>The <c>contrast</c> property.</summary>
    [JsonPropertyName("contrast")]
    public required ContrastReport Contrast { get; init; }

    /// <summary>The <c>logo</c> property.</summary>
    [JsonPropertyName("logo")]
    public StyleLogoView? Logo { get; init; }

    /// <summary>The <c>ui_version</c> property.</summary>
    [JsonPropertyName("ui_version")]
    public required string UiVersion { get; init; }

    /// <summary>The <c>values</c> property.</summary>
    [JsonPropertyName("values")]
    public required StyleValues Values { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StyleVersion? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Note, other.Note)
        && global::Hyperfluid.Equality.Equal(PublishedAt, other.PublishedAt)
        && global::Hyperfluid.Equality.Equal(PublishedBy, other.PublishedBy)
        && global::Hyperfluid.Equality.Equal(PublishedByName, other.PublishedByName)
        && global::Hyperfluid.Equality.Equal(ThemeSha256, other.ThemeSha256)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(Contrast, other.Contrast)
        && global::Hyperfluid.Equality.Equal(Logo, other.Logo)
        && global::Hyperfluid.Equality.Equal(UiVersion, other.UiVersion)
        && global::Hyperfluid.Equality.Equal(Values, other.Values)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Note));
        hash.Add(global::Hyperfluid.Equality.Hash(PublishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PublishedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(PublishedByName));
        hash.Add(global::Hyperfluid.Equality.Hash(ThemeSha256));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(Contrast));
        hash.Add(global::Hyperfluid.Equality.Hash(Logo));
        hash.Add(global::Hyperfluid.Equality.Hash(UiVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Values));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
