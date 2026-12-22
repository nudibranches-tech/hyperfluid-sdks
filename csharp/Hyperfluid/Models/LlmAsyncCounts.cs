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
/// How many batches, async requests and files an organization has: the totals of the three
/// lists of the Deferred page, which show every row still stored (a row whose content is
/// deleted stays as metadata until the metadata retention ends, and still counts).
/// </summary>
public sealed partial record LlmAsyncCounts
{
    /// <summary>The <c>batches</c> property.</summary>
    [JsonPropertyName("batches")]
    public required long Batches { get; init; }

    /// <summary>The <c>files</c> property.</summary>
    [JsonPropertyName("files")]
    public required long Files { get; init; }

    /// <summary>The <c>requests</c> property.</summary>
    [JsonPropertyName("requests")]
    public required long Requests { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LlmAsyncCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Batches, other.Batches)
        && global::Hyperfluid.Equality.Equal(Files, other.Files)
        && global::Hyperfluid.Equality.Equal(Requests, other.Requests)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Batches));
        hash.Add(global::Hyperfluid.Equality.Hash(Files));
        hash.Add(global::Hyperfluid.Equality.Hash(Requests));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
