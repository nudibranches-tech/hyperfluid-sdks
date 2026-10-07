// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>S3SessionCredentials</c> object.</summary>
public sealed partial record S3SessionCredentials
{
    /// <summary>The <c>access_key_id</c> property.</summary>
    [JsonPropertyName("access_key_id")]
    public required string AccessKeyId { get; init; }

    /// <summary>The <c>endpoint</c> property.</summary>
    [JsonPropertyName("endpoint")]
    public required string Endpoint { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>The <c>internal_endpoint</c> property.</summary>
    [JsonPropertyName("internal_endpoint")]
    public required string InternalEndpoint { get; init; }

    /// <summary>
    /// SigV4 signs over the region: ours is the RGW zonegroup <c>api_name</c>
    /// (<c>default</c>), not <c>us-east-1</c>. Wrong value fails every signature check.
    /// </summary>
    [JsonPropertyName("region")]
    public required string Region { get; init; }

    /// <summary>The <c>secret_access_key</c> property.</summary>
    [JsonPropertyName("secret_access_key")]
    public required string SecretAccessKey { get; init; }

    /// <summary>The <c>session_token</c> property.</summary>
    [JsonPropertyName("session_token")]
    public required string SessionToken { get; init; }

    /// <summary>The <c>tenant</c> property.</summary>
    [JsonPropertyName("tenant")]
    public required string Tenant { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(S3SessionCredentials? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessKeyId, other.AccessKeyId)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(InternalEndpoint, other.InternalEndpoint)
        && global::Hyperfluid.Equality.Equal(Region, other.Region)
        && global::Hyperfluid.Equality.Equal(SecretAccessKey, other.SecretAccessKey)
        && global::Hyperfluid.Equality.Equal(SessionToken, other.SessionToken)
        && global::Hyperfluid.Equality.Equal(Tenant, other.Tenant)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(InternalEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Region));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretAccessKey));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionToken));
        hash.Add(global::Hyperfluid.Equality.Hash(Tenant));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
