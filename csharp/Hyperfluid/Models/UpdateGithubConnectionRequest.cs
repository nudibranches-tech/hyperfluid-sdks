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
/// Request body for updating a <c>GithubConnection</c>.
/// </summary>
public sealed partial record UpdateGithubConnectionRequest
{
    /// <summary>
    /// GitHub base URL. Absent keeps the stored host; changing it is refused
    /// while any runner pool still registers against the old one.
    /// </summary>
    [JsonPropertyName("base_url")]
    public string? BaseUrl { get; init; }

    /// <summary>The <c>credential</c> property.</summary>
    [JsonPropertyName("credential")]
    public required GithubConnectionCredentialDto Credential { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateGithubConnectionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseUrl, other.BaseUrl)
        && global::Hyperfluid.Equality.Equal(Credential, other.Credential)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BaseUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Credential));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
