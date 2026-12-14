// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UserPoolClientSpec</c> object.</summary>
public sealed partial record UserPoolClientSpec
{
    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required UserPoolClientKind Kind { get; init; }

    /// <summary>
    /// <c>Public</c> only: a native app (RFC 8252 private-use schemes and loopback).
    /// </summary>
    [JsonPropertyName("native")]
    public bool? Native { get; init; }

    /// <summary>
    /// Name of a <c>UserPool</c> in the same namespace.
    /// </summary>
    [JsonPropertyName("poolRef")]
    public required string PoolRef { get; init; }

    /// <summary>The <c>postLogoutRedirectUris</c> property.</summary>
    [JsonPropertyName("postLogoutRedirectUris")]
    public IReadOnlyList<string>? PostLogoutRedirectUris { get; init; }

    /// <summary>
    /// Exact redirect URIs.
    /// </summary>
    [JsonPropertyName("redirectUris")]
    public IReadOnlyList<string>? RedirectUris { get; init; }

    /// <summary>
    /// <c>Machine</c> only: <c>management:read</c> / <c>management:write</c> grant access to
    /// the pool's Management API.
    /// </summary>
    [JsonPropertyName("scopes")]
    public IReadOnlyList<string>? Scopes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UserPoolClientSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Native, other.Native)
        && global::Hyperfluid.Equality.Equal(PoolRef, other.PoolRef)
        && global::Hyperfluid.Equality.Equal(PostLogoutRedirectUris, other.PostLogoutRedirectUris)
        && global::Hyperfluid.Equality.Equal(RedirectUris, other.RedirectUris)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Native));
        hash.Add(global::Hyperfluid.Equality.Hash(PoolRef));
        hash.Add(global::Hyperfluid.Equality.Hash(PostLogoutRedirectUris));
        hash.Add(global::Hyperfluid.Equality.Hash(RedirectUris));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
