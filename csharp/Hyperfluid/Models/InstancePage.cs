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
/// A page of instances plus the cursor echoed back and whether more rows exist.
/// </summary>
public sealed partial record InstancePage
{
    /// <summary>
    /// <c>true</c> when the backing table has at least one more row past this page
    /// (computed by over-fetching one row, so it needs no <c>COUNT(*)</c>).
    /// </summary>
    [JsonPropertyName("has_more")]
    public required bool HasMore { get; init; }

    /// <summary>The <c>instances</c> property.</summary>
    [JsonPropertyName("instances")]
    public required IReadOnlyList<ObjectInstance> Instances { get; init; }

    /// <summary>The <c>limit</c> property.</summary>
    [JsonPropertyName("limit")]
    public required long Limit { get; init; }

    /// <summary>The <c>object_type_id</c> property.</summary>
    [JsonPropertyName("object_type_id")]
    public required Guid ObjectTypeId { get; init; }

    /// <summary>The <c>offset</c> property.</summary>
    [JsonPropertyName("offset")]
    public required long Offset { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstancePage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(HasMore, other.HasMore)
        && global::Hyperfluid.Equality.Equal(Instances, other.Instances)
        && global::Hyperfluid.Equality.Equal(Limit, other.Limit)
        && global::Hyperfluid.Equality.Equal(ObjectTypeId, other.ObjectTypeId)
        && global::Hyperfluid.Equality.Equal(Offset, other.Offset)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(HasMore));
        hash.Add(global::Hyperfluid.Equality.Hash(Instances));
        hash.Add(global::Hyperfluid.Equality.Hash(Limit));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectTypeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Offset));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
