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
/// A repository to clone into a workstation. Used both at create time (for the
/// additional repositories) and by the add-a-repository endpoint.
/// </summary>
public sealed partial record WorkstationRepositoryInput
{
    /// <summary>
    /// SCM provider: <c>github</c>, <c>gitlab</c> or <c>forgejo</c>. Must match the
    /// workstation's primary provider — the in-pod git credential helper is
    /// host-blind, so a single token has to work for every repository. With
    /// <c>gitlab</c> that means the same instance too, self-managed or not.
    /// </summary>
    [JsonPropertyName("provider")]
    public string? Provider { get; init; }

    /// <summary>
    /// Branch/tag to check out. Defaults to <c>main</c>.
    /// </summary>
    [JsonPropertyName("repo_ref")]
    public string? RepoRef { get; init; }

    /// <summary>
    /// http(s) clone URL.
    /// </summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationRepositoryInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(RepoRef, other.RepoRef)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(RepoRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
