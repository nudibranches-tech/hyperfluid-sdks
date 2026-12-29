// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FlinkCheckpointCountsDto</c> object.</summary>
public sealed partial record FlinkCheckpointCountsDto
{
    /// <summary>The <c>completed</c> property.</summary>
    [JsonPropertyName("completed")]
    public required long Completed { get; init; }

    /// <summary>The <c>failed</c> property.</summary>
    [JsonPropertyName("failed")]
    public required long Failed { get; init; }

    /// <summary>The <c>in_progress</c> property.</summary>
    [JsonPropertyName("in_progress")]
    public required long InProgress { get; init; }

    /// <summary>The <c>restored</c> property.</summary>
    [JsonPropertyName("restored")]
    public required long Restored { get; init; }

    /// <summary>The <c>total</c> property.</summary>
    [JsonPropertyName("total")]
    public required long Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkCheckpointCountsDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Completed, other.Completed)
        && global::Hyperfluid.Equality.Equal(Failed, other.Failed)
        && global::Hyperfluid.Equality.Equal(InProgress, other.InProgress)
        && global::Hyperfluid.Equality.Equal(Restored, other.Restored)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Completed));
        hash.Add(global::Hyperfluid.Equality.Hash(Failed));
        hash.Add(global::Hyperfluid.Equality.Hash(InProgress));
        hash.Add(global::Hyperfluid.Equality.Hash(Restored));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
