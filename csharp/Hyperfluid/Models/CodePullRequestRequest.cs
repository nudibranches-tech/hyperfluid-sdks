// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodePullRequestRequest</c> object.</summary>
public sealed partial record CodePullRequestRequest
{
    /// <summary>The <c>body</c> property.</summary>
    [JsonPropertyName("body")]
    public string? Body { get; init; }

    /// <summary>
    /// Open it as a draft (GitHub draft; <c>Draft:</c> title on GitLab, <c>WIP:</c> on
    /// Forgejo).
    /// </summary>
    [JsonPropertyName("draft")]
    public bool? Draft { get; init; }

    /// <summary>
    /// The repository name; absent = the primary (first) one.
    /// </summary>
    [JsonPropertyName("repository")]
    public string? Repository { get; init; }

    /// <summary>
    /// Defaults to the session title. Also the message of the commit that
    /// takes the uncommitted work.
    /// </summary>
    [JsonPropertyName("title")]
    public string? Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodePullRequestRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Body, other.Body)
        && global::Hyperfluid.Equality.Equal(Draft, other.Draft)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Body));
        hash.Add(global::Hyperfluid.Equality.Hash(Draft));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
