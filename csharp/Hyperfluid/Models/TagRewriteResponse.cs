// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TagRewriteResponse</c> object.</summary>
public sealed partial record TagRewriteResponse
{
    /// <summary>The <c>dry_run</c> property.</summary>
    [JsonPropertyName("dry_run")]
    public required bool DryRun { get; init; }

    /// <summary>
    /// Resources carrying a tag the caller may read but not edit, left as
    /// they are, per kind. Resources the caller cannot read are never counted.
    /// </summary>
    [JsonPropertyName("skipped")]
    public required IReadOnlyList<TaggedKindCount> Skipped { get; init; }

    /// <summary>
    /// Resources changed (or, for a dry run, that would change), per kind.
    /// </summary>
    [JsonPropertyName("updated")]
    public required IReadOnlyList<TaggedKindCount> Updated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TagRewriteResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DryRun, other.DryRun)
        && global::Hyperfluid.Equality.Equal(Skipped, other.Skipped)
        && global::Hyperfluid.Equality.Equal(Updated, other.Updated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DryRun));
        hash.Add(global::Hyperfluid.Equality.Hash(Skipped));
        hash.Add(global::Hyperfluid.Equality.Hash(Updated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
