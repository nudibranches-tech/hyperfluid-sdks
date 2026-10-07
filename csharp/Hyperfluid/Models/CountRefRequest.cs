// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CountRefRequest</c> object.</summary>
public sealed partial record CountRefRequest
{
    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public string? Key { get; init; }

    /// <summary>The <c>locked</c> property.</summary>
    [JsonPropertyName("locked")]
    public bool? Locked { get; init; }

    /// <summary>The <c>pipeline_id</c> property.</summary>
    [JsonPropertyName("pipeline_id")]
    public Guid? PipelineId { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public RefStatus? Status { get; init; }

    /// <summary>The <c>updated_at_after</c> property.</summary>
    [JsonPropertyName("updated_at_after")]
    public DateTimeOffset? UpdatedAtAfter { get; init; }

    /// <summary>The <c>updated_at_before</c> property.</summary>
    [JsonPropertyName("updated_at_before")]
    public DateTimeOffset? UpdatedAtBefore { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CountRefRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Locked, other.Locked)
        && global::Hyperfluid.Equality.Equal(PipelineId, other.PipelineId)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(UpdatedAtAfter, other.UpdatedAtAfter)
        && global::Hyperfluid.Equality.Equal(UpdatedAtBefore, other.UpdatedAtBefore)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Locked));
        hash.Add(global::Hyperfluid.Equality.Hash(PipelineId));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAtAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAtBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
