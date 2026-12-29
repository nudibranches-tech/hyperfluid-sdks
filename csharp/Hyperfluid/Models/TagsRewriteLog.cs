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
/// Audit payload for a rename, merge or delete of a tag across the
/// organization. No resource is named: the counts are those
/// the caller's own scope let through.
/// </summary>
public sealed partial record TagsRewriteLog
{
    /// <summary>
    /// <c>rename</c>, <c>merge</c> or <c>delete</c>.
    /// </summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>
    /// The tags removed.
    /// </summary>
    [JsonPropertyName("from")]
    public required IReadOnlyList<string> From { get; init; }

    /// <summary>
    /// Resources the caller may read but not edit, left as they were, per kind.
    /// </summary>
    [JsonPropertyName("skipped")]
    public required IReadOnlyList<TagsRewriteKindCount> Skipped { get; init; }

    /// <summary>
    /// The tag put in their place; absent for a delete.
    /// </summary>
    [JsonPropertyName("to")]
    public string? To { get; init; }

    /// <summary>
    /// Resources changed, per kind.
    /// </summary>
    [JsonPropertyName("updated")]
    public required IReadOnlyList<TagsRewriteKindCount> Updated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TagsRewriteLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Skipped, other.Skipped)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(Updated, other.Updated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Skipped));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(Updated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
