// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ReleaseSummary</c> object.</summary>
public sealed partial record ReleaseSummary
{
    /// <summary>
    /// The commit of <c>main</c> it is made of.
    /// </summary>
    [JsonPropertyName("commit_sha")]
    public string? CommitSha { get; init; }

    /// <summary>The <c>content_hash</c> property.</summary>
    [JsonPropertyName("content_hash")]
    public string? ContentHash { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>created_by</c> property.</summary>
    [JsonPropertyName("created_by")]
    public required Guid CreatedBy { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// <c>N</c>, cut when the release is made.
    /// </summary>
    [JsonPropertyName("number")]
    public int? Number { get; init; }

    /// <summary>
    /// <c>N.k</c>: a patch on release N (S4); 0 for a release.
    /// </summary>
    [JsonPropertyName("patch")]
    public required int Patch { get; init; }

    /// <summary>The <c>spec_version</c> property.</summary>
    [JsonPropertyName("spec_version")]
    public required int SpecVersion { get; init; }

    /// <summary>The <c>stage</c> property.</summary>
    [JsonPropertyName("stage")]
    public required ReleaseStage Stage { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required ReleaseStatus Status { get; init; }

    /// <summary>
    /// The release that replaced it before it reached Production.
    /// </summary>
    [JsonPropertyName("superseded_by")]
    public Guid? SupersededBy { get; init; }

    /// <summary>
    /// The forge tag on that commit, <c>&lt;slug&gt;/r&lt;N&gt;</c>, once it is built.
    /// </summary>
    [JsonPropertyName("tag")]
    public string? Tag { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ReleaseSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(ContentHash, other.ContentHash)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatedBy, other.CreatedBy)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Number, other.Number)
        && global::Hyperfluid.Equality.Equal(Patch, other.Patch)
        && global::Hyperfluid.Equality.Equal(SpecVersion, other.SpecVersion)
        && global::Hyperfluid.Equality.Equal(Stage, other.Stage)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(SupersededBy, other.SupersededBy)
        && global::Hyperfluid.Equality.Equal(Tag, other.Tag)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(ContentHash));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Number));
        hash.Add(global::Hyperfluid.Equality.Hash(Patch));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Stage));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(SupersededBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Tag));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
