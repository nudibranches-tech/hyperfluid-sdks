// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasManifest</c> object.</summary>
public sealed partial record AtlasManifest
{
    /// <summary>The <c>articles</c> property.</summary>
    [JsonPropertyName("articles")]
    public required IReadOnlyList<AtlasArticleSummary> Articles { get; init; }

    /// <summary>The <c>personas</c> property.</summary>
    [JsonPropertyName("personas")]
    public required IReadOnlyList<AtlasPersona> Personas { get; init; }

    /// <summary>The <c>schema_version</c> property.</summary>
    [JsonPropertyName("schema_version")]
    public required int SchemaVersion { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasManifest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Articles, other.Articles)
        && global::Hyperfluid.Equality.Equal(Personas, other.Personas)
        && global::Hyperfluid.Equality.Equal(SchemaVersion, other.SchemaVersion)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Articles));
        hash.Add(global::Hyperfluid.Equality.Hash(Personas));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
