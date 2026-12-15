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
/// An env var whose value is one fact about an <c>HFBucket</c> of the app's
/// organization, resolved by the operator at reconcile time
/// (<c>valueFrom: {type: Bucket}</c>). The bucket must exist in the organization and
/// the caller must hold the bucket permissions the reference amounts to
/// (<c>bucket:read</c>, plus object read/write for the credential fields).
/// </summary>
public sealed partial record BucketRefInput
{
    /// <summary>
    /// <c>HFBucket</c> CR name in the organization namespace.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>
    /// Environment variable name (<c>[A-Za-z_][A-Za-z0-9_]*</c>).
    /// </summary>
    [JsonPropertyName("env_var_name")]
    public required string EnvVarName { get; init; }

    /// <summary>The <c>field</c> property.</summary>
    [JsonPropertyName("field")]
    public required BucketField Field { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketRefInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(EnvVarName, other.EnvVarName)
        && global::Hyperfluid.Equality.Equal(Field, other.Field)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(EnvVarName));
        hash.Add(global::Hyperfluid.Equality.Hash(Field));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
