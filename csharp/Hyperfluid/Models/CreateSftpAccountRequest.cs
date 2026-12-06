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
/// Unknown fields are refused: a misspelt <c>allowed_source_cidrs</c> would
/// otherwise create an unrestricted account.
/// </summary>
public sealed partial record CreateSftpAccountRequest
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public required SftpAccess Access { get; init; }

    /// <summary>
    /// Absent: no restriction. <c>[]</c>: no source allowed.
    /// </summary>
    [JsonPropertyName("allowed_source_cidrs")]
    public IReadOnlyList<string>? AllowedSourceCidrs { get; init; }

    /// <summary>
    /// At least one.
    /// </summary>
    [JsonPropertyName("authorized_keys")]
    public required IReadOnlyList<SftpKeyInput> AuthorizedKeys { get; init; }

    /// <summary>
    /// An existing bucket of this environment.
    /// </summary>
    [JsonPropertyName("bucket")]
    public required string Bucket { get; init; }

    /// <summary>
    /// <c>^[a-z0-9][a-z0-9._-]{0,63}$</c>, unique in the organization, immutable.
    /// </summary>
    [JsonPropertyName("login")]
    public required string Login { get; init; }

    /// <summary>
    /// Empty (the whole bucket), or canonical and <c>/</c>-terminated.
    /// </summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateSftpAccountRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(AllowedSourceCidrs, other.AllowedSourceCidrs)
        && global::Hyperfluid.Equality.Equal(AuthorizedKeys, other.AuthorizedKeys)
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(Login, other.Login)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedSourceCidrs));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthorizedKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(Login));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
