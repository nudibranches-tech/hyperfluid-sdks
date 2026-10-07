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
/// Response for AI classification operation.
/// </summary>
public sealed partial record AiClassifyResponseBody
{
    /// <summary>The <c>classified_count</c> property.</summary>
    [JsonPropertyName("classified_count")]
    public required long ClassifiedCount { get; init; }

    /// <summary>The <c>failed_count</c> property.</summary>
    [JsonPropertyName("failed_count")]
    public required long FailedCount { get; init; }

    /// <summary>The <c>results</c> property.</summary>
    [JsonPropertyName("results")]
    public required IReadOnlyList<AiClassificationResultResponse> Results { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiClassifyResponseBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClassifiedCount, other.ClassifiedCount)
        && global::Hyperfluid.Equality.Equal(FailedCount, other.FailedCount)
        && global::Hyperfluid.Equality.Equal(Results, other.Results)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClassifiedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Results));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
