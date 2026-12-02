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
/// Audit payload for a Helm Conversion repository registration (ADR-0072).
/// The actor is the enclosing request's <c>oauth_id</c>.
/// </summary>
public sealed partial record HelmConversionRepositoryRegisteredLog
{
    /// <summary>The <c>clone_secret_id</c> property.</summary>
    [JsonPropertyName("clone_secret_id")]
    public required Guid CloneSecretId { get; init; }

    /// <summary>The <c>default_ref</c> property.</summary>
    [JsonPropertyName("default_ref")]
    public required string DefaultRef { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>
    /// <c>verified</c> or <c>unverified</c>; absent without a write secret.
    /// </summary>
    [JsonPropertyName("token_scope")]
    public string? TokenScope { get; init; }

    /// <summary>The <c>write_secret_id</c> property.</summary>
    [JsonPropertyName("write_secret_id")]
    public Guid? WriteSecretId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionRepositoryRegisteredLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CloneSecretId, other.CloneSecretId)
        && global::Hyperfluid.Equality.Equal(DefaultRef, other.DefaultRef)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(TokenScope, other.TokenScope)
        && global::Hyperfluid.Equality.Equal(WriteSecretId, other.WriteSecretId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CloneSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultRef));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenScope));
        hash.Add(global::Hyperfluid.Equality.Hash(WriteSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
