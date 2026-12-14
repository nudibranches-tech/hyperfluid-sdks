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
/// "Keep" proposals (as proposed, or with the person's words), or "Keep all from files".
/// </summary>
public sealed partial record KeepDescribeRequest
{
    /// <summary>
    /// Proposals kept with the person's words: the item's body, the Part, or <c>{content}</c> of an
    /// Interface file.
    /// </summary>
    [JsonPropertyName("edits")]
    public IReadOnlyList<EditedProposal>? Edits { get; init; }

    /// <summary>
    /// Every proposal read from files and still proposed.
    /// </summary>
    [JsonPropertyName("from_files")]
    public bool? FromFiles { get; init; }

    /// <summary>The <c>ids</c> property.</summary>
    [JsonPropertyName("ids")]
    public IReadOnlyList<string>? Ids { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KeepDescribeRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Edits, other.Edits)
        && global::Hyperfluid.Equality.Equal(FromFiles, other.FromFiles)
        && global::Hyperfluid.Equality.Equal(Ids, other.Ids)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Edits));
        hash.Add(global::Hyperfluid.Equality.Hash(FromFiles));
        hash.Add(global::Hyperfluid.Equality.Hash(Ids));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
