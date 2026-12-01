// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SftpAccountView</c> object.</summary>
public sealed partial record SftpAccountView
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public required SftpAccess Access { get; init; }

    /// <summary>
    /// Absent: no source restriction. An empty list: no source is allowed.
    /// </summary>
    [JsonPropertyName("allowed_source_cidrs")]
    public IReadOnlyList<string>? AllowedSourceCidrs { get; init; }

    /// <summary>The <c>authorized_keys</c> property.</summary>
    [JsonPropertyName("authorized_keys")]
    public required IReadOnlyList<SftpKeyView> AuthorizedKeys { get; init; }

    /// <summary>
    /// The bucket's name in the environment (its <c>HFBucket</c> name).
    /// </summary>
    [JsonPropertyName("bucket")]
    public required string Bucket { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The SSH login name.
    /// </summary>
    [JsonPropertyName("login")]
    public required string Login { get; init; }

    /// <summary>
    /// Empty, or <c>/</c>-terminated: the directory the login lands in.
    /// </summary>
    [JsonPropertyName("prefix")]
    public required string Prefix { get; init; }

    /// <summary>
    /// The console-managed service account that holds the account's grants.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    public required Guid ServiceAccountId { get; init; }

    /// <summary>
    /// The account has a source restriction that the SFTP front of its bucket's
    /// storage zone cannot check (client address <c>untrusted</c>, or not published
    /// yet): every login of the account is refused until the site's datapath
    /// preserves the client address. The restriction is kept as set, never
    /// stripped, since dropping it would widen access.
    /// </summary>
    [JsonPropertyName("source_restriction_unenforceable")]
    public required bool SourceRestrictionUnenforceable { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SftpAccountView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(AllowedSourceCidrs, other.AllowedSourceCidrs)
        && global::Hyperfluid.Equality.Equal(AuthorizedKeys, other.AuthorizedKeys)
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Login, other.Login)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(SourceRestrictionUnenforceable, other.SourceRestrictionUnenforceable)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedSourceCidrs));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthorizedKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Login));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceRestrictionUnenforceable));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
