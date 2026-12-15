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
/// A Change: a branch of the product's repository, <c>openspec/changes/&lt;slug&gt;/</c> for its Spec side.
/// </summary>
public sealed partial record Change
{
    /// <summary>The <c>author_id</c> property.</summary>
    [JsonPropertyName("author_id")]
    public required Guid AuthorId { get; init; }

    /// <summary>
    /// The commit of <c>main</c> the branch started from, or was last brought up to date with.
    /// </summary>
    [JsonPropertyName("base_sha")]
    public required string BaseSha { get; init; }

    /// <summary>The <c>branch</c> property.</summary>
    [JsonPropertyName("branch")]
    public required string Branch { get; init; }

    /// <summary>The <c>closed_at</c> property.</summary>
    [JsonPropertyName("closed_at")]
    public DateTimeOffset? ClosedAt { get; init; }

    /// <summary>The <c>closed_by</c> property.</summary>
    [JsonPropertyName("closed_by")]
    public Guid? ClosedBy { get; init; }

    /// <summary>
    /// The author and everyone who wrote to the branch or edited its Plan.
    /// </summary>
    [JsonPropertyName("contributors")]
    public required IReadOnlyList<Guid> Contributors { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>head_sha</c> property.</summary>
    [JsonPropertyName("head_sha")]
    public required string HeadSha { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required ChangeKind Kind { get; init; }

    /// <summary>The <c>merged_at</c> property.</summary>
    [JsonPropertyName("merged_at")]
    public DateTimeOffset? MergedAt { get; init; }

    /// <summary>The <c>merged_by</c> property.</summary>
    [JsonPropertyName("merged_by")]
    public Guid? MergedBy { get; init; }

    /// <summary>
    /// The commit that became <c>main</c> when the Change merged.
    /// </summary>
    [JsonPropertyName("merged_sha")]
    public string? MergedSha { get; init; }

    /// <summary>The <c>merged_version</c> property.</summary>
    [JsonPropertyName("merged_version")]
    public int? MergedVersion { get; init; }

    /// <summary>The <c>number</c> property.</summary>
    [JsonPropertyName("number")]
    public required int Number { get; init; }

    /// <summary>
    /// The forge's page for the Change.
    /// </summary>
    [JsonPropertyName("pr_url")]
    public string? PrUrl { get; init; }

    /// <summary>The <c>product_id</c> property.</summary>
    [JsonPropertyName("product_id")]
    public required Guid ProductId { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required ChangeStatus Status { get; init; }

    /// <summary>The <c>submitted_at</c> property.</summary>
    [JsonPropertyName("submitted_at")]
    public DateTimeOffset? SubmittedAt { get; init; }

    /// <summary>
    /// Who submitted it for review, and when; cleared when it is withdrawn.
    /// </summary>
    [JsonPropertyName("submitted_by")]
    public Guid? SubmittedBy { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>why</c> property.</summary>
    [JsonPropertyName("why")]
    public required string Why { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Change? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AuthorId, other.AuthorId)
        && global::Hyperfluid.Equality.Equal(BaseSha, other.BaseSha)
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(ClosedAt, other.ClosedAt)
        && global::Hyperfluid.Equality.Equal(ClosedBy, other.ClosedBy)
        && global::Hyperfluid.Equality.Equal(Contributors, other.Contributors)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(HeadSha, other.HeadSha)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(MergedAt, other.MergedAt)
        && global::Hyperfluid.Equality.Equal(MergedBy, other.MergedBy)
        && global::Hyperfluid.Equality.Equal(MergedSha, other.MergedSha)
        && global::Hyperfluid.Equality.Equal(MergedVersion, other.MergedVersion)
        && global::Hyperfluid.Equality.Equal(Number, other.Number)
        && global::Hyperfluid.Equality.Equal(PrUrl, other.PrUrl)
        && global::Hyperfluid.Equality.Equal(ProductId, other.ProductId)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(SubmittedAt, other.SubmittedAt)
        && global::Hyperfluid.Equality.Equal(SubmittedBy, other.SubmittedBy)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(Why, other.Why)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AuthorId));
        hash.Add(global::Hyperfluid.Equality.Hash(BaseSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(ClosedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ClosedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Contributors));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HeadSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(MergedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(MergedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(MergedSha));
        hash.Add(global::Hyperfluid.Equality.Hash(MergedVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Number));
        hash.Add(global::Hyperfluid.Equality.Hash(PrUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductId));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(SubmittedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(SubmittedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Why));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
