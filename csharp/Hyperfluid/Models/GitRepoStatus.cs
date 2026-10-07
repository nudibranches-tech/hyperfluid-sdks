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
/// A workstation repository with the live state of its clone. This is what the
/// Source Control panel's repo switcher renders: one entry per repo, each with
/// enough state to show a badge without a round-trip per repo.
/// </summary>
public sealed partial record GitRepoStatus
{
    /// <summary>
    /// Current branch. Empty when not cloned.
    /// </summary>
    [JsonPropertyName("branch")]
    public required string Branch { get; init; }

    /// <summary>
    /// False when the directory is not (yet) a git clone in the pod: the
    /// workstation was just created, the clone failed, or the repo was added
    /// while the pod was down.
    /// </summary>
    [JsonPropertyName("cloned")]
    public required bool Cloned { get; init; }

    /// <summary>
    /// Clone directory under <c>/workspace</c> — the value to pass back as <c>repo</c>.
    /// </summary>
    [JsonPropertyName("dir")]
    public required string Dir { get; init; }

    /// <summary>
    /// Whether the working tree has uncommitted changes.
    /// </summary>
    [JsonPropertyName("dirty")]
    public required bool Dirty { get; init; }

    /// <summary>
    /// <c>null</c> for the primary repository, which cannot be removed.
    /// </summary>
    [JsonPropertyName("id")]
    public Guid? Id { get; init; }

    /// <summary>The <c>is_primary</c> property.</summary>
    [JsonPropertyName("is_primary")]
    public required bool IsPrimary { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GitRepoStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(Cloned, other.Cloned)
        && global::Hyperfluid.Equality.Equal(Dir, other.Dir)
        && global::Hyperfluid.Equality.Equal(Dirty, other.Dirty)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IsPrimary, other.IsPrimary)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(Cloned));
        hash.Add(global::Hyperfluid.Equality.Hash(Dir));
        hash.Add(global::Hyperfluid.Equality.Hash(Dirty));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IsPrimary));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
