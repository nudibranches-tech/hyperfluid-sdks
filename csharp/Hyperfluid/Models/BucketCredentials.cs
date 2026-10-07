// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BucketCredentials</c> object.</summary>
public sealed partial record BucketCredentials
{
    /// <summary>The <c>access_key</c> property.</summary>
    [JsonPropertyName("access_key")]
    public required string AccessKey { get; init; }

    /// <summary>The <c>endpoint</c> property.</summary>
    [JsonPropertyName("endpoint")]
    public required string Endpoint { get; init; }

    /// <summary>The <c>secret_key</c> property.</summary>
    [JsonPropertyName("secret_key")]
    public required string SecretKey { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketCredentials? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessKey, other.AccessKey)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(SecretKey, other.SecretKey)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretKey));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
