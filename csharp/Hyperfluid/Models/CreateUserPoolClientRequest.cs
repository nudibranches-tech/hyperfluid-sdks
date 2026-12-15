// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateUserPoolClientRequest</c> object.</summary>
public sealed partial record CreateUserPoolClientRequest
{
    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required UserPoolClientKind Kind { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>native</c> property.</summary>
    [JsonPropertyName("native")]
    public bool? Native { get; init; }

    /// <summary>The <c>post_logout_redirect_uris</c> property.</summary>
    [JsonPropertyName("post_logout_redirect_uris")]
    public IReadOnlyList<string>? PostLogoutRedirectUris { get; init; }

    /// <summary>The <c>redirect_uris</c> property.</summary>
    [JsonPropertyName("redirect_uris")]
    public IReadOnlyList<string>? RedirectUris { get; init; }

    /// <summary>The <c>scopes</c> property.</summary>
    [JsonPropertyName("scopes")]
    public IReadOnlyList<string>? Scopes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateUserPoolClientRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Native, other.Native)
        && global::Hyperfluid.Equality.Equal(PostLogoutRedirectUris, other.PostLogoutRedirectUris)
        && global::Hyperfluid.Equality.Equal(RedirectUris, other.RedirectUris)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Native));
        hash.Add(global::Hyperfluid.Equality.Hash(PostLogoutRedirectUris));
        hash.Add(global::Hyperfluid.Equality.Hash(RedirectUris));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
