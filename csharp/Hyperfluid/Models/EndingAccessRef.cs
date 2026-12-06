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
/// An access that ends soon, by a request of the caller.
/// </summary>
public sealed partial record EndingAccessRef
{
    /// <summary>The <c>ends_at</c> property.</summary>
    [JsonPropertyName("ends_at")]
    public required DateTimeOffset EndsAt { get; init; }

    /// <summary>
    /// What the console labels the row with: the permission key, or
    /// <c>role:&lt;role id&gt;</c> for a role.
    /// </summary>
    [JsonPropertyName("label_key")]
    public required string LabelKey { get; init; }

    /// <summary>
    /// The request that wrote the access.
    /// </summary>
    [JsonPropertyName("request_id")]
    public required Guid RequestId { get; init; }

    /// <summary>
    /// The scope the access is limited to; <c>*</c> for the whole organization.
    /// </summary>
    [JsonPropertyName("scope_path")]
    public required string ScopePath { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EndingAccessRef? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EndsAt, other.EndsAt)
        && global::Hyperfluid.Equality.Equal(LabelKey, other.LabelKey)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EndsAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LabelKey));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
