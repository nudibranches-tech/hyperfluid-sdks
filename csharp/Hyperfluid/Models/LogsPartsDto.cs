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
/// Which parts of a logs answer were computed (ADR-0064 §4.1). A part that is
/// <c>skipped</c>, <c>failed</c>, <c>timeout</c> or <c>busy</c> is empty on purpose: the status is
/// what tells "nothing matched" from "not answered".
/// </summary>
public sealed partial record LogsPartsDto
{
    /// <summary>The <c>entries</c> property.</summary>
    [JsonPropertyName("entries")]
    public required PartStatus Entries { get; init; }

    /// <summary>The <c>histogram</c> property.</summary>
    [JsonPropertyName("histogram")]
    public required PartStatus Histogram { get; init; }

    /// <summary>The <c>sources</c> property.</summary>
    [JsonPropertyName("sources")]
    public required PartStatus Sources { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LogsPartsDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Entries, other.Entries)
        && global::Hyperfluid.Equality.Equal(Histogram, other.Histogram)
        && global::Hyperfluid.Equality.Equal(Sources, other.Sources)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Entries));
        hash.Add(global::Hyperfluid.Equality.Hash(Histogram));
        hash.Add(global::Hyperfluid.Equality.Hash(Sources));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
