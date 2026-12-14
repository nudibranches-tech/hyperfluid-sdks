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
/// The origin chip of a proposal: "yggdrasil.yaml l.4", "migrations/…_batches.sql l.3",
/// "Template Internal web app (Python) 1", "A-2 role 'QC lead'", "Crawled /batches · Build b-…",
/// "AI · app/routes.py l.12–40".
/// </summary>
public sealed partial record DescribeOrigin
{
    /// <summary>
    /// The Build a crawled page was rendered from.
    /// </summary>
    [JsonPropertyName("build_id")]
    public Guid? BuildId { get; init; }

    /// <summary>
    /// What the source says: the role's words, the crawled page, the template's name.
    /// </summary>
    [JsonPropertyName("detail")]
    public string? Detail { get; init; }

    /// <summary>
    /// The item it was read from (<c>a2</c>).
    /// </summary>
    [JsonPropertyName("item")]
    public string? Item { get; init; }

    /// <summary>
    /// The first line (1-based).
    /// </summary>
    [JsonPropertyName("line")]
    public int? Line { get; init; }

    /// <summary>
    /// The last line, when it spans several.
    /// </summary>
    [JsonPropertyName("line_end")]
    public int? LineEnd { get; init; }

    /// <summary>
    /// The file (from the repository root), or the template's id.
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required OriginSource Source { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DescribeOrigin? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BuildId, other.BuildId)
        && global::Hyperfluid.Equality.Equal(Detail, other.Detail)
        && global::Hyperfluid.Equality.Equal(Item, other.Item)
        && global::Hyperfluid.Equality.Equal(Line, other.Line)
        && global::Hyperfluid.Equality.Equal(LineEnd, other.LineEnd)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BuildId));
        hash.Add(global::Hyperfluid.Equality.Hash(Detail));
        hash.Add(global::Hyperfluid.Equality.Hash(Item));
        hash.Add(global::Hyperfluid.Equality.Hash(Line));
        hash.Add(global::Hyperfluid.Equality.Hash(LineEnd));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
