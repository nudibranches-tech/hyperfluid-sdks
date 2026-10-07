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
/// A repository in the org's in-cluster Forgejo.
/// </summary>
public sealed partial record ForgejoRepoEntry
{
    /// <summary>
    /// In-cluster git clone URL. Feed this directly to the workstation's
    /// <c>repository.url</c> — it routes to the forge over the cluster network with
    /// no external egress.
    /// </summary>
    /// <remarks>
    /// Shape: <c>http://ca-{forge_container_app}.{forge_namespace}.svc.cluster.local:3000/{full_name}.git</c>
    /// </remarks>
    [JsonPropertyName("clone_url")]
    public required string CloneUrl { get; init; }

    /// <summary>
    /// Default branch — pre-fills the branch picker as a sensible starting point.
    /// </summary>
    [JsonPropertyName("default_branch")]
    public required string DefaultBranch { get; init; }

    /// <summary>
    /// Canonical <c>owner/name</c> identifier (e.g. <c>default/my-service</c>).
    /// </summary>
    [JsonPropertyName("full_name")]
    public required string FullName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ForgejoRepoEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CloneUrl, other.CloneUrl)
        && global::Hyperfluid.Equality.Equal(DefaultBranch, other.DefaultBranch)
        && global::Hyperfluid.Equality.Equal(FullName, other.FullName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CloneUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultBranch));
        hash.Add(global::Hyperfluid.Equality.Hash(FullName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
