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
/// What the Design tab reads: a Release (and where it runs) or a Spec version, the commit its Spec
/// is read at, and the Build its renders come from. "Build b-6555fc3 · Release 2 · Production".
/// </summary>
public sealed partial record DesignSource
{
    /// <summary>The <c>build</c> property.</summary>
    [JsonPropertyName("build")]
    public DesignBuild? Build { get; init; }

    /// <summary>The <c>commit_sha</c> property.</summary>
    [JsonPropertyName("commit_sha")]
    public required string CommitSha { get; init; }

    /// <summary>
    /// Where that release runs now.
    /// </summary>
    [JsonPropertyName("places")]
    public required IReadOnlyList<DeploymentPlace> Places { get; init; }

    /// <summary>The <c>release</c> property.</summary>
    [JsonPropertyName("release")]
    public ReleaseRef? Release { get; init; }

    /// <summary>
    /// The Spec version the Screens are read at.
    /// </summary>
    [JsonPropertyName("version")]
    public required int Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DesignSource? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Build, other.Build)
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(Places, other.Places)
        && global::Hyperfluid.Equality.Equal(Release, other.Release)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Build));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Places));
        hash.Add(global::Hyperfluid.Equality.Hash(Release));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
