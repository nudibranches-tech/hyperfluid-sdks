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
/// One repository of a session, cloned into <c>/workspace/&lt;name&gt;</c>.
/// </summary>
public sealed partial record CodeRepositoryDto
{
    /// <summary>The <c>base_ref</c> property.</summary>
    [JsonPropertyName("base_ref")]
    public string? BaseRef { get; init; }

    /// <summary>
    /// The working branch; absent until the operator generated it.
    /// </summary>
    [JsonPropertyName("branch")]
    public string? Branch { get; init; }

    /// <summary>
    /// The sandbox reported the clone on its working branch.
    /// </summary>
    [JsonPropertyName("cloned")]
    public required bool Cloned { get; init; }

    /// <summary>The <c>credential</c> property.</summary>
    [JsonPropertyName("credential")]
    public CodeSecretRefDto? Credential { get; init; }

    /// <summary>
    /// The clone directory and the key of the per-repository routes.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>provider</c> property.</summary>
    [JsonPropertyName("provider")]
    public required CodeRepositoryProviderDto Provider { get; init; }

    /// <summary>
    /// Its title, when the agent or the console recorded one.
    /// </summary>
    [JsonPropertyName("pull_request_title")]
    public string? PullRequestTitle { get; init; }

    /// <summary>
    /// The last pull request opened from its working branch.
    /// </summary>
    [JsonPropertyName("pull_request_url")]
    public string? PullRequestUrl { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeRepositoryDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseRef, other.BaseRef)
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(Cloned, other.Cloned)
        && global::Hyperfluid.Equality.Equal(Credential, other.Credential)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(PullRequestTitle, other.PullRequestTitle)
        && global::Hyperfluid.Equality.Equal(PullRequestUrl, other.PullRequestUrl)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BaseRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(Cloned));
        hash.Add(global::Hyperfluid.Equality.Hash(Credential));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(PullRequestTitle));
        hash.Add(global::Hyperfluid.Equality.Hash(PullRequestUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
