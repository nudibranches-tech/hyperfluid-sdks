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
/// A Build as stored and shown.
/// </summary>
public sealed partial record BuildView
{
    /// <summary>The <c>capture</c> property.</summary>
    [JsonPropertyName("capture")]
    public CaptureSummary? Capture { get; init; }

    /// <summary>The <c>change_id</c> property.</summary>
    [JsonPropertyName("change_id")]
    public Guid? ChangeId { get; init; }

    /// <summary>
    /// The commit built.
    /// </summary>
    [JsonPropertyName("commit_sha")]
    public required string CommitSha { get; init; }

    /// <summary>
    /// Later heads that differ only under <c>openspec/**</c>, which this Build stands for.
    /// </summary>
    [JsonPropertyName("covered_shas")]
    public required IReadOnlyList<string> CoveredShas { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// The image of each Part, by digest.
    /// </summary>
    [JsonPropertyName("digests")]
    public required IReadOnlyDictionary<string, string> Digests { get; init; }

    /// <summary>
    /// The Part the Build failed at, when the failure is one Part's (<c>failed_step</c> is then stored
    /// as <c>image:&lt;part&gt;</c> / <c>tests:&lt;part&gt;</c>).
    /// </summary>
    [JsonPropertyName("failed_part")]
    public string? FailedPart { get; init; }

    /// <summary>The <c>failed_step</c> property.</summary>
    [JsonPropertyName("failed_step")]
    public BuildStep? FailedStep { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The end of the log, shown in plain words when the Build failed.
    /// </summary>
    [JsonPropertyName("log_tail")]
    public string? LogTail { get; init; }

    /// <summary>The <c>log_url</c> property.</summary>
    [JsonPropertyName("log_url")]
    public string? LogUrl { get; init; }

    /// <summary>The <c>product_id</c> property.</summary>
    [JsonPropertyName("product_id")]
    public required Guid ProductId { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public DateTimeOffset? StartedAt { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required BuildStatus Status { get; init; }

    /// <summary>The <c>tests</c> property.</summary>
    [JsonPropertyName("tests")]
    public required IReadOnlyList<BuildTest> Tests { get; init; }

    /// <summary>The <c>waiting</c> property.</summary>
    [JsonPropertyName("waiting")]
    public BuildWaiting? Waiting { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BuildView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capture, other.Capture)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(CoveredShas, other.CoveredShas)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Digests, other.Digests)
        && global::Hyperfluid.Equality.Equal(FailedPart, other.FailedPart)
        && global::Hyperfluid.Equality.Equal(FailedStep, other.FailedStep)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LogTail, other.LogTail)
        && global::Hyperfluid.Equality.Equal(LogUrl, other.LogUrl)
        && global::Hyperfluid.Equality.Equal(ProductId, other.ProductId)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Tests, other.Tests)
        && global::Hyperfluid.Equality.Equal(Waiting, other.Waiting)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capture));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(CoveredShas));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Digests));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedPart));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedStep));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LogTail));
        hash.Add(global::Hyperfluid.Equality.Hash(LogUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductId));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Tests));
        hash.Add(global::Hyperfluid.Equality.Hash(Waiting));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
