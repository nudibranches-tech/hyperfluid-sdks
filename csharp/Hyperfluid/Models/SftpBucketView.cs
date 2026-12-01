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
/// A bucket of the environment, as a home for an SFTP account: whether the
/// SFTP front of its storage zone can check a source restriction. What the
/// account form needs, readable by whoever may list the environment's SFTP
/// accounts without the organization's storage settings.
/// </summary>
public sealed partial record SftpBucketView
{
    /// <summary>
    /// The bucket's name in the environment (its <c>HFBucket</c> name).
    /// </summary>
    [JsonPropertyName("bucket")]
    public required string Bucket { get; init; }

    /// <summary>The <c>client_address</c> property.</summary>
    [JsonPropertyName("client_address")]
    public SftpClientAddress? ClientAddress { get; init; }

    /// <summary>
    /// Whether an account homed in this bucket may carry a source restriction:
    /// the create and patch routes accept one exactly when this is <c>true</c>.
    /// </summary>
    [JsonPropertyName("source_restrictions_enforceable")]
    public required bool SourceRestrictionsEnforceable { get; init; }

    /// <summary>
    /// Catalog id of the bucket's storage zone.
    /// </summary>
    [JsonPropertyName("zone_id")]
    public required string ZoneId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SftpBucketView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(ClientAddress, other.ClientAddress)
        && global::Hyperfluid.Equality.Equal(SourceRestrictionsEnforceable, other.SourceRestrictionsEnforceable)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientAddress));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceRestrictionsEnforceable));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
