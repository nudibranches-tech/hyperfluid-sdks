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
/// Audit payload for an image a Git source rolled out. Written by the console
/// when it resolves the change, so the actor is the platform (<c>oauth_id</c> nil);
/// the person behind it is the commit author, as the provider reports it.
/// </summary>
public sealed partial record ContainerAppImageSyncedLog
{
    /// <summary>The <c>commit_author</c> property.</summary>
    [JsonPropertyName("commit_author")]
    public string? CommitAuthor { get; init; }

    /// <summary>The <c>container_app_id</c> property.</summary>
    [JsonPropertyName("container_app_id")]
    public required Guid ContainerAppId { get; init; }

    /// <summary>
    /// Branch, or the tag the pattern selected.
    /// </summary>
    [JsonPropertyName("git_ref")]
    public string? GitRef { get; init; }

    /// <summary>The <c>image</c> property.</summary>
    [JsonPropertyName("image")]
    public required string Image { get; init; }

    /// <summary>
    /// Image reference that ran before, <c>None</c> for the first sync.
    /// </summary>
    [JsonPropertyName("previous_image")]
    public string? PreviousImage { get; init; }

    /// <summary>
    /// <c>&lt;provider&gt;:&lt;repository&gt;</c>.
    /// </summary>
    [JsonPropertyName("repository")]
    public required string Repository { get; init; }

    /// <summary>
    /// <c>&lt;harbor_slug&gt;/&lt;app_slug&gt;</c>, named <c>resource_id</c> so the audit-log API's
    /// <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>revision</c> property.</summary>
    [JsonPropertyName("revision")]
    public required string Revision { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppImageSyncedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommitAuthor, other.CommitAuthor)
        && global::Hyperfluid.Equality.Equal(ContainerAppId, other.ContainerAppId)
        && global::Hyperfluid.Equality.Equal(GitRef, other.GitRef)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(PreviousImage, other.PreviousImage)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommitAuthor));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerAppId));
        hash.Add(global::Hyperfluid.Equality.Hash(GitRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviousImage));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
