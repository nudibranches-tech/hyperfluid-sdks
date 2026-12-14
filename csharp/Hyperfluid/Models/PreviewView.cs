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
/// The running Preview of a Change: its own app, built from one Build, seeded with sample data.
/// </summary>
public sealed partial record PreviewView
{
    /// <summary>
    /// The app's name: <c>&lt;slug&gt;-c&lt;n&gt;</c>.
    /// </summary>
    [JsonPropertyName("app_slug")]
    public required string AppSlug { get; init; }

    /// <summary>The <c>build_id</c> property.</summary>
    [JsonPropertyName("build_id")]
    public Guid? BuildId { get; init; }

    /// <summary>
    /// The commit the Build behind it built.
    /// </summary>
    [JsonPropertyName("commit_sha")]
    public string? CommitSha { get; init; }

    /// <summary>
    /// What went wrong, with the app's last events, when it failed.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>The <c>last_build_at</c> property.</summary>
    [JsonPropertyName("last_build_at")]
    public required DateTimeOffset LastBuildAt { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required PreviewState State { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public string? Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PreviewView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppSlug, other.AppSlug)
        && global::Hyperfluid.Equality.Equal(BuildId, other.BuildId)
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(LastBuildAt, other.LastBuildAt)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(BuildId));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(LastBuildAt));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
