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
/// The access, bucket, prefix or source restriction of an SFTP account
/// changed. Only the fields the change touches are present, as
/// <c>{ previous, current }</c> pairs.
/// </summary>
public sealed partial record SftpAccountUpdatedLog
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public SftpAccessChange? Access { get; init; }

    /// <summary>The <c>account_id</c> property.</summary>
    [JsonPropertyName("account_id")]
    public required Guid AccountId { get; init; }

    /// <summary>The <c>actor</c> property.</summary>
    [JsonPropertyName("actor")]
    public required Guid Actor { get; init; }

    /// <summary>The <c>allowed_source_cidrs</c> property.</summary>
    [JsonPropertyName("allowed_source_cidrs")]
    public SftpSourceCidrsChange? AllowedSourceCidrs { get; init; }

    /// <summary>The <c>bucket</c> property.</summary>
    [JsonPropertyName("bucket")]
    public SftpTextChange? Bucket { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>login</c> property.</summary>
    [JsonPropertyName("login")]
    public required string Login { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>prefix</c> property.</summary>
    [JsonPropertyName("prefix")]
    public SftpTextChange? Prefix { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SftpAccountUpdatedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(AccountId, other.AccountId)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(AllowedSourceCidrs, other.AllowedSourceCidrs)
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Login, other.Login)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(AccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedSourceCidrs));
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Login));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
