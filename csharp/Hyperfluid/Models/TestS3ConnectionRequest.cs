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
/// What a pipeline's <c>external_s3</c> block says, minus the prefix field, plus the
/// prefix the probe lists under.
/// </summary>
public sealed partial record TestS3ConnectionRequest
{
    /// <summary>
    /// Bucket name on the external server.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>The <c>credentials_secret</c> property.</summary>
    [JsonPropertyName("credentials_secret")]
    public required SecretRef CredentialsSecret { get; init; }

    /// <summary>
    /// Base URL of the S3 API, for example <c>https://s3.example.com</c>. <c>https</c>
    /// only unless the console allows insecure endpoints; never a host inside
    /// the cluster, a loopback or a link-local address.
    /// </summary>
    [JsonPropertyName("endpoint")]
    public required string Endpoint { get; init; }

    /// <summary>
    /// Address the bucket as <c>endpoint/bucket</c> instead of <c>bucket.endpoint</c>.
    /// Defaults to <c>true</c>.
    /// </summary>
    [JsonPropertyName("path_style")]
    public bool? PathStyle { get; init; }

    /// <summary>
    /// SigV4 signing region. Defaults to <c>us-east-1</c>.
    /// </summary>
    [JsonPropertyName("region")]
    public string? Region { get; init; }

    /// <summary>
    /// Prefix to list under. The probe asks for one key at most.
    /// </summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TestS3ConnectionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(CredentialsSecret, other.CredentialsSecret)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(PathStyle, other.PathStyle)
        && global::Hyperfluid.Equality.Equal(Region, other.Region)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(CredentialsSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(PathStyle));
        hash.Add(global::Hyperfluid.Equality.Hash(Region));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
