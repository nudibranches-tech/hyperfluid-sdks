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
/// A file of an organization: an uploaded batch input, or a batch's output or error file.
/// </summary>
public sealed partial record LlmAsyncFileView
{
    /// <summary>The <c>api_key_id</c> property.</summary>
    [JsonPropertyName("api_key_id")]
    public required Guid ApiKeyId { get; init; }

    /// <summary>The <c>api_key_name</c> property.</summary>
    [JsonPropertyName("api_key_name")]
    public string? ApiKeyName { get; init; }

    /// <summary>
    /// Plaintext size; zero while the file is uploading.
    /// </summary>
    [JsonPropertyName("bytes")]
    public required long Bytes { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>deleted_at</c> property.</summary>
    [JsonPropertyName("deleted_at")]
    public DateTimeOffset? DeletedAt { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>
    /// Empty when <c>filename_sealed</c>.
    /// </summary>
    [JsonPropertyName("filename")]
    public required string Filename { get; init; }

    /// <summary>
    /// The name is sealed (a file that requires <c>hds</c>): only the gateway can open it, so <c>filename</c>
    /// is empty and the console shows it as protected.
    /// </summary>
    [JsonPropertyName("filename_sealed")]
    public bool? FilenameSealed { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// Output and error files: the batch that wrote them.
    /// </summary>
    [JsonPropertyName("job_id")]
    public Guid? JobId { get; init; }

    /// <summary>The <c>line_count</c> property.</summary>
    [JsonPropertyName("line_count")]
    public int? LineCount { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The id the public API shows: <c>file-&lt;hex&gt;</c>.
    /// </summary>
    [JsonPropertyName("public_id")]
    public required string PublicId { get; init; }

    /// <summary>The <c>purged_at</c> property.</summary>
    [JsonPropertyName("purged_at")]
    public DateTimeOffset? PurgedAt { get; init; }

    /// <summary>The <c>purpose</c> property.</summary>
    [JsonPropertyName("purpose")]
    public required LlmAsyncFilePurpose Purpose { get; init; }

    /// <summary>The <c>site</c> property.</summary>
    [JsonPropertyName("site")]
    public required string Site { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required LlmAsyncFileState State { get; init; }

    /// <summary>The <c>uploaded_at</c> property.</summary>
    [JsonPropertyName("uploaded_at")]
    public DateTimeOffset? UploadedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LlmAsyncFileView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiKeyId, other.ApiKeyId)
        && global::Hyperfluid.Equality.Equal(ApiKeyName, other.ApiKeyName)
        && global::Hyperfluid.Equality.Equal(Bytes, other.Bytes)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DeletedAt, other.DeletedAt)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Filename, other.Filename)
        && global::Hyperfluid.Equality.Equal(FilenameSealed, other.FilenameSealed)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(JobId, other.JobId)
        && global::Hyperfluid.Equality.Equal(LineCount, other.LineCount)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PublicId, other.PublicId)
        && global::Hyperfluid.Equality.Equal(PurgedAt, other.PurgedAt)
        && global::Hyperfluid.Equality.Equal(Purpose, other.Purpose)
        && global::Hyperfluid.Equality.Equal(Site, other.Site)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(UploadedAt, other.UploadedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeyName));
        hash.Add(global::Hyperfluid.Equality.Hash(Bytes));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DeletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Filename));
        hash.Add(global::Hyperfluid.Equality.Hash(FilenameSealed));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(JobId));
        hash.Add(global::Hyperfluid.Equality.Hash(LineCount));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicId));
        hash.Add(global::Hyperfluid.Equality.Hash(PurgedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Purpose));
        hash.Add(global::Hyperfluid.Equality.Hash(Site));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
