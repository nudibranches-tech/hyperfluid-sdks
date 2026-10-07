// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasArticle</c> object.</summary>
public sealed partial record AtlasArticle
{
    /// <summary>The <c>aliases</c> property.</summary>
    [JsonPropertyName("aliases")]
    public IReadOnlyList<string>? Aliases { get; init; }

    /// <summary>The <c>capability_ids</c> property.</summary>
    [JsonPropertyName("capability_ids")]
    public required IReadOnlyList<string> CapabilityIds { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>The <c>locale</c> property.</summary>
    [JsonPropertyName("locale")]
    public required string Locale { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>The <c>personas</c> property.</summary>
    [JsonPropertyName("personas")]
    public required IReadOnlyList<string> Personas { get; init; }

    /// <summary>The <c>reading_minutes</c> property.</summary>
    [JsonPropertyName("reading_minutes")]
    public required int ReadingMinutes { get; init; }

    /// <summary>The <c>related</c> property.</summary>
    [JsonPropertyName("related")]
    public required IReadOnlyList<string> Related { get; init; }

    /// <summary>The <c>route_refs</c> property.</summary>
    [JsonPropertyName("route_refs")]
    public IReadOnlyList<string>? RouteRefs { get; init; }

    /// <summary>The <c>services</c> property.</summary>
    [JsonPropertyName("services")]
    public required IReadOnlyList<string> Services { get; init; }

    /// <summary>The <c>source_paths</c> property.</summary>
    [JsonPropertyName("source_paths")]
    public required IReadOnlyList<string> SourcePaths { get; init; }

    /// <summary>The <c>summary</c> property.</summary>
    [JsonPropertyName("summary")]
    public required string Summary { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>verification</c> property.</summary>
    [JsonPropertyName("verification")]
    public required AtlasVerification Verification { get; init; }

    /// <summary>The <c>markdown</c> property.</summary>
    [JsonPropertyName("markdown")]
    public required string Markdown { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasArticle? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Aliases, other.Aliases)
        && global::Hyperfluid.Equality.Equal(CapabilityIds, other.CapabilityIds)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Locale, other.Locale)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Personas, other.Personas)
        && global::Hyperfluid.Equality.Equal(ReadingMinutes, other.ReadingMinutes)
        && global::Hyperfluid.Equality.Equal(Related, other.Related)
        && global::Hyperfluid.Equality.Equal(RouteRefs, other.RouteRefs)
        && global::Hyperfluid.Equality.Equal(Services, other.Services)
        && global::Hyperfluid.Equality.Equal(SourcePaths, other.SourcePaths)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Verification, other.Verification)
        && global::Hyperfluid.Equality.Equal(Markdown, other.Markdown)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Aliases));
        hash.Add(global::Hyperfluid.Equality.Hash(CapabilityIds));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Locale));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Personas));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadingMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(Related));
        hash.Add(global::Hyperfluid.Equality.Hash(RouteRefs));
        hash.Add(global::Hyperfluid.Equality.Hash(Services));
        hash.Add(global::Hyperfluid.Equality.Hash(SourcePaths));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Verification));
        hash.Add(global::Hyperfluid.Equality.Hash(Markdown));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
