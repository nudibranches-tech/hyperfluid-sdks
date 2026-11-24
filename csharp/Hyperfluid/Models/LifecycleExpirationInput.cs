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
/// "Expire current versions" (after <c>days</c>, or on <c>date</c> at midnight UTC),
/// or "remove expired delete markers": one of them per rule.
/// </summary>
public sealed partial record LifecycleExpirationInput
{
    /// <summary>
    /// RFC 3339, midnight UTC.
    /// </summary>
    [JsonPropertyName("date")]
    public string? Date { get; init; }

    /// <summary>The <c>days</c> property.</summary>
    [JsonPropertyName("days")]
    public int? Days { get; init; }

    /// <summary>The <c>expired_object_delete_marker</c> property.</summary>
    [JsonPropertyName("expired_object_delete_marker")]
    public bool? ExpiredObjectDeleteMarker { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LifecycleExpirationInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Date, other.Date)
        && global::Hyperfluid.Equality.Equal(Days, other.Days)
        && global::Hyperfluid.Equality.Equal(ExpiredObjectDeleteMarker, other.ExpiredObjectDeleteMarker)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Date));
        hash.Add(global::Hyperfluid.Equality.Hash(Days));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiredObjectDeleteMarker));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
