// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AcceptEgressItemRequest</c> object.</summary>
public sealed partial record AcceptEgressItemRequest
{
    /// <summary>
    /// Write a reference to the platform rule that covers the item, instead
    /// of the item's own rule (the item's rule when none covers it whole).
    /// </summary>
    [JsonPropertyName("as_reference")]
    public bool? AsReference { get; init; }

    /// <summary>The <c>comment</c> property.</summary>
    [JsonPropertyName("comment")]
    public string? Comment { get; init; }

    /// <summary>
    /// RFC 3339, in the future.
    /// </summary>
    [JsonPropertyName("expires_at")]
    public string? ExpiresAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AcceptEgressItemRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AsReference, other.AsReference)
        && global::Hyperfluid.Equality.Equal(Comment, other.Comment)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AsReference));
        hash.Add(global::Hyperfluid.Equality.Hash(Comment));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
