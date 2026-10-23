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
/// What a folder delete actually did. A partial delete is reported, never
/// rounded up to success.
/// </summary>
public sealed partial record DeletePrefixResult
{
    /// <summary>
    /// Objects removed under the prefix, nested folders included.
    /// </summary>
    [JsonPropertyName("deleted")]
    public required long Deleted { get; init; }

    /// <summary>
    /// Objects the store refused to delete (object lock, policy, …), at most
    /// the first 1000 of them.
    /// </summary>
    [JsonPropertyName("failed")]
    public required IReadOnlyList<ObjectDeleteFailure> Failed { get; init; }

    /// <summary>
    /// How many objects the store refused in total, listed or not.
    /// </summary>
    [JsonPropertyName("failed_count")]
    public required long FailedCount { get; init; }

    /// <summary>The <c>prefix</c> property.</summary>
    [JsonPropertyName("prefix")]
    public required string Prefix { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DeletePrefixResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Deleted, other.Deleted)
        && global::Hyperfluid.Equality.Equal(Failed, other.Failed)
        && global::Hyperfluid.Equality.Equal(FailedCount, other.FailedCount)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Deleted));
        hash.Add(global::Hyperfluid.Equality.Hash(Failed));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
