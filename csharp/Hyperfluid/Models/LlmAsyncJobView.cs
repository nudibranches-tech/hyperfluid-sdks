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
/// A batch or an async request of an organization.
/// </summary>
public sealed partial record LlmAsyncJobView
{
    /// <summary>The <c>api_key_id</c> property.</summary>
    [JsonPropertyName("api_key_id")]
    public required Guid ApiKeyId { get; init; }

    /// <summary>
    /// The key's name; absent once the key is deleted.
    /// </summary>
    [JsonPropertyName("api_key_name")]
    public string? ApiKeyName { get; init; }

    /// <summary>The <c>cancel_requested_at</c> property.</summary>
    [JsonPropertyName("cancel_requested_at")]
    public DateTimeOffset? CancelRequestedAt { get; init; }

    /// <summary>The <c>cancelled_items</c> property.</summary>
    [JsonPropertyName("cancelled_items")]
    public required int CancelledItems { get; init; }

    /// <summary>The <c>completed_items</c> property.</summary>
    [JsonPropertyName("completed_items")]
    public required int CompletedItems { get; init; }

    /// <summary>The <c>completion_window_secs</c> property.</summary>
    [JsonPropertyName("completion_window_secs")]
    public required int CompletionWindowSecs { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>data_tags</c> property.</summary>
    [JsonPropertyName("data_tags")]
    public required IReadOnlyList<string> DataTags { get; init; }

    /// <summary>
    /// Registry path without the leading slash, for example <c>v1/chat/completions</c>.
    /// </summary>
    [JsonPropertyName("endpoint")]
    public required string Endpoint { get; init; }

    /// <summary>
    /// Job-level failure code (<c>invalid_batch_file</c>, <c>validation_failed</c>, ...).
    /// </summary>
    [JsonPropertyName("error_code")]
    public string? ErrorCode { get; init; }

    /// <summary>The <c>error_file_id</c> property.</summary>
    [JsonPropertyName("error_file_id")]
    public Guid? ErrorFileId { get; init; }

    /// <summary>The <c>expired_items</c> property.</summary>
    [JsonPropertyName("expired_items")]
    public required int ExpiredItems { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>The <c>failed_items</c> property.</summary>
    [JsonPropertyName("failed_items")]
    public required int FailedItems { get; init; }

    /// <summary>The <c>finalizing_at</c> property.</summary>
    [JsonPropertyName("finalizing_at")]
    public DateTimeOffset? FinalizingAt { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>in_progress_at</c> property.</summary>
    [JsonPropertyName("in_progress_at")]
    public DateTimeOffset? InProgressAt { get; init; }

    /// <summary>The <c>input_file_id</c> property.</summary>
    [JsonPropertyName("input_file_id")]
    public Guid? InputFileId { get; init; }

    /// <summary>The <c>input_tokens</c> property.</summary>
    [JsonPropertyName("input_tokens")]
    public required long InputTokens { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required LlmAsyncJobKind Kind { get; init; }

    /// <summary>
    /// The batch's <c>metadata</c>: at most 16 string pairs.
    /// </summary>
    [JsonPropertyName("metadata")]
    public IReadOnlyDictionary<string, JsonNode>? Metadata { get; init; }

    /// <summary>
    /// The metadata is sealed (a job that requires <c>hds</c>): only the gateway can open it, so
    /// <c>metadata</c> is absent and the console shows it as protected.
    /// </summary>
    [JsonPropertyName("metadata_sealed")]
    public bool? MetadataSealed { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>output_file_id</c> property.</summary>
    [JsonPropertyName("output_file_id")]
    public Guid? OutputFileId { get; init; }

    /// <summary>The <c>output_tokens</c> property.</summary>
    [JsonPropertyName("output_tokens")]
    public required long OutputTokens { get; init; }

    /// <summary>
    /// The id the public API shows: <c>batch_&lt;hex&gt;</c> or <c>async_&lt;hex&gt;</c>.
    /// </summary>
    [JsonPropertyName("public_id")]
    public required string PublicId { get; init; }

    /// <summary>
    /// When the content is deleted from the payload store.
    /// </summary>
    [JsonPropertyName("purge_after")]
    public DateTimeOffset? PurgeAfter { get; init; }

    /// <summary>
    /// Set once the content is gone; the row stays as metadata until the retention ends.
    /// </summary>
    [JsonPropertyName("purged_at")]
    public DateTimeOffset? PurgedAt { get; init; }

    /// <summary>The <c>required_certifications</c> property.</summary>
    [JsonPropertyName("required_certifications")]
    public required IReadOnlyList<string> RequiredCertifications { get; init; }

    /// <summary>The <c>run_window</c> property.</summary>
    [JsonPropertyName("run_window")]
    public required LlmAsyncRunWindow RunWindow { get; init; }

    /// <summary>The <c>site</c> property.</summary>
    [JsonPropertyName("site")]
    public required string Site { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required LlmAsyncJobState State { get; init; }

    /// <summary>The <c>terminal_state</c> property.</summary>
    [JsonPropertyName("terminal_state")]
    public LlmAsyncJobState? TerminalState { get; init; }

    /// <summary>The <c>total_items</c> property.</summary>
    [JsonPropertyName("total_items")]
    public required int TotalItems { get; init; }

    /// <summary>
    /// When a batch passed validation and was queued. Absent for an async request (never
    /// validated), a batch still validating or rejected, and batches validated before the
    /// console recorded it.
    /// </summary>
    [JsonPropertyName("validated_at")]
    public DateTimeOffset? ValidatedAt { get; init; }

    /// <summary>
    /// At most 100 file-level or line-level errors of a rejected batch; <c>line</c> is 0-based.
    /// </summary>
    [JsonPropertyName("validation_errors")]
    public required IReadOnlyList<ValidationError> ValidationErrors { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LlmAsyncJobView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiKeyId, other.ApiKeyId)
        && global::Hyperfluid.Equality.Equal(ApiKeyName, other.ApiKeyName)
        && global::Hyperfluid.Equality.Equal(CancelRequestedAt, other.CancelRequestedAt)
        && global::Hyperfluid.Equality.Equal(CancelledItems, other.CancelledItems)
        && global::Hyperfluid.Equality.Equal(CompletedItems, other.CompletedItems)
        && global::Hyperfluid.Equality.Equal(CompletionWindowSecs, other.CompletionWindowSecs)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DataTags, other.DataTags)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(ErrorCode, other.ErrorCode)
        && global::Hyperfluid.Equality.Equal(ErrorFileId, other.ErrorFileId)
        && global::Hyperfluid.Equality.Equal(ExpiredItems, other.ExpiredItems)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(FailedItems, other.FailedItems)
        && global::Hyperfluid.Equality.Equal(FinalizingAt, other.FinalizingAt)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InProgressAt, other.InProgressAt)
        && global::Hyperfluid.Equality.Equal(InputFileId, other.InputFileId)
        && global::Hyperfluid.Equality.Equal(InputTokens, other.InputTokens)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Metadata, other.Metadata)
        && global::Hyperfluid.Equality.Equal(MetadataSealed, other.MetadataSealed)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OutputFileId, other.OutputFileId)
        && global::Hyperfluid.Equality.Equal(OutputTokens, other.OutputTokens)
        && global::Hyperfluid.Equality.Equal(PublicId, other.PublicId)
        && global::Hyperfluid.Equality.Equal(PurgeAfter, other.PurgeAfter)
        && global::Hyperfluid.Equality.Equal(PurgedAt, other.PurgedAt)
        && global::Hyperfluid.Equality.Equal(RequiredCertifications, other.RequiredCertifications)
        && global::Hyperfluid.Equality.Equal(RunWindow, other.RunWindow)
        && global::Hyperfluid.Equality.Equal(Site, other.Site)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(TerminalState, other.TerminalState)
        && global::Hyperfluid.Equality.Equal(TotalItems, other.TotalItems)
        && global::Hyperfluid.Equality.Equal(ValidatedAt, other.ValidatedAt)
        && global::Hyperfluid.Equality.Equal(ValidationErrors, other.ValidationErrors)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(ApiKeyName));
        hash.Add(global::Hyperfluid.Equality.Hash(CancelRequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CancelledItems));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedItems));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletionWindowSecs));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataTags));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorCode));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorFileId));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiredItems));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedItems));
        hash.Add(global::Hyperfluid.Equality.Hash(FinalizingAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InProgressAt));
        hash.Add(global::Hyperfluid.Equality.Hash(InputFileId));
        hash.Add(global::Hyperfluid.Equality.Hash(InputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Metadata));
        hash.Add(global::Hyperfluid.Equality.Hash(MetadataSealed));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputFileId));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicId));
        hash.Add(global::Hyperfluid.Equality.Hash(PurgeAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(PurgedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredCertifications));
        hash.Add(global::Hyperfluid.Equality.Hash(RunWindow));
        hash.Add(global::Hyperfluid.Equality.Hash(Site));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(TerminalState));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalItems));
        hash.Add(global::Hyperfluid.Equality.Hash(ValidatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ValidationErrors));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
