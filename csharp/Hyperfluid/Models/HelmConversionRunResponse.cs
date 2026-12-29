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
/// A run, as the console reports it. Ids, enums, timestamps, counts and what
/// the platform reported; the ledger and the validation errors are the two
/// pieces of text that came from the pod.
/// </summary>
public sealed partial record HelmConversionRunResponse
{
    /// <summary>The <c>branch</c> property.</summary>
    [JsonPropertyName("branch")]
    public required string Branch { get; init; }

    /// <summary>The <c>bundle_accepted</c> property.</summary>
    [JsonPropertyName("bundle_accepted")]
    public required bool BundleAccepted { get; init; }

    /// <summary>The <c>chart_path</c> property.</summary>
    [JsonPropertyName("chart_path")]
    public required string ChartPath { get; init; }

    /// <summary>
    /// The bundle was converted against another version of the platform's resource definitions than
    /// this console's.
    /// </summary>
    [JsonPropertyName("crd_skew")]
    public bool? CrdSkew { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>deadline_at</c> property.</summary>
    [JsonPropertyName("deadline_at")]
    public required DateTimeOffset DeadlineAt { get; init; }

    /// <summary>The <c>deliver</c> property.</summary>
    [JsonPropertyName("deliver")]
    public required bool Deliver { get; init; }

    /// <summary>The <c>delivery</c> property.</summary>
    [JsonPropertyName("delivery")]
    public HelmConversionDeliveryResponse? Delivery { get; init; }

    /// <summary>The <c>engine</c> property.</summary>
    [JsonPropertyName("engine")]
    public HelmConversionEngine? Engine { get; init; }

    /// <summary>The <c>failure_reason</c> property.</summary>
    [JsonPropertyName("failure_reason")]
    public HelmConversionRunFailureReason? FailureReason { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>ledger</c> property.</summary>
    [JsonPropertyName("ledger")]
    public HelmConversionLedgerResponse? Ledger { get; init; }

    /// <summary>
    /// The model the environment chose, if it did.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// The concrete model the platform resolved.
    /// </summary>
    [JsonPropertyName("model_resolved")]
    public string? ModelResolved { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>output_dir</c> property.</summary>
    [JsonPropertyName("output_dir")]
    public required string OutputDir { get; init; }

    /// <summary>
    /// The platform's last reported phase.
    /// </summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>The <c>ref</c> property.</summary>
    [JsonPropertyName("ref")]
    public required string Ref { get; init; }

    /// <summary>The <c>render</c> property.</summary>
    [JsonPropertyName("render")]
    public HelmConversionRenderResponse? Render { get; init; }

    /// <summary>
    /// Absent once the registration was deleted.
    /// </summary>
    [JsonPropertyName("repository_id")]
    public Guid? RepositoryId { get; init; }

    /// <summary>The <c>requested_by</c> property.</summary>
    [JsonPropertyName("requested_by")]
    public required Guid RequestedBy { get; init; }

    /// <summary>The <c>source_commit</c> property.</summary>
    [JsonPropertyName("source_commit")]
    public string? SourceCommit { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public DateTimeOffset? StartedAt { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required HelmConversionRunState Status { get; init; }

    /// <summary>The <c>usage</c> property.</summary>
    [JsonPropertyName("usage")]
    public HelmConversionUsageResponse? Usage { get; init; }

    /// <summary>The <c>validation_errors</c> property.</summary>
    [JsonPropertyName("validation_errors")]
    public HelmConversionValidationErrors? ValidationErrors { get; init; }

    /// <summary>The <c>values_file</c> property.</summary>
    [JsonPropertyName("values_file")]
    public string? ValuesFile { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionRunResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(BundleAccepted, other.BundleAccepted)
        && global::Hyperfluid.Equality.Equal(ChartPath, other.ChartPath)
        && global::Hyperfluid.Equality.Equal(CrdSkew, other.CrdSkew)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DeadlineAt, other.DeadlineAt)
        && global::Hyperfluid.Equality.Equal(Deliver, other.Deliver)
        && global::Hyperfluid.Equality.Equal(Delivery, other.Delivery)
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(FailureReason, other.FailureReason)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Ledger, other.Ledger)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(ModelResolved, other.ModelResolved)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OutputDir, other.OutputDir)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Ref, other.Ref)
        && global::Hyperfluid.Equality.Equal(Render, other.Render)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(RequestedBy, other.RequestedBy)
        && global::Hyperfluid.Equality.Equal(SourceCommit, other.SourceCommit)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Usage, other.Usage)
        && global::Hyperfluid.Equality.Equal(ValidationErrors, other.ValidationErrors)
        && global::Hyperfluid.Equality.Equal(ValuesFile, other.ValuesFile)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(BundleAccepted));
        hash.Add(global::Hyperfluid.Equality.Hash(ChartPath));
        hash.Add(global::Hyperfluid.Equality.Hash(CrdSkew));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DeadlineAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Deliver));
        hash.Add(global::Hyperfluid.Equality.Hash(Delivery));
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(FailureReason));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Ledger));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelResolved));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputDir));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Ref));
        hash.Add(global::Hyperfluid.Equality.Hash(Render));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceCommit));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Usage));
        hash.Add(global::Hyperfluid.Equality.Hash(ValidationErrors));
        hash.Add(global::Hyperfluid.Equality.Hash(ValuesFile));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
